package com.cognizant.javaapp203.operation;

import com.cognizant.javaapp203.mathematics.Addition;

public class ShiyamalaaAddition implements Addition {

    @Override
    public int add(byte num1, byte num2) {
        return num1 + num2;
    }

    @Override
    public int add(short num1, short num2) {
        return num1 + num2;
    }

    @Override
    public int add(int num1, int num2) {
        return num1 + num2;
    }

    @Override
    public long add(long num1, long num2) {
        return num1 + num2;
    }

    @Override
    public double add(float num1, float num2) {
        return num1 + num2;
    }

    @Override
    public double add(double num1, double num2) {
        return num1 + num2;
    }
}
