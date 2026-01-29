import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class QuantityMeasurementApp {

    public static class Feet {
        private Float value;

         Feet(Float value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null || getClass() != obj.getClass())
                return false;

            Feet feet = (Feet) obj;
            return value.equals(feet.value);
        }

    }

    public static class Inches{

        private Float value;

         Inches(Float value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null || getClass() != obj.getClass())
                return false;

            Inches inches = (Inches) obj;
            return value.equals(inches.value);
        }


    }

    public static void demonstrateFeetEquality(Scanner sc){
        System.out.println("Enter first feet value ");
       float f1= sc.nextFloat();

        System.out.println("Enter second feet value");
        float f2 = sc.nextFloat();

        Feet feet1= new Feet(f1);
        Feet feet2= new Feet(f2);

        System.out.println("Feet equal " + feet1.equals(feet2));



    }

    public static void demonstrateinchesEquality(Scanner sc){
        System.out.println("Enter First inches value");
        Float i1= sc.nextFloat();

        System.out.println("Enter second inches value");
        Float i2= sc.nextFloat();

        Inches inch1= new Inches(i1);
        Inches inch2= new Inches(i2);

        System.out.println("Inches equal " + inch1.equals(inch2));

    }

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        demonstrateFeetEquality(sc);
        demonstrateinchesEquality(sc);

        }



         }
