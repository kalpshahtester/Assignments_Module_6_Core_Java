/*
 
 WAP to create one thread by implementing Runnable interface in
 Class.
 
 */


package com.kalpshah;

class RunnableDemo implements Runnable {
    public void run() {
        System.out.println("Thread running using Runnable interface");
    }

    public static void main(String[] args) {
        Thread t = new Thread(new RunnableDemo());
        t.start();
    }
}
