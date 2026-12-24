package com.org.java.defaults;

public class Client14 implements Interface1,Interface4{

    // Interface1 and Interface4 are unrelated and both have a default methodA:
    // without this override the class does not compile.
    public void methodA(){
        System.out.println("Inside method A "+Client14.class);
    }

    public static void main(String[] args) {
        Client14 client14 = new Client14();
        client14.methodA();

    }

}
