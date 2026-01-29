import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class QuantityMeasurementApp {

    class Feet {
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

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        QuantityMeasurementApp height= new QuantityMeasurementApp();
        System.out.println("Enter first height in feet");
        Feet f1 = height.new Feet(sc.nextFloat());

        System.out.println("Enter Second height to compare in feet");
        Feet f2= height.new Feet(sc.nextFloat());

        if (f1.equals(f2)) {
            System.out.println("heights are equal");
        }
        else {
            System.out.println("Heights are not equal");
        }
        sc.close();
        System.out.println("hello");

        }



         }
