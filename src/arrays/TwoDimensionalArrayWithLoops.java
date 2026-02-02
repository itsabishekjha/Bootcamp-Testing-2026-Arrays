package arrays;

public class TwoDimensionalArrayWithLoops {

	public static void main(String[] args) {
		
		int StudentID[][] = new int[2][2];
		
		StudentID[0][0] = 15103022;
		StudentID[0][1] = 15103024;
		StudentID[1][0] = 15103026;
		StudentID[1][1] = 15103029;
		
		int ArraySize = StudentID.length;
		
		for (int i = 0; i < ArraySize; i++) {
			for (int j = 0; j < StudentID[i].length; j++) {
				System.out.println("Student ID is: " + StudentID[i][j]);
			}
		}

	}

}
