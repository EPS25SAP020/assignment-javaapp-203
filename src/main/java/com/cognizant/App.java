package com.cognizant;
import com.cognizant.javaapp203.mathematics.AkashMultiplication;

public class App {
    public static void main(String[] args) {
		AkashMultiplication akashMultiplication  = new AkashMultiplication();
		System.out.println(akashMultiplication.multiply((byte) 10, (byte) 1));
		System.out.println(akashMultiplication.multiply((short) 10, (short) 1));
		System.out.println(akashMultiplication.multiply(10,1));
		System.out.println(akashMultiplication.multiply(10L,1L));
		System.out.println(akashMultiplication.multiply( 10.01,2.02));
		System.out.println(akashMultiplication.multiply(10.01f,2.02f));



    }
}