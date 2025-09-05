import java.util.Scanner;
class Converter{
    public static void main(String[] args) {
        
    }
    public void convert(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose conversion type:");
        int choice = 0;
        do {
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Kilometers to Miles");
        System.out.println("4. Miles to Kilometers");
        System.out.println("5. Kilograms to Pounds");
        System.out.println("6. Pounds to Kilograms");
        System.out.print("Enter your choice (1-6): ");
        choice = scanner.nextInt();
        swtich(choice){
            case 1:
            break;
            case 2:
            break;
            case 3:
            break;
            case 4:
            break;
            case 5:
            break;
            case 6:
            break;
            default:
            System.out.println("Invalid choice. Please try again.");
            break;
        }
        }
        while(choice !=6);
    }
}