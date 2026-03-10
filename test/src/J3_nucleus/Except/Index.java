package J3_nucleus.Except;

public class Index {


    public static void main(String[] args) {
        int arr1[]=new int[]{1,2,3,4,5,6};
        int i=0;
        try{
            while(true){
                System.out.println(arr1[i]);
                i++;
            }
        }catch(IndexOutOfBoundsException e){
            System.out.println("数组超了");
        }
    }
}
