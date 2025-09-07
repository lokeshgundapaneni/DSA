class pattern8
{
    public static void main(String args[])
    {
        int n=5;
        for(int i=1;i<=2*n-1;i++)
        {
            int star=i;
            if(i>n)
            {
                star=2*n-i; 
            }
            for(int k=1;k<=star;k++)
            {
                System.out.print("*");
            }  
            System.out.println();
        }
    }
}