package conditions;

public class conditions {
   
    public static void main(String[] args) {

        int tempratura = 9;

        if (tempratura > 30) {
            System.out.println("The weather is very hoot");
        } else if (tempratura >= 19) {
            System.out.println("The weather is warm");
        } else {
            System.out.println("The weather cold");
        }

        System.out.println("======== TERNORY operator =========");

        int number = 10;

        // if(number % 2 == 0 ) {
        // System.out.println(" even number");
        // } else{
        // System.out.println("odd number");
        // }

        String message = (number % 2 == 0) ? "even number" : "odd number";

        System.out.println(message);

        System.out.println("======== SWITCH =========");

        char grade = 'Y';

        switch (grade) {
            case 'A':
                System.out.println("Exellent!");
                break;
            case 'B':
                System.out.println("Good!");
                break;
            case 'F':
                System.out.println("Fail!");
                break;
            default:
                System.out.println("Invalid grade!");
        }
    }
}
