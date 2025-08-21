package com.cognizant.javaapp203.main;
import com.cognizant.javaapp203.operation.FarhanaDivision;
public class Program{
	public static void main(String[] args){
		FarhanaDivision farhanaDivision = new FarhanaDivision();
		
		int result = farhanaDivision.divide(20,4);
		System.out.println(result);
	}
}