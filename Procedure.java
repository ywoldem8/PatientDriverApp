package application;

public class Procedure {

	private String procedureName;
	private String procedureDate;
	private String practitionerName;
	private double charge;
	
	public Procedure() {
		procedureName = "";
		procedureDate = "";
		practitionerName = "";
		charge = 0.0;
	}
	
	public Procedure(String procedurename, String precedureDate) {
	
	}
	
	public Procedure(String procedureName, String procedureDate, 
			String practitionerName, double charge) 
	{
		this.procedureName = procedureName;
		this.procedureDate = procedureDate;
		this.practitionerName = practitionerName;
		this.charge = charge;
	}
	
	public String getProcedureName()
	{
		return procedureName;
	}
	
	public String getProcedureDate()
	{
		return procedureDate;
	}
	
	public String getPractitionerName()
	{
		return practitionerName;
	}
	
	public double getCharge()
	{
		return charge;
	}
	
	public void setProcedureName(String procedureName)
	{
		this.procedureName = procedureName;
	}
	
	public void setProcedureDate(String procedureDate)
	{
		this.procedureDate = procedureDate;
	}
	
	public void setPractitionerName(String practitionerName)
	{
		this.practitionerName = practitionerName;
	}
	
	public void setCharge(double charge)
	{
		this.charge = charge;
	}
	
	public String toString() {
		
		return "\tProcedure: " + procedureName + "\n\tProcedureDate= " + procedureDate 
				+ "\n\tPractitioner= " + practitionerName + "\n\tCharge= " + charge + "\n";
	}
	
}