import java.util.*;

class Number
{
    public int SumNonFactors(int iNo)
    {
        int iSum = 0;
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            if((iNo % iCnt) != 0)
            {
                iSum = iSum + iCnt;
            }
        }
        return iSum;
    }
    
}

class program63
{
    public static void main(String A[])
    {
        int iRet = 0;
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter number:");
        int iValue = sobj.nextInt();

        Number nobj = new Number();
        
        iRet = nobj.SumNonFactors(iValue);

        System.out.println("the addition of non factors is:"+iRet);
       
    }
}