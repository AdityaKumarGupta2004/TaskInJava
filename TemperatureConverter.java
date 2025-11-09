import java.util.Scanner;
 class TemperatureConverter{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Any Temperature Value");
        double temp=sc.nextDouble();
        System.out.println("Please Enter Temperature scale of given value");
        System.out.println(" 'C' for Celcius &  'F' for Forenheight ");
        char scale=sc.next().charAt(0);
        double celsius;
        switch(Character.toUpperCase(scale))
        {
            case 'C':
            {
            celsius=temp;
            break;
           
            }
            case 'F':
            {
                celsius=((temp-32)*5)/9;
               break;
            }
            default:
            System.out.println("Invalid temperature scale");
            return;
        }
      
        double fahrenheit = (celsius * 9 )/ 5 + 32;
        System.out.println("Celsius: " + celsius + " C");
        System.out.println("Fahrenheit: " + fahrenheit + " F");
      
      
        
    }   

} 
    
