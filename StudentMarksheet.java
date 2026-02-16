import java.util.Scanner;
class StudentMarksheet
{
    public static void main(String args[])
    {
        int i;
        int sum=0;
        int count=0;
        Scanner s1=new Scanner(System.in);

        System.out.println("Enter the marks of each Subject::");

        int a[]=new int[6]; 
        for(i=0;i<6;i++)
        {
            System.out.print("Subject"+(i+1)+"::");
            a[i]=s1.nextInt();
            sum=sum+a[i];
            if(a[i]<35)
            {
                count++;
            }
         

        }
        System.out.println(" ");
        System.out.println("------- MARKSHEET -------");
        System.out.println(" ");
        System.out.println("English = "+a[0]);
        System.out.println("Marathi = "+a[1]);
        System.out.println("Hindi = "+a[2]);
        System.out.println("Math = "+a[3]);
        System.out.println("Science = "+a[4]);
        System.out.println("Social Science = "+a[5]);
        System.out.println(" ");
        System.out.println("Total Marks == "+sum);
        System.out.println(" ");

        double per=(sum/600.0)*100;
        System.out.println("Percentage ::"+per+"%");
        System.out.println(" ");
        if(count==0)
        {
            if(per>=90)
            {
                System.out.println("Excellent with Grade A+");
            }
            else if(per>=75 && per<90)
            {
                System.out.println("Great with Grade A");
            
            }
            else if(per>=55 && per<75)
            {
                System.out.println("Very Good with Grade B+");
            }
            else if(per>=35 && per<55)
            {
                System.out.println("Good with Grade B");
            }
            else
            {
                System.out.println("Soory You are Fail");
            }
        }
        else
        {
            System.out.println("Sorry You are Fail because you are Fail in "+count+" subject");
        }
    }
}
