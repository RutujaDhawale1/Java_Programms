import java.util.*;

class Digits
{
    public int CountDigits(int iNo)
    {
        //int iDigit=0;

        int iCnt = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        while(iNo > 0)
        {
           // iDigit=iNo%10;
            iCnt++;
            iNo = iNo / 10;
        }
        return iCnt;
    }
}

class program67
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Number:");
        int iValue = sobj.nextInt();

        Digits dobj = new Digits();

        int iRet = dobj.CountDigits(iValue);

        System.out.println("Number of digits are:"+iRet);
    }
}