package com.cognizant.javaapp203.mathematics;
import com.cognizant.javaapp203.mathematics.Multiplication;

public class AbishuaMultiplicationImpl implements Multiplication{
	
		public short multiply(byte num1, byte num2) {
			short res = (short) (num1 * num2);
			return res;
		}
	
		public int multiply(short num1, short num2) {
			int result = num1 * num2;
			return result;
		}
	
		public long multiply(int num1, int num2) {
			long result = num1 * num2;
		
			return result;
		}
	
		public long multiply(long num1, long num2) {
			long result = num1 * num2;
			return result;
		}
	
		public double multiply(float num1, float num2) {
			double result = num1*num2;
			return result;
		}
	
		public double multiply(double num1, double num2) {
				return num1 * num2;
	
		}
		
}