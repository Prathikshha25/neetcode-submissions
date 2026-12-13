class Solution {
    public boolean isAnagram(String s,String t){
            int m=s.length();
            int n=t.length();
            if(m!=n)return false;
            int[] frq=new int[26];
            for(int i=0;i<m;i++){
                frq[s.charAt(i)-'a']++;
                frq[t.charAt(i)-'a']--;
            }
            for(int i=0;i<26;i++){
                if(frq[i]!=0)return false;
            }return true;
        }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res=new ArrayList<>();
        boolean[] vis=new boolean[strs.length];
        for(int i=0;i<strs.length;i++){
            if(vis[i])continue;
            List<String> group=new ArrayList<>();
            group.add(strs[i]);
            vis[i]=true;
            for(int j=i+1;j<strs.length;j++){
                if(!vis[j]&&isAnagram(strs[i],strs[j])){
                    group.add(strs[j]);
                    vis[j]=true;
                }
            }res.add(group);
        }return res;
    }
}
