package RemoveAdjecentElement;

public class removeSameElement {
    int arr[]={1,1,3,3,5,5,6,6,6,7,7,7};
    void removeRepetedElement(){
        int n=arr.length;
        int j=0;
        for(int i=0;i<n-1;i++){
            if(arr[i]!=arr[i+1]){
                arr[j++]=arr[i];
            }
        }
        arr[j++]=arr[n-1];
        for(int i=0;i<j;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
