/*
 
 WAP to create one thread by extending Thread class in another
 Class.

 
 */


package com.kalpshah;

class ThreadDemo extends Thread {
    public void run() {
        System.out.println("Thread running using Thread class");
    }

    public static void main(String[] args) {
        ThreadDemo t = new ThreadDemo();
        t.start();
    }
}
