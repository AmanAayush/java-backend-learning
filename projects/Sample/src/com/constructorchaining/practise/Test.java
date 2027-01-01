package com.constructorchaining.practise;

class Base {
    String name;

    Base() {
        this("");
        System.out.println("Non Parameterized Constructor of Base Class.");
    }

    Base(String _name) {
        this.name = _name;
        System.out.println("Parameterized Constructor of Base Class.");
    }
}

class Derived extends Base {

    Derived() {
        System.out.println("Default constructor of Child Class.");
    }

    Derived(String _name) {
        super(_name);
        System.out.println("Calling Parameterized constructor of Child Class.");
    }
}

public class Test {

    public static void main(String[] args) {

        Derived obj1 = new Derived("Aman Aayush");
        System.out.println("--------------------");
        Derived obj2 = new Derived();
    }
}
