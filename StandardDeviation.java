public class StandardDeviation{
    public static void main(String[] args){
        int[] number1 = {1,2,3,4,5};
      
    System.out.println(sumOfNumbers(number1));
    System.out.println(lengthOfArray(number1));
    System.out.println(meanOfNumbers(number1));
     System.out.println(deviation(number1));
    }

    public static int sumOfNumbers(int[] numbers){
        int sum = 0;
        for(int count = 0; count < numbers.length; count++){
            sum += numbers[count];
        }
        return sum;
    }
    public static int lengthOfArray(int[] nums){
            int length = 0;
        for(int count = nums.length; count <= nums.length; count++){
           length += nums.length;
        }
        return length;
    }
    public static int meanOfNumbers(int[] numb){
        int mean1 = sumOfNumbers(numb);
        int mean2 = lengthOfArray(numb);
        int sum = mean1 / mean2;
        return sum;
   }
    public static int deviation(int[] dev){
        int viation = number1 - meanOfNumbers(dev);
            return viation;

    }
  
}
