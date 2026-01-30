package src;
public class MyListHarsh {
    int capicity=8;
    int arr[]=new int[capicity];

    void resize(){
        capicity=capicity*2;
        int newarr[]=new int[capicity];
        for(int i=0;i<arr.length;i++){
            newarr[i]=arr[i];
        }
        arr=newarr;
    }

    void addlistelement(int elements){
        for(int i=0;i<capicity;i++){
            if(arr[i]==0){
                arr[i]=elements;
                if(arr.length==capicity){
                    resize();
                }
            }
        }
    }
}
