import java.util.Arrays;
public class IndexOfHL{
    public static void main(String[] args){
        int[] number1 = {48,36,10,19,12,17};
        System.out.println(indexArray(number1)); 
    }
    public static int indexArray(int[] number){
    int[] newArray = new int[number.length];
        int smallest = number[0];
        int largest = number[0];
        for (int index = 0; index < number.length; index++){
            if(largest > number.length){
                    largest = number[index];
                }
        }return largest;
    }
}
