# <span style="color:hsl(224,80%,58%)">JPMS example (Java Platform Module System)</span>

This example answers one question: how can an application use an implementation it doesn't know? It has three modules, which run on the module path instead of the class path:

```
jpms-api      module com.org.jpms.api      exports com.org.jpms.api          (Greeter interface)
jpms-service  module com.org.jpms.service  requires com.org.jpms.api          provides Greeter with EnglishGreeter, SpanishGreeter
                                            keeps com.org.jpms.service.internal unexported
jpms-app      module com.org.jpms.app      requires com.org.jpms.api          uses com.org.jpms.api.Greeter
```

`jpms-app` never depends on `jpms-service` at compile time. It finds
implementations through [`ServiceLoader.load(Greeter.class)`][ServiceLoader], and Java's
module resolver pulls `jpms-service` into the module graph at run time
because it provides a service the app `uses`.

```mermaid
flowchart LR
    app["com.org.jpms.app<br/>uses Greeter"] -->|requires| api["com.org.jpms.api<br/>exports com.org.jpms.api"]
    service["com.org.jpms.service<br/>provides Greeter"] -->|requires| api
    app -.->|"ServiceLoader binds it at run time"| service
```

`com.org.jpms.service.internal` holds a public class (`GreetingFormatter`) that
is never `exports`ed. Code inside the module can use it. Any other module, `jpms-app` included, can neither
compile against it nor call it through reflection. So JPMS gives you two things here: strong
encapsulation hides the internals, and services keep the modules loosely coupled.

<a id="build"></a>
## <span style="color:hsl(2,80%,58%)"><a name="h-00-build"><img src="images/icons/heading/README/00-build.svg" height="36" align="middle" alt="Build"></a></span>

From the repository root, build the three modules (`-am` also builds the
api and service modules the app depends on, and the parent poms):

```bash
mvn -pl jpms/app -am package
```

A plain `mvn verify` at the root builds them too, along with the other modules.

<a id="run"></a>
## <span style="color:hsl(139,80%,58%)"><a name="h-00-run"><img src="images/icons/heading/README/00-run.svg" height="36" align="middle" alt="Run"></a></span>

From the `jpms` directory:

```bash
java --module-path api/target/jpms-api-1.0-SNAPSHOT.jar:service/target/jpms-service-1.0-SNAPSHOT.jar:app/target/jpms-app-1.0-SNAPSHOT.jar \
  -m com.org.jpms.app/com.org.jpms.app.Main YourName
```

Expected output:

```
[English] Hello, YourName!
[Spanish] Hola, YourName!
```

<a id="inspect-the-module-graph"></a>
## <span style="color:hsl(277,80%,58%)"><a name="h-00-inspect-the-module-graph"><img src="images/icons/heading/README/00-inspect-the-module-graph.svg" height="36" align="middle" alt="Inspect the module graph"></a></span>

```bash
java --module-path api/target/jpms-api-1.0-SNAPSHOT.jar:service/target/jpms-service-1.0-SNAPSHOT.jar \
  --describe-module com.org.jpms.service
```

(The module path needs the JAR names spelled out: a `*.jar` glob inside a
colon-separated path is not expanded by the shell, and Java does not expand it either.)

The output lists the hidden package as `contains com.org.jpms.service.internal`, not as `exports`:
it is in the module, but closed to other modules.

<!-- Library classes mentioned above, linked to their source at the versions this project builds with. -->

[ServiceLoader]: https://github.com/openjdk/jdk/blob/jdk-27-ga/src/java.base/share/classes/java/util/ServiceLoader.java
