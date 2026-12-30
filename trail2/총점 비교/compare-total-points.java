import java.util.*;
public class Main {
    static class Student implements Comparable<Student>{
        String name;
        int score1;
        int score2;
        int score3;

        public Student(String name, int score1, int score2, int score3){
            this.name = name;
            this.score1 = score1;
            this.score2 = score2;
            this.score3 = score3;
        }

        @Override
        public int compareTo(Student other){
            return (this.score1+this.score2+this.score3) - (other.score1+other.score2+other.score3);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int score1 = sc.nextInt();
            int score2 = sc.nextInt();
            int score3 = sc.nextInt();
            students[i] = new Student(name, score1, score2, score3);
        }
        // Please write your code here.
        Arrays.sort(students);

        for(Student student : students){
            System.out.printf("%s %d %d %d\n",student.name,student.score1,student.score2,student.score3);
        }
    }
}