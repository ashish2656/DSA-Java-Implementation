import java.util.Vector;
import java.lang.String;
import java.util.Scanner;

class logic20{
    public static void solve(StringBuilder input,StringBuilder output,int index,Vector<String> ans,Vector<String> mapping)
    {
        if(index>=input.length())
        {
            ans.add(output.toString());
            return;
        }

        int number=input.charAt(index)-'0';
        String value = mapping.get(number);

        for(int i=0;i<value.length();i++)
        {
            output.append(value.charAt(i));
            solve(input,output,index+1,ans,mapping);
            output.deleteCharAt(output.length()-1);
        }
    }
}



public class PhoneKeypadCombinations extends logic20{
   public static void main(String[] args)
   {Scanner sc=new Scanner(System.in);
       StringBuilder input=new StringBuilder();
       System.out.println("here is your didgits");
       input.append(sc.nextLine());
       Vector<String> ans=new Vector<>();

       if(input.length()==0)
       {
           System.out.println("ans");
           return;
       }
       StringBuilder output=new StringBuilder();
       int index=0;
       Vector<String> mapping=new Vector<>(10);
       mapping.add("");
       mapping.add("");
       mapping.add("abc");
       mapping.add("def");
       mapping.add("ghi");
       mapping.add("jkl");
       mapping.add("mno");
       mapping.add("pqrs");
       mapping.add("tuv");
       mapping.add("wxyz");

       solve(input,output,index,ans,mapping);

       System.out.println(ans);

   }

}
