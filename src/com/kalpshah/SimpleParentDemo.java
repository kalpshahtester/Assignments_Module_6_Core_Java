/*
 W.A.J.P. Create an abstract class 'Parent' with a method 'message'.
 It has two subclasses each having a method with the same name 'message'
 that prints "This is first subclass" and "This is second subclass" respectively.
 Call the methods 'message' by creating an object for each subclass.
*/


package com.kalpshah;

// Abstract class
abstract class Parent {
    abstract void message();  // Abstract method
}

// First subclass
class Child1 extends Parent {
    @Override
    void message() {
        System.out.println("This is first subclass");
    }
}

// Second subclass
class Child2 extends Parent {
    @Override
    void message() {
        System.out.println("This is second subclass");
    }
}

// Main class
public class SimpleParentDemo {
    public static void main(String[] args) {
        // Create objects of subclasses
        Parent obj1 = new Child1();
        Parent obj2 = new Child2();

        // Call message methods
        obj1.message();
        obj2.message();
    }
}
