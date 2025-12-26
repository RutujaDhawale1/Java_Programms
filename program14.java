import java.util.*;

class Number
{
    public void Sum(int iNo)
    {
        int iSum1 = 0;
        int iSum2 = 0;
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            if((iNo % iCnt) == 0)
            {
                iSum1 = iSum1 + iCnt;      
            }
            else
            {
                iSum2 = iSum2 + iCnt;
            }
        }
        System.out.println("Summation of factors:"+iSum1);
        System.out.println("Summation of non factors:"+iSum2);
    }   
}

class program64
{
    public static void main(String A[])
    {
        int iRet = 0;
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter number:");
        int iValue = sobj.nextInt();

        Number nobj = new Number();
        
        nobj.Sum(iValue); 
    }
}