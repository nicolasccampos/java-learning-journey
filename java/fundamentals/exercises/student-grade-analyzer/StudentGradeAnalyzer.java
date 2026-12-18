class StudentGradeAnalyzer {
    
    
    public static void main(String[] args) {
        String[] studentNames = {"Ana", "Bruno", "Carla", "Diego"};
        double[] grades = {8.5, 5.0, 7.0, 6.0};
        double approvalRating = 6;
        
        int count = studentNames.length;
        double average = averageClass(grades, count);
        int aproved = aprovedStudent(grades, approvalRating);
        int reproved = reprovedStudent(grades, approvalRating);
        String[] studentStatuses = determineStudentStatuses(grades, approvalRating);

        
        System.out.println("===== STUDENT GRADE ANALYZER =====");
        System.out.println("List of students and their grades:");
        listStudents(studentNames, grades, studentStatuses);
        System.out.println();
        
        System.out.printf("Class average: %.2f%n", average);
        System.out.printf("Approved students: %d%n", aproved);
        System.out.printf("Repproved students: %d%n", reproved);
        
    }
    public static void listStudents(String[] studentNames, double[] grades, String[] studentStatuses){
        for(int i = 0; i < studentNames.length; i++){
            System.out.printf(
                "%s - %.2f - %s%n",
                studentNames[i],
                grades[i],
                studentStatuses[i] 
            );
        }  
    }
    public static double averageClass(double[] grades, int count){
        double average = 0;
        double sum = 0;
        for(int i = 0; i < grades.length; i++){
            sum += grades[i];
        }
        average += sum / count;
        return average;
    }
    public static int aprovedStudent(double[] grades, double approvalRating){
        int aproved = 0;
        for(int i = 0; i < grades.length; i++){
            if(grades[i] >= approvalRating){
                aproved++;
            }
        }
        return aproved;
    }
    public static int reprovedStudent(double[] grades, double approvalRating){
        int reproved = 0;
        for(int i = 0; i < grades.length; i++){
            if(grades[i] < approvalRating){
                reproved++;
            }
        }
        return reproved;
    }
    
    public static String[] determineStudentStatuses(double[] grades, double approvalRating){
        String[] determineStatuses = new String[grades.length];

        for(int i = 0; i < grades.length; i++){
            if(grades[i] >= approvalRating){
                determineStatuses[i] = "Approved";
            }else{
                determineStatuses[i] = "Not approved";
            }
        }
        return determineStatuses;
    }
}