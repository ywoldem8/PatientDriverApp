/*
 * Class: CMSC203 
 * Instructor: Dr. Ahmed Tarek
 * Description: The patient program is a program that reads in the patient’s information, 
 * the medical procedures that the patient had, and the total charges. 
 * After reading in the information provided by the patient, the program displays the patient’s information, 
 * information about all three procedures, and a calculated total charges of all procedures to the console.
 * Due: 02/26/2026
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Yisihak Woldemariam
*/

package application;
import java.util.Scanner;
public class PatientDriverApp {

	public static void main(String[] args) {
		
		Scanner userInput = new Scanner(System.in); 
		
		Patient patient = new Patient();
		
	// Prompting and Reading in Patient's(User's) Information
		System.out.println("Enter your first name:");
		patient.setFirstName(userInput.nextLine());
		
		System.out.println("Enter your middle name:");
		patient.setMiddleName(userInput.nextLine());
		
		System.out.println("Enter your last name:");
		patient.setLastName(userInput.nextLine());
		
		System.out.println("Enter your Address:");
		patient.setStreetAddress(userInput.nextLine());
		
		System.out.println("Enter your city:");
		patient.setCity(userInput.nextLine());
		
		System.out.println("Enter your state:");
		patient.setState(userInput.nextLine());
		
		System.out.println("Enter your zipcode:");
		patient.setZipCode(userInput.nextLine());
		
		System.out.println("Enter your phone number:");
		patient.setPatientPhoneNum(userInput.nextLine());
		
		System.out.println("Enter emergency contact name:");
		patient.setEmergencyContactName(userInput.nextLine());
		
		System.out.println("Enter emergency contact number:");
		patient.setEmergencyContactNum(userInput.nextLine());
		
	// Reading in Procedure information and Setting values for procedure #1
		Procedure procedure1 = new Procedure();
		
		System.out.println("Enter procedure name:");
		procedure1.setProcedureName(userInput.nextLine());
		
		System.out.println("Enter procedure date:");
		procedure1.setProcedureDate(userInput.nextLine());
		
		System.out.println("Enter practitioner name:");
		procedure1.setPractitionerName(userInput.nextLine());
		
		double Charge;
		while (true) {
		    System.out.println("Enter charged amount for procedure one:");
		    
		    if (userInput.hasNextDouble()) {
		        Charge = userInput.nextDouble();
		        userInput.nextLine();
		        if (Charge >= 0) {
		            break;
		        } else {
		            System.out.println("Charged amount should be zero or more.");
		        }
		    } else {
		        System.out.println("Invalid Input. Charged amount should be a number.");
		        userInput.next();
		        }
		}
		procedure1.setCharge(Charge);
		
	// Reading in Procedure information and Setting values for procedure #2
		Procedure procedure2 = new Procedure();
		
		System.out.println("Enter procedure name:");
		procedure2.setProcedureName(userInput.nextLine());
		
		System.out.println("Enter procedure date:");
		procedure2.setProcedureDate(userInput.nextLine());
		
		System.out.println("Enter practitioner name:");
		procedure2.setPractitionerName(userInput.nextLine());
		
	
		while (true) {
		    System.out.println("Enter charged amount for procedure two:");
		    
		    if (userInput.hasNextDouble()) {
		        Charge = userInput.nextDouble();
		        userInput.nextLine();
		        if (Charge >= 0) {
		            break;
		        } else {
		            System.out.println("Charged amount should be zero or more.");
		        }
		    } else {
		        System.out.println("Invalid Input. Charged amount should be a number.");
		        userInput.next();
		    }
		}
		procedure2.setCharge(Charge);
		
	// Reading in Procedure information and Setting values for procedure #1
		Procedure procedure3 = new Procedure();
		
		System.out.println("Enter procedure name:");
		procedure3.setProcedureName(userInput.nextLine());
		
		System.out.println("Enter procedure date:");
		procedure3.setProcedureDate(userInput.nextLine());
		
		System.out.println("Enter practitioner name:");
		procedure3.setPractitionerName(userInput.nextLine());
		
		while (true) {
		    System.out.println("Enter charged amount procedure three:");
		    
		    if (userInput.hasNextDouble()) {
		        Charge = userInput.nextDouble();
		        userInput.nextLine();
		        if (Charge >= 0) {
		            break;
		        } else {
		            System.out.println("Charged amount should be zero or more.");
		        }
		    } else {
		        System.out.println("Invalid Input. Charged amount should be a number.");
		        userInput.next();
		    }
		}
		procedure3.setCharge(Charge);
	
		
	// Getting Total Charge
		double total = procedure1.getCharge() + procedure2.getCharge()
						+ procedure3.getCharge();
		
		System.out.println(patient);
		System.out.println(procedure1);
		System.out.println(procedure2);
		System.out.println(procedure3);
		System.out.println("Total Charges: $" + total + "\n" );
		
		System.out.println("Student Name: Yisihak B. Woldemariam");
		System.out.println("MC#: M21236645");
		System.out.println("Due Date: 02/26/2026");
		
	
		userInput.close();
		System.exit(0);
	}

}
