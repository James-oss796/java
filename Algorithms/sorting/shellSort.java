package Java.Algorithms.sorting;
//insertion sort + gaps
class Shell{
    int arr[] ={3,1,4,6,0,2};

    Shell(){}

    void sort(){
        int n=arr.length;

        for(int gap=n/2; gap>0; gap/=2){
            for(int i = gap; i<n; i++){
                int temp = arr[i];
                int j = i;

                while(j>=gap && arr[j-gap]>temp){
                    arr[j]=arr[j-gap];
                    j-=gap;
                }
                arr[j]=temp;
            }
        }
    }

    void display(){
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
public class shellSort {
    public static void main( String[] args){
        Shell shell=new Shell();

        System.out.print("\nBefore sort: ");
        shell.display();
        System.out.print("\nAfter sort: ");
        shell.sort();
        shell.display();
    }
    
}
