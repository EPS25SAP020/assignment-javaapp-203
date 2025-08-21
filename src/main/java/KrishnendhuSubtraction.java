package com.cognizant.javaapp203.operation;
import com.cognizant.javaapp203.mathematics.Subtraction;


public class KrishnendhuSubtraction implements Subtraction {
	
	
	@Override
	public int subtract(byte num1, byte num2) {
		
		int result=num1-num2;
        return result;
		
	}
	@Override
		public int subtract(short num1, short num2) {		
		int result=num1-num2;
        return result;
		
	}
	@Override
	public int subtract(int num1, int num2) {
		
		int result=num1-num2;
        return result;
		
	}
	
	@Override
	public long subtract(long num1,long num2) {

			 long result=num1-num2;
			 return result;

		}
		@Override
        public double subtract(float num1, float num2) {		
		double result=num1-num2;
        return result;
		
	}
	@Override
	public double subtract(double num1, double num2) {
		
		double result=num1-num2;
        return result;
		
	}
	
 
 
 
 
 }