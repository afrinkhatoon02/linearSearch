public class linearSearch {
    public static void main(String[] args) {
        int numbers[]={2,9,8,5,3,6,1,7};
        int key=6;
        int result=linearSearch(numbers,key);
        if(result == -1){
            System.out.println("Element no present in Array");
        }
        else{
            System.out.println("Element found at index : "+ result);
        }
    }
    public static int linearSearch(int numbers[],int key){
        for(int i=0; i<numbers.length; i++){
            if(numbers[i]==key){
                return i;
            }
        }
        return -1;
    }

}
