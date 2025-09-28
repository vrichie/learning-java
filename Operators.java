public class Operators {

        public static void main(String[] args){
            int num1=9;
            int num2=5;

            int result=num1 %num2;
//            boolean result=num1 >= num2;
//            float result=num1/num2;
            System.out.println(result);
//          if else statement
            if(num1>=num2){
                System.out.println(num1 + " is greater than "+ num2);
            }else if(num1==num2){
                System.out.println(num1 + " is equal to "+ num2);
            }else{
                System.out.println("try something else");
            }
//            switch
            switch (num1){
                case 1:
                    System.out.println("One");
                    break;
                case 2:
                    System.out.println("Two");
                default:
                    System.out.println(num1);
            }

//            loops
            int i=0;
            System.out.println("While loop");
            while (i<5){
                System.out.println(i);
                i++;
            }
            System.out.println("Do while");
            int j=0;
            do{
                System.out.println(j);
                j++;
            }while(j<5);

            System.out.println("For loops");
            for(int k=0;k<5;k++){
                System.out.println(k);
            }
        }

}

