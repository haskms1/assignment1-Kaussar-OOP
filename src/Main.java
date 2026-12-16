public class Main {
    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i].getGpa() > top.getGpa()){
                top = arr[i];
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr){
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i].isHonors()== true){
                count++;
            }
        }
        return count;
    }//13:20 тамак жеу 25мин потом жалгастыру.
    public static int totalCredits(Student[] arr){
        int sum = 0;
        for(int i = 0; i< arr.length; i++){
            sum = sum + arr[i].getCredits();
        }
        return sum;
    }
    public static void main(String[] args){
        Student s1 = new Student("Aigerim Nurlan", 1, "Data Science");
        Student s2 = new Student("Madiyar Omarkhan", 2, "Electronic Engineering");
        Student s3 = new Student("Meden Kundyzhan", 3, "Software Engineering");
        Student s4 = new Student("Aizhan Bishenkul", 4, "Computer Science");
        Student s5 = new Student("Akmangdailym Zhuban", 5, "Cyber Security");
        s1.updateGPA(3.2);
        s1.addCredits(12);

        s2.updateGPA(3.7);
        s2.addCredits(15);

        s3.updateGPA(3.6);
        s3.addCredits(18);

        s4.updateGPA(3.9);
        s4.addCredits(26);

        s5.updateGPA(3.8);
        s5.addCredits(20);
//studenty chototam toString()s
        System.out.println("-------Students-------");
        System.out.println(s1.toString());
        System.out.println(s2.toString());
        System.out.println(s3.toString());
        System.out.println(s4.toString());
        System.out.println(s5.toString());

        Student[] all = new Student[5];
        all[0] = s1;
        all[1] = s2;
        all[2] = s3;
        all[3] = s4;
        all[4] = s5;

        System.out.println("\n-------Array-------");
        Student top = getTopStudent(all);
        System.out.println("Top student:" + top.getName());
        System.out.println("GPA " + top.getGpa());
        System.out.println("Honors students:" + countHonors(all));
        System.out.println("Total credits:" + totalCredits(all));

        Course course1 = new Course("Object Oriented Programming", "Madina", 5);
        course1.addStudent(s1, 0);
        course1.addStudent(s2, 1);
        course1.addStudent(s3, 2);
        course1.addStudent(s4, 3);
        course1.addStudent(s5, 4);

        System.out.println("\n-------Course-------");
        System.out.println(course1.toString());
        System.out.println("Average GPA:" + course1.courseAverageGPA());
        Student maxCredits = course1.highestCreditStudent();
        System.out.println("max credit student:" + maxCredits.getName());

    }
}