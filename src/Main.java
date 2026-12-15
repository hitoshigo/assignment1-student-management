public class Main {
  //find the highest gpa student
  public static Student getTopStudent(Student[] arr){
    Student top = null;
    for(int i = 0; i < arr.length; i++){
      if(arr[i] != null){
        if(top == null){
          top = arr[i];
        }
        if(arr[i].getGpa() > top.getGpa()){
          top = arr[i];
        }
      }
    }
    return top;
  }
  //numbers of honors students
  public static int countHonors(Student[] arr){
    int count = 0;
    for(int i = 0; i < arr.length; i++){
      if(arr[i] != null && arr[i].isHonors()){
        count++;
      }
    }
    return count;
  }

  //total credits earned
  public static int totalCredits(Student[] arr){
    int total = 0;
    for(int i = 0; i < arr.length; i++){
      if(arr[i] != null){
        total += arr[i].getCredits();
      }
    }
    return total;
  }

  //students records
  public static void main(String[] args){
    Student s1 = new Student("Arman Utgenov", "S001", "Computer Science");
    Student s2 = new Student("Azhar Utebaev", "S002", "Engineering");
    Student s3 = new Student("Murat Muratov", "S003", "Mathematics");
    Student s4 = new Student("Darkhan Taibek", "S004", "Physics");
    Student s5 = new Student("Ali Askar", "S005", "Computer Science");

    //update gpa
    s1.updateGPA(3.8);
    s2.updateGPA(3.2);
    s3.updateGPA(3.9);
    s4.updateGPA(2.9);
    s5.updateGPA(3.6);

    //add creits
    s1.addCredits(60);
    s2.addCredits(45);
    s3.addCredits(75);
    s4.addCredits(30);
    s5.addCredits(55);

    //student array
    Student[] students = {s1, s2, s3, s4, s5};

    //print student info
    System.out.println("Student Info:");
    for(int i = 0; i < students.length; i++){
      System.out.println(students[i]);
    }

    //array processing
    System.out.println("\nArray Info:");
    System.out.println("Top student: " + getTopStudent(students).getName());
    System.out.println("Honors students: " + countHonors(students));
    System.out.println("Total credits: " + totalCredits(students));

    //create course
    Course course = new Course("Object Oriented Programming", "Professor Smith", 5);

    //adding students to course
    for(int i = 0; i < students.length; i++){
      course.addStudent(students[i], i);
    }

    //course results
    System.out.println("\nCourse Info:");
    System.out.println(course);
    System.out.println("Average GPA: "+course.courseAverageGPA());
    Student highest = course.highestCreditStudent();
    if(highest != null){
      System.out.println("Highest credit student: "+highest.getName());
    }
  }
}
