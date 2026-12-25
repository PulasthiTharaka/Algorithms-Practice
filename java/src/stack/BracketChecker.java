package stack;

public class BracketChecker {

    public static void checkParentheses(String input){

        final int len = input.length();
        CharStack stackx=new CharStack(len);

        for(int i=0; i<len; i++){

            if(input.charAt(i)=='('){
                stackx.push(input.charAt(i));
                continue;
            }else if (input.charAt(i)==')'){

                if(stackx.isEmpty()){

                    System.out.println("Invalid parentheses");
                    return;
                }else{
                    stackx.pop();

                }

            }
        }
        if(stackx.isEmpty()){
            System.out.println("Valid parentheses");
        }else{
            System.out.println("Invalid parentheses");
        }

    }
}
