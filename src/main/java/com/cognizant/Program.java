package com.cognizant.javaapp203.main;

import com.cognizant.javaapp203.operation.SinchanamrAddition;

public class Program {
    public static void main(String[] args) {
        SinchanamrAddition sinchanamrAddition = new SinchanamrAddition();

        System.out.println("byte sum = " + sinchanamrAddition.add((byte)10, (byte)20));
        System.out.println("short sum = " + sinchanamrAddition.add((short)1000, (short)2000));
        System.out.println("int sum = " + sinchanamrAddition.add(100, 200));
        System.out.println("long sum = " + sinchanamrAddition.add(100000L, 200000L));
        System.out.println("float sum = " + sinchanamrAddition.add(12.5f, 7.3f));
        System.out.println("double sum = " + sinchanamrAddition.add(12.5, 7.3));
    }
}
