public final class UndergraduateStudent extends Student
{
    public static final double UNDERGRAD_TUITION = 4000;
	public static final String UND_CLASSIFY = "Undergraduate";
    public UndergraduateStudent(int pID, String pName)
    {
        super(pID, pName);
        setTuition();        // Set the tuition for undergraduates
        setClassification();
		// initialze super class, Student.java for 'pID' and 'Student' values
        // initialze the Student.java's 'tuition' and 'classification' values
    }
    @Override
    public void setTuition()
    {
        tuition = UNDERGRAD_TUITION;
    }
    @Override
    public void setClassification()
    {
        classification = UND_CLASSIFY;
    }
}
