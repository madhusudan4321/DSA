class Solution {
    public String kthDistinct(String[] arr, int k) {
        for(int i=0;i<arr.length;i++){
            boolean duplicate = false;
            for(int j=0;j<arr.length;j++){
                if(arr[i].equals(arr[j]) && i!=j){
                    duplicate = true;
                    break;
                }
            }
            if(duplicate==false){
                k--;
            }
            if(duplicate==false && k<=0){
                return arr[i];
            }
        }
        return "";
    }
}