import java.util.Arrays;
class ReverseArrayInPlace{
    static void reverseArray(long[] array){
        if(array == null){
            throw new IllegalArgumentException("Array cant be empty.");
        }
        int left = 0;
        int right = array.length - 1;
        while(left < right){
            long temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args){
        long[] array = null;
        reverseArray(array);
        System.out.println(Arrays.toString(array));
    }
}