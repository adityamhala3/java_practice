class Solution {
    public int[] sortArray(int[] arr) {
                 

        merge(arr,0,arr.length-1);
       return arr;





    }
        static void merge(int[] arr,int l,int r){
            if(l<r){
                int mid=l+(r-l)/2;
                merge(arr,l,mid);
                merge(arr,mid+1,r);
                mergeS(arr,l,r,mid);
            }
    }
    static void mergeS(int[] arr, int l,int r,int mid){
        //2 temp arr

        //size of the first arr

        int n1=mid-l+1;
        int n2=r-mid ;

        int[] L=new int[n1];
        int[] R=new int[n2];

        for(int i=0;i<n1;i++){
            L[i]=arr[l+i];

        }
        for(int j=0;j<n2;j++){
            R[j]=arr[mid+1+j];
        }

        //3 indices Or pointer
        int i=0;int j=0;int k=l;

            while(i<n1 && j<n2){
        if (L[i]<=R[j]){
            arr[k]=L[i];
            i++;
        }else{
            arr[k]=R[j];
            j++;
        }k++;
    }
    while(i<n1){
        arr[k]=L[i];
        i++;k++;
    }


        while(j<n2){
            arr[k]=R[j];
            j++;k++;
        }

    }
    
}