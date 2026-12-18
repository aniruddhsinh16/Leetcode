class Solution {
    public int mostWordsFound(String[] sentences) {
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int i = 0;i <sentences.length; i++){
            String[] words = sentences[i].split(" ");
            list.add(words.length);
        }
        int max = 0;

        for(int i=0;i<list.size();i++){
            if(list.get(i) > max){
                max = list.get(i);
            }
        }
        return max;
    }

}