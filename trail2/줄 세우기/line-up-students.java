import java.util.*;
public class Main {
    static class Student implements Comparable<Student>{
        int height;
        int weight;
        int num;

        public Student(int height, int weight, int num){
            this.height = height;
            this.weight = weight;
            this.num = num;
        }

        @Override
        public int compareTo(Student other){
            if(height != other.height){
                return other.height - height;
            }else if(weight != other.weight){
                return other.weight - weight;
            }else{
                return num - other.num;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] height = new int[n];
        int[] weight = new int[n];

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
            weight[i] = sc.nextInt();
            students[i] = new Student(height[i],weight[i],i+1);
        }
        // Please write your code here.

        Arrays.sort(students);

        
        for(Student student: students){
            System.out.println(student.height + " " + student.weight + " " + student.num);
        }
    }
}