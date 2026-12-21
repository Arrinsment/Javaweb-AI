package com.itheima;

public class ThreadLocalTest {

    //# ThreadLocal
    //
    //- ThreadLocal 并不是一个 Thread，而是 Thread 的局部变量。
    //- ThreadLocal 为每个线程提供一份单独的存储空间，具有线程隔离的效果，不同的线程之间不会相互干扰。
    //
    //Thread-1：线程本地变量 ThreadLocalMap
    //Thread-2：线程本地变量 ThreadLocalMap
    //Thread-3：线程本地变量 ThreadLocalMap
    //Thread-4：线程本地变量 ThreadLocalMap
    //
    //- ThreadLocal 常用方法：
    //  - `public void set(T value)`：设置当前线程的线程局部变量的值
    //  - `public T get()`：返回当前线程所对应的线程局部变量的值
    //  - `public void remove()`：移除当前线程的线程局部变量


}
