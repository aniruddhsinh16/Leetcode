class Solution {
    public String destCity(List<List<String>> paths) {
        ArrayList<String> list = new ArrayList<>();

        for(int i = 0; i < paths.size(); i++){
            list.add(paths.get(i).get(0));
        }
        for(int i = 0; i<paths.size(); i++){
            String destination = paths.get(i).get(1);

            if(!list.contains(destination)){
                return destination;
            }
        }
        return "";
    }
}