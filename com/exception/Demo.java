package com.exception;

import java.io.IOException;

public class Demo {

    public static void main(String[] args) {
        try{
            throw method();
        } catch (NullPointerException | IOException e) {
            System.out.println("NullPointerException caught");
        }
    }

    public static IOException method() throws IOException {
        return new IOException();
    }
}
