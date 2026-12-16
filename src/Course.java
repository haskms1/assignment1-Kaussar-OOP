public class Course{
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size){
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }
    public String getCourseName(){
        return courseName;
    }
    public String getInstructor(){
        return instructor;
    }

    public void addStudent(Student s, int index){
        if (index >= 0 && index < students.length){
            students[index] = s;
        } else {
            System.out.println("ERROR: Wrong index");
        }
    }
    public double courseAverageGPA(){
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < students.length; i++){
            if (students[i] != null) {
                sum = sum + students[i].getGpa();
                count++;
            }
        }
        if (count == 0){
            return 0.0;
        }
        double average = sum / count;
        return average;
    }
    public Student highestCreditStudent(){
        Student best = null;
        for(int i = 0; i< students.length; i++){
            if (students[i] != null){
                if(best == null){
                    best = students[i];
                } else if(students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }
    public String toString(){
        return "Course:" + courseName + ", instructor:" + instructor + ", students:" + "total seats:" + students.length;
    }
}
