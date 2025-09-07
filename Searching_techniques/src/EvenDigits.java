public class EvenDigits {
    public static void main(String[] args) {
        int arr[] = {10, 20, 546, 21, 12345, 654, 98, 753, 452198763};
        int NoOfEvenDigits=findNumber(arr);
        System.out.println(NoOfEvenDigits);
    }
    static int findNumber(int[] arr)
    {
        int counter = 0;
        for (int j : arr) {
            if (evens(j)) {
                counter++;
            }
        }
        return counter;
    }
    static boolean evens(int num) {
        int NoOfDigits = Digits(num);
        if (NoOfDigits % 2 == 0) {
            return true;
        }
        return false;
    }
    static int Digits(int num)
    {
        int count=0;
        while(num>0)
        {
            count++;
            num/=10;
        }
        return count;
    }
}
