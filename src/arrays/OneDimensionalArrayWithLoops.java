package arrays;

public class OneDimensionalArrayWithLoops {

	public static void main(String[] args) {
		
		int StudentID[] = new int[5];
		StudentID[0] = 15103022;
		StudentID[1] = 15103024;
		StudentID[2] = 15103026;
		StudentID[3] = 15103029;
		StudentID[4] = 15103021;
		
		int ArraySize = StudentID.length;
		
		System.out.println("Length of the array is: " + ArraySize);
		
		for (int i = 0; i<ArraySize; i++) {
			System.out.println("Student iD is: " + StudentID[i]);
		}

	}

}
