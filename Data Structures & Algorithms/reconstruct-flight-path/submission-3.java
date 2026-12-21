class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, List<String>> adj  = new HashMap<>();

        for(List<String> ticket : tickets){
            adj.put(ticket.get(0), new ArrayList<>());
        }
        tickets.sort((a,b) -> a.get(1).compareTo(b.get(1)));

        for(List<String> ticket : tickets){
            adj.get(ticket.get(0)).add(ticket.get(1));
        }

        List<String> result = new ArrayList<>();
        result.add("JFK");

        if(dfs("JFK", result, adj, tickets.size() + 1)){
            return result;
        }
        return new ArrayList<>();
    }

    public boolean dfs(String source, List<String> result, Map<String, List<String>> adj, int target){
        if(result.size() == target){
            return true;
        }
        if(!adj.containsKey(source)){
            return false;
        }

        List<String> destinations = new ArrayList<>(adj.get(source));
        for (int i = 0; i < destinations.size(); i++) {
            String dest = destinations.get(i);
            adj.get(source).remove(i);
            result.add(dest);
            if (dfs(dest, result, adj, target)){
                return true;
            }
            adj.get(source).add(i, dest);
            result.remove(result.size() - 1);
        }
        return false;
    }
}
