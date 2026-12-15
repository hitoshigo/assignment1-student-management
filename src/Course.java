public class Course {
  private String courseName;
  private String instructor;
  private Student[] students;


  public Course(String courseName, String instructor, int size) {
    this.courseName = courseName;
    this.instructor = instructor;
    this.students = new Student[size];
  }

  //add student
  public void addStudent(Student s, int index){
    if(index >= 0 && index < students.length){
        students[index] = s;
    } 
    else {
        System.out.println("Invalid index!");
    }
  }
  //average gpa
  public double courseAverageGPA() {
    double total = 0;
    int count = 0;
    for(int i = 0; i < students.length; i++){
      if(students[i] != null){
        total += students[i].getGpa();
                count++;
      }
    }
    if (count == 0){
      return 0.0;
    }
    return total / count;
  }
  //highest credit student
  public Student highestCreditStudent(){
    Student highest = null;
    for(int i = 0; i < students.length; i++){
      if(students[i] != null){
        if(highest == null){
          highest = students[i];
        }
        if(students[i].getCredits() > highest.getCredits() ){
          highest = students[i];
        }
      }
    }
    return highest;
  }

  //course summary
  public String toString(){
    int count = 0;
    for(int i = 0; i < students.length; i++){
      if(students[i] != null){
        count++;
      }
    }
    return "Course: "+courseName+", Instructor: "+instructor+", Number of students: "+count;
  }
}
