import java.util.Stack;

public class Stack_question {

   public static int getmin(Stack s,int num)
   {
   if(s.isEmpty() || (int)s.peek() <= num)
   {
    int ch = (int)s.peek();
    return ch;
   }
   num = (int)s.peek();
   s.pop();
   getmin(s,num);
   s.push(num);
   return num;
   }

    public static void main(String[] args)
    {
        Stack st = new Stack<>();
        st.push(2);
        st.push(4);
        st.push(8);
        st.push(3);
        st.push(9);
         int num = 0;
        int min = getmin(st,num);

        System.out.println(min);
    }


}
