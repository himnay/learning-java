package com.org.java25;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import module java.base;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Language features that became final in Java 25:
 * flexible constructor bodies (JEP 513) and module imports (JEP 511).
 * Scoped values also became final in Java 25; see ScopedValuesTest in com.org.java23.
 */
@DisplayName("Java 25 Features")
class Java25FeaturesTest {

    // ---------------------------------------------------------------------------
    // Flexible constructor bodies: statements may come before super(...) or this(...),
    // as long as they do not use the object that is being built.
    // ---------------------------------------------------------------------------

    static class Connection {
        static int opened = 0; // stands for expensive work in a superclass constructor

        Connection() {
            opened++;
            describe(); // calls the subclass version before the subclass constructor has finished
        }

        void describe() {}
    }

    static class NamedConnection extends Connection {
        final String name;
        String seenBySuper;

        NamedConnection(String name) {
            if (name.isBlank()) {
                throw new IllegalArgumentException("name must not be blank");
            }
            this.name = name; // assigning a field before super() is allowed, reading it is not
            super();
        }

        @Override
        void describe() {
            seenBySuper = name;
        }
    }

    @Test
    @DisplayName("Arguments are checked before the superclass constructor does any work")
    void validatesBeforeSuper() {
        int before = Connection.opened;
        assertThrows(IllegalArgumentException.class, () -> new NamedConnection(" "));
        assertEquals(before, Connection.opened); // super() was never reached
    }

    @Test
    @DisplayName("A field set before super() is visible to a method the superclass constructor calls")
    void fieldIsSetBeforeSuperRuns() {
        assertEquals("orders", new NamedConnection("orders").seenBySuper); // null if set after super()
    }

    // ---------------------------------------------------------------------------
    // Module imports: 'import module java.base;' at the top of this file replaces the
    // imports of java.util, java.util.stream, java.time and every other java.base package.
    // ---------------------------------------------------------------------------

    @Test
    @DisplayName("One module import covers classes from several packages")
    void moduleImport() {
        List<LocalDate> dates = Stream.of("2025-09-16", "2023-09-19") // java.util.stream
                .map(LocalDate::parse)                                // java.time
                .sorted()
                .toList();                                            // java.util
        assertEquals(LocalDate.of(2023, 9, 19), dates.getFirst());
    }
}
