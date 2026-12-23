class Solution {
    public void merge(int arr[], int l, int mid, int r){
        ArrayList<Integer> temp= new ArrayList<> ();
        int i=l;
        int j=mid+1;
        while(i<=mid && j<=r){
            if(arr[i]<=arr[j]){
                temp.add(arr[i]);
                i++;
            }else{
                temp.add(arr[j]);
                j++;
            }
        }
        while(i<=mid){
            temp.add(arr[i]);
            i++;
        }
        while(j<=r){
            temp.add(arr[j]);
            j++;
        }
        for(int idx=0;idx<temp.size();idx++){
            arr[idx+l]=temp.get(idx);
        }
    }
    public void mergeSort(int arr[], int l, int r) {
        if(l<r){
        int mid=(l+r)/2;
        mergeSort(arr,l,mid);
        mergeSort(arr,mid+1,r);
        merge(arr,l,mid,r);
        }
    }
}
