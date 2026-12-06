class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> l1 = new ArrayList<>(); // time com-O(n)
        int stream=1;
        int i=0;
        while(i<target.length&&stream<=n){
         if(stream==target[i]){
            l1.add("Push");
            stream++;
            i++;
         }
         else{
            l1.add("Push");
            l1.add("Pop");
            stream++;
         }
        }
        return l1;
    }
}