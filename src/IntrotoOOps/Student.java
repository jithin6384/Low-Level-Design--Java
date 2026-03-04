package IntrotoOOps;

public class Student {
     String name;
     int id;

    private int totalProblemsSolved;

        Student(String name, int id){
        this.name = name;
        this.id = id;
    }
    //copy constructor
    public void solvesProblem(int count){
        System.out.println(name + " total problem solved before: " + totalProblemsSolved);
        totalProblemsSolved += count;
        System.out.println(name + " total problem solved after: " + totalProblemsSolved);
    }
//
//    Student(String name, int id){
//        this.name = name;
//        this.id = id;
//    }
}
