package com.cognizant.javaapp203.main;

import com.cognizant.javaapp203.operation.MavikkaDivision;

public class App {
    public static void main(String[] args) {	
		MavikkaDivision mavikkaDivision = new MavikkaDivision();
		
		int result = mavikkaDivision.divide(10,2);

		System.out.println(result);
		
    }
}