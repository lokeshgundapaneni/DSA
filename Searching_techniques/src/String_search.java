class String_search {
    public static void main(String args[])
    {
        String name ="lokesh";
        int result=StringSearch(name,'s');
        System.out.println(result);

    }
    static int StringSearch(String str,char target)
    {
        int n=str.length();
        if(n==0)
        {
            return -1;
        }
        for(int i=0;i<n;i++)
        {
            if(str.charAt(i)==target)
            {
                return i;
            }
        }
        return -1;
    }
}
