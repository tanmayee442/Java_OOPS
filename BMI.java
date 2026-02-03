import java.util.Scanner;

class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightPound = sc.nextDouble();

        System.out.print("Enter height in inches: ");
        double heightInch = sc.nextDouble();

        double weightKg = weightPound * 0.45359237;
        double heightM = heightInch * 0.0254;

        double bmi = weightKg / (heightM * heightM);
        System.out.println("BMI: " + bmi);

        if (bmi < 18.5)
            System.out.println("Underweight");
        else if (bmi < 25)
            System.out.println("Normal");
        else if (bmi < 30)
            System.out.println("Overweight");
        else
            System.out.println("Obese");
    }
}
