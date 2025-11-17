package com.exception;


import java.io.IOException;

class ParentException {

    void parentMethod()throws IOException {
        System.out.println("ParentMethod caught");
    }

}

public class ChildException extends ParentException {

    void parentMethod()throws NullPointerException {
        System.out.println("ChildMethod caught");
    }

    public static void main(String[] args) {
        ChildException childException = new ChildException();
        childException.parentMethod();
    }


}
