/*
    Starter code
*/
public abstract class Student
{
    private int ID;
    private String lastName;
    protected double tuition;
	protected String classification;
	
    public Student(int pID, String pName)
    {
        setLastName(pName);
        setId(pID);
		// set the 'ID' and 'lastname', DO NOT assign values
    }
    public void setId(int idNum)
    {
        this.ID = idNum;
    }
    public void setLastName(String pName)
    {
        this.lastName = pName;
    }
    public int getId()
    {
        return ID;
    }
    public String getLastName()
    {
        return lastName;
    }
    public double getTuition()
    {
        return tuition;
    }
    public String getClassification()
    {
        return classification;
    }
	// no concrete code for abstract methods
    public abstract void setTuition();
	public abstract void setClassification();
}
