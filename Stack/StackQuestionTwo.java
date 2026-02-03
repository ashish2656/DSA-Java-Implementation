import java.util.Stack;




public class StackQuestionTwo {


    public static void push_at_bottom(Stack st,int element)
    {
       if(st.empty())
       {
           st.push(element);
           return ;
       }

       int num =  (int)st.peek();
       st.pop();

       push_at_bottom(st,element);
       st.push(num);

    }

    public static void revers_stack(Stack s)
    {
     if(s.isEmpty())
     {
      return ;
     }

     int num = (int)s.peek();
     s.pop();

     revers_stack(s);

     push_at_bottom(s,num);

    }
    public static void pushAtSortedStack(Stack s, int num) {
        if (s.isEmpty() || (int) s.peek() < num) {
            s.push(num);
        } else {
            int temp = (int) s.peek();
            s.pop();
            pushAtSortedStack(s, num);
            s.push(temp);
        }
    }

    public static void sortStack(Stack s) {
        if (s.isEmpty()) {
            return;
        }
        int num = (int) s.peek();
        s.pop();
        sortStack(s);
        pushAtSortedStack(s, num);
    }




    public static void main(String[] args)
    {
        Stack st = new Stack<>();
        st.push(2);
        st.push(5);
        st.push(1);
        st.push(3);
        st.push(4);

        System.out.println(st);
        push_at_bottom(st,0);
        System.out.println(st);
        revers_stack(st);
        System.out.println(st);
        sortStack(st);
        System.out.println(st);
    }
}
