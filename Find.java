public class Find{
    public static void main(String[] args){
    int[] numbers = {10, 20, 30, 40};

        System.out.println(getNumber(numbers, 10));
    }

public static int getNumber(int[] num, int nums){
    for(int count = 0;count < num.length; count++){
        if(num[count] == nums){
            return count;
        }
        }
        return -1;
        
    }
}


