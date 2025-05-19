/*
starter code
*/

public class Lab2
{
    public static void main(String[] args)
    {
        Student students[] = new Student[5];
        int i;
        students[0] = new UndergraduateStudent(111, "Snoopy");
        students[1] = new UndergraduateStudent(122, "Scoopy-Do");
		System.out.println("\n\n\n\nUndergraduate Students:");
		
        for(i = 0; i < 2; ++i) 
		{
			System.out.println("Student ID: " +
			                    students[i].getId() + ", Name: " +
			                    students[i].getLastName() + ", Tuition: " +
			                    students[i].getTuition() + " per year, " +
			                    "Student Class is: " + students[i].getClassification());
		}
		// NOTE: output for first UndergraduateStudent should be:
		// "Student ID: 111, Name: Lambert, Tuition: 4000 per year, Student Class is: Undergraduate"
		students[2] = new GraduateStudent(222, "Charlie Brown");
        students[3] = new GraduateStudent(333, "Shaggy");
		System.out.println("\n\n\nGraduate Students:");
		for ( i = 2 ; i <= 3; ++i) {
            System.out.println("Student ID: " +
                               students[i].getId() + ", Name: " +
                               students[i].getLastName() + ", Tuition: " +
                               students[i].getTuition() + " per year, " +
                               "Student Class is: " + students[i].getClassification());
		}
		// REUSE the students[] array and create two GraduateStudent objects
		// Initialize with ID and lastname values
		// Print the two graduates with identical "for loop"
		// use very similar code as above...
		
		
		
		System.out.println("\n\n\nProgrammer is: Edwin Lin\n\n\n\n");
    }
}
