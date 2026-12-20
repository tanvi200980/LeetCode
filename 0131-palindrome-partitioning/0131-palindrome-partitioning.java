class Solution {
    List<List<String>> ans=new ArrayList<>();

    public List<List<String>> partition(String s) {
        solve(0,s,new ArrayList<>());
        return ans;
    }

    public void solve(int index,String s,List<String> temp){

        if(index==s.length()){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int i=index;i<s.length();i++){
            String str=s.substring(index,i+1);

            if(isPalindrome(str)){
                temp.add(str);

                solve(i+1,s,temp);
                temp.remove(temp.size()-1);
            }
        }
    }
    public boolean isPalindrome(String str){
        int left=0;
        int right=str.length()-1;

        while(left<right){
            if(str.charAt(left)!=str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}