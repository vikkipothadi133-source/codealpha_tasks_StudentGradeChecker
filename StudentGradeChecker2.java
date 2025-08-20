import java.util.Scanner;

class StudentGradeChecker2 {
    public static void main(String[] args){
        System.out.println("Welcome to the Student grade checker >>> ");
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the no of students : ");
        int noOfStudents = input.nextInt();

//  String array is created of input the Student names >>>

        String[] StudentName = new String[noOfStudents];
        int i = 0;
        while(i < noOfStudents) {
            System.out.print("Enter the name of the Student " + (i+1) +" : ");
            StudentName[i] = input.next();
            i++;
        }
//  int array is created to input the grades of the student >>>

        int[] studentsGrades = new int[noOfStudents];
        int j = 0;
        while(j < noOfStudents){
            System.out.print("Enter the grades of the student  " + (j+1) +" : ");
            studentsGrades[j] = input.nextInt();
            j++;
        }
        System.out.println("<<<<< Student details >>>>>");
        System.out.printf("%-15s  %-10s\n" ,"StudentName","Grade");
        for (int k = 0; k < noOfStudents;k++) {
            System.out.printf("%-15s  %-10d\n", StudentName[k], studentsGrades[k]);
        }

        System.out.println();
        System.out.println();

        int highGrade = highestGrade(studentsGrades);
        System.out.println( "highest grade is : " + highGrade);
        int low = lowestGrade(studentsGrades);
        System.out.println("Lowest grade is : " + low);
        double avg = avg(studentsGrades);
        System.out.println("The average of the grades : " + avg);







    }
    public static int highestGrade(int[] studentGrades){
        int max = studentGrades[0];
        for (int i = 1; i < studentGrades.length ; i++) {
            if(max < studentGrades[i]){
                max = studentGrades[i];
            }
        }
        return max;
    }
    public static int lowestGrade(int[] studentGrades){
        int low = studentGrades[0];
        for(int i = 1 ; i < studentGrades.length;i++){
            if(low > studentGrades[i]){
                low = studentGrades[i];
            }
        }
        return low;
    }
    public static double avg(int[] studentGrades){
        int sum = 0;
        for (int i = 0; i < studentGrades.length; i++) {
            sum += studentGrades[i];
        }
        int avg = sum / studentGrades.length;
        return avg;
    }

}

