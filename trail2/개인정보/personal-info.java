import java.util.*;
public class Main {
    static class Student{
        String name;
        int height;
        double weight;

        public Student(String name, int height, double weight){
            this.name =name;
            this.height = height;
            this.weight = weight;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 5;
        String[] names = new String[n];
        int[] heights = new int[n];
        double[] weights = new double[n];

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            names[i] = sc.next();
            heights[i] = sc.nextInt();
            weights[i] = sc.nextDouble();
            students[i] = new Student(names[i],heights[i],weights[i]);
        }
        // Please write your code here.

        Arrays.sort(students,(a,b)->a.name.compareTo(b.name));
        System.out.println("name");
        for(Student s: students){
            System.out.println(s.name+" "+s.height+" "+s.weight);
        }
        System.out.println();
        Arrays.sort(students,(a,b)->b.height-a.height);
        System.out.println("height");
        for(Student s: students){
            System.out.println(s.name+" "+s.height+" "+s.weight);
        }
    }
}