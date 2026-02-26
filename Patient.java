package application;

public class Patient {
	
	private String firstName; 
	private String middleName;
	private String lastName;
	
	private String streetAddress;
	private String city;
	private String state;
	private String zipCode;
	private String patientPhoneNum;
	
	private String emergencyContactName;
	private String emergencyContactNum;

	/* 
	 * Parameter is what is inside the parenthesis	 
	 * A constructor named Patient(Same as the class name)		
	*/
	
	// no-args constructor
	public Patient() {
		
	}
	
	public Patient(String firstName, String middleName, String lastName) {
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
	}
	public Patient (String firstName, String middleName, String lastName,
					String streetAddress, String city, String state, 
					String zipCode, String patientPhoneNum,
					String emergencyContactName, String emergencyContactNum)
	{
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		
		this.streetAddress = streetAddress;
		this.city = city;
		this.state = state;
		this.zipCode = zipCode;
		this.patientPhoneNum = patientPhoneNum;
		
		this.emergencyContactName = emergencyContactName;
		this.emergencyContactNum = emergencyContactNum;
	}
	
	// Getter method that returns the values of the data fields
	public String getFirstName()
	{
		return firstName;
	}
	public String getMiddleName()
	{
		return middleName;
	}
	public String getLastName()
	{
		return lastName;
	}
	public String getStreetAddress()
	{
		return streetAddress;
	}
	public String getCity()
	{
		return city;
	}
	public String getState()
	{
		return state;
	}
	public String getZipCode ()
	{
		return zipCode;
	}
	public String getPatientPhoneNum()
	{
		return patientPhoneNum;
	}
	public String getEmergencyContactName()
	{
		return emergencyContactName;
	}
	public String getEmergencyContactNum()
	{
		return emergencyContactNum;
	}
	
	// Setter method that sets the current data field to the supplied value
	public void setFirstName(String firstName)
	{
		this.firstName = firstName;
	}
	public void setMiddleName(String middleName)
	{
		this.middleName = middleName;
	}
	public void setLastName(String lastName)
	{
		this.lastName = lastName;
	}
	public void setStreetAddress(String streetAddress)
	{
		this.streetAddress = streetAddress;
	}
	public void setCity(String city)
	{
		this.city = city;
	}
	public void setState(String state)
	{
		this.state = state;
	}
	public void setZipCode(String zipCode)
	{
		this.zipCode = zipCode;
	}
	public void setPatientPhoneNum(String patientPhoneNum)
	{
		this.patientPhoneNum = patientPhoneNum;
	}
	public void setEmergencyContactName(String emergencyContactName)
	{
		this.emergencyContactName = emergencyContactName;
	}
	public void setEmergencyContactNum(String emergencyContactNum)
	{
		this.emergencyContactNum = emergencyContactNum;
	}


	public String buildFullName() {
		return firstName + " " + middleName + " " + lastName;
	}

	public String buildAddress() {
		return streetAddress+ " " +city+ " " + state + " " +zipCode;
	}

	public String buildEmergencyContact() {
		return emergencyContactName + " " + emergencyContactNum;
	}
	
	public String toString() {
		return "\nPatient info:\n" + " Name:" + firstName + " " + middleName +" "+ lastName + "\n" +
				" Address: " + streetAddress+ " " +city+ " " + state + " " +zipCode + "\n" + 
				" Emergency Contact: " +emergencyContactName + " " + emergencyContactNum+"\n";
	}
}