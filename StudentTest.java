import java.util.Scanner;
class Student{
    private int[] marks=new int[5];
    void setMarks(int index,int value){
        if(value>=0 && value<=100)
            marks[index]=value;
        else{
            System.out.println("Invalid marks for subject "+(index+1));
            marks[index]=0;
        }
    }
    int calculateTotal(){
        int total=0;
        for(int m:marks)
            total+=m;
        return total;
    }
    double calculatePercentage(){
        return calculateTotal()/5.0;
    }
}
public class StudentTest{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Student s=new Student();

        for(int i=0;i<5;i++){
            System.out.print("Enter marks for subject "+(i+1)+": ");
            int m=sc.nextInt();
            s.setMarks(i,m);
        }

        System.out.println("Total Marks: "+s.calculateTotal());
        System.out.println("Percentage: "+s.calculatePercentage()+"%");
    }
}
