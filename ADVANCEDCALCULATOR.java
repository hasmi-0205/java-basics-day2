public class ADVANCEDCALCULATOR {
    public static void main(String[] args){
        int a = 12;
        int b = 4;
        char op = '%';

        if(op=='+') {
            System.out.println(a + b);
        } else if (op=='-') {
            System.out.println(a-b);
        }
        else if(op == '*'){
            System.out.println(a*b);
        }
        else if(op == '%'){
            System.out.println(a%b);
        }
        else if(op == '/'){
            if(b==0){
                System.out.println("Cannot divide by zero");
            }else {
                System.out.println(a/b);
            }
        }
        else{
            System.out.println("Invalid operator");
        }
    }
}
