import java.sql.SQLOutput;
import java.util.Stack;

public class StackQuestion {



        public static Boolean Valid_paranthesis(String s) {
            Stack<Character> st = new Stack<>();

            for (int i = 0; i < s.length(); i++) {
                char currentChar = s.charAt(i);

                // Push opening brackets onto the stack
                if (currentChar == '(' || currentChar == '[' || currentChar == '{') {
                    st.push(currentChar);
                }
                // Check for matching closing brackets
                else {
                    if (st.isEmpty()) {
                        return false; // Stack is empty but encountered a closing bracket
                    }

                    char top = st.peek();

                    // Check if the top of the stack matches the current closing bracket
                    if ((currentChar == ')' && top == '(') ||
                            (currentChar == '}' && top == '{') ||
                            (currentChar == ']' && top == '[')) {
                        st.pop();
                    } else {
                        return false; // Mismatched closing bracket
                    }
                }
            }

            // If stack is empty, all opening brackets had matching closing brackets
            return st.isEmpty();
        }
   public static Boolean isoperator(char ch)
   {
       if(ch=='+')
       {return true;}
       else if (ch=='-')
       {return true;}
       else if(ch == '/')
       {return true;}
      else if(ch=='*')
      {return true;}
       else {
           return false;
       }

   }
          public static Boolean Redudant_brackets(String s)
          {
              Stack<Character> st = new Stack<>();
              for(int i = 0;i<s.length();i++)
               {
                 char ch = s.charAt(i);

                     if(ch == '(' || isoperator(ch))
                       {
                           st.push(ch);
                       }
                     else
                      {
                          if(ch==')')
                             {
                               boolean isR = true;
                               while(st.peek()!='(')
                             {
                                char top = st.peek();
                                if(isoperator(top))
                              {
                                isR =  false;
                              }
                                 st.pop();
                              }
                         if(isR == true)
                         {
                          return true;
                         }
                         st.pop();
                      }
               }
              }
              return false;
          }

    public static void main(String[] args)
    {
        String test1 = "({[]})";  // Balanced
        String test2 = "({[})";   // Not balanced
        String test3 = "(()[])";  // Balanced
        String test4 = "(]";      // Not balanced

        System.out.println("Test 1: " + Valid_paranthesis(test1)); // true
        System.out.println("Test 2: " + Valid_paranthesis(test2)); // false
        System.out.println("Test 3: " + Valid_paranthesis(test3)); // true
        System.out.println("Test 4: " + Valid_paranthesis(test4)); // false

    String one = "((A+B))";
    String two = "(A+B)";

        System.out.println(Redudant_brackets(one));
        System.out.println(Redudant_brackets(two));

    }

}
