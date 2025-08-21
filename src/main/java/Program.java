package com.cognizant.javaapp203.main;
 
import com.cognizant.javaapp203.mathematics.VaishnaviAddition;
 
public class Program {
    public static void main(String[] args) {
        VaishnaviAddition vaishnaviAddition = new VaishnaviAddition();
 
        System.out.println("byte sum = " + vaishnaviAddition.add((byte)10, (byte)20));
        System.out.println("short sum = " + vaishnaviAddition.add((short)1000, (short)2000));
        System.out.println("int sum = " + vaishnaviAddition.add(100, 200));
        System.out.println("long sum = " + vaishnaviAddition.add(100000L, 200000L));
        System.out.println("float sum = " + vaishnaviAddition.add(12.5F, 7.3F));
        System.out.println("double sum = " + vaishnaviAddition.add(12.5, 7.3));
    }
}