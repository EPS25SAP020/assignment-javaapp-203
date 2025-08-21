package com.cognizant.javaapp203.operation;
import com.cognizant.javaapp203.mathematics.Subtraction;

public class MehathajSubtraction implements Subtraction {
	@Override
    public  int subtract(byte num1, byte num2) {
		int result1 = num1 - num2;
		return result1;
	}
	@Override
	public  int subtract(short num1, short num2) {
		int result2 = num1 - num2;
		return result2;
	}
	@Override
	public  int subtract(int num1, int num2) {
		int result3 = num1 - num2;
		return result3;
	}
	@Override
	public long subtract(long num1, long num2) {
		long result4 = num1 - num2;
		return result4;
	}
	@Override
	public  double subtract(float num1, float num2) {
		double result5 = num1 - num2;
		return result5;
	}
	@Override
	public  double subtract(double num1, double num2) {
		double result6 = num1 - num2;
		return result6;
	}
}