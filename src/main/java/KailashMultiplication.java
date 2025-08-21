package com.cognizant.javaapp203.operation;

import com.cognizant.javaapp203.mathematics.Multiplication;

public class KailashMultiplication implements Multiplication{
	@Override
	public int multiply(byte num1, byte num2) {
		return (int) (num1 * num2);
	}
	@Override
	public int multiply(short num1, short num2) {
		return (int) (num1 * num2);
	}
	@Override
	public  int multiply(int num1, int num2) {
		return num1 * num2;
	}
	@Override
	public  long multiply(long num1, long num2) {
		return num1 * num2;
	}
	@Override
	public  double multiply(float num1, float num2) {
		return (double) (num1 * num2);
	}
	@Override
	public  double multiply(double num1, double num2) {
		return num1 * num2;
	}
}