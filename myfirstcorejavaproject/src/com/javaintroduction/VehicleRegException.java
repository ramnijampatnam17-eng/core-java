package com.javaintroduction;

import java.util.Scanner;

public class VehicleRegException {
	int customerAge;
	String licenceNumber;
	boolean isDriveTestQualified;
	double amount;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		VehicleRegException v = new VehicleRegException();
		try {
		System.out.println("Enter the customerAge: ");
		v.customerAge=sc.nextInt();
		
		System.out.println("Enter the licenceNumber: ");
		v.licenceNumber=sc.next();
		
		System.out.println("Are u qualified in driving test?(true/false):");
		v.isDriveTestQualified=sc.nextBoolean();
		
		System.out.println("Enter the amount: ");
		v.amount=sc.nextDouble();	
		
		if(licenseNumber.length()<8) {
			throw new InvalidLicenseException("invalid license number length should be minimum 8");
			
		}
		}catch{
			
		}
		q
		


	}

}
