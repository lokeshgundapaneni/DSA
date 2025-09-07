public class Main {
    public static void main(String[] args) {
        int arr[]={10,10,10,50,50,60,54,28,84};
        int ArrayWithoutDuplicates=RemoveDuplicates(arr);
        System.out.println(ArrayWithoutDuplicates);
    }
    static int  RemoveDuplicates(int[] arr)
    {
      int i=0;
      for(int j=1;j<arr.length;j++)
      {
          if(arr[j]!=arr[i])
          {
              arr[i+1]=arr[j];
              i++;
          }
      }
      return i+1;
    }
}