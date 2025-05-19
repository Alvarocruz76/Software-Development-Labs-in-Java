public final class GraduateStudent extends Student
{
    public static final double GRAD_TUITION = 6000;
	public static final String GRAD_CLASSIFY = "Graduate";
    public GraduateStudent(int pID, String pName)
    {
        super(pID, pName);
        setTuition();
        setClassification();
		// initialze super class, Student.java for 'pID' and 'Student' values
        // initialze the Student.java's 'tuition' and 'classification' values
    }
    @Override
    public void setTuition()
    {
        tuition = GRAD_TUITION;
    }
    @Override
    public void setClassification()
    {
        classification = GRAD_CLASSIFY;
    }
}
