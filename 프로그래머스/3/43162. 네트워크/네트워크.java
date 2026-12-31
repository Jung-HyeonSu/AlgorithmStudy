class Solution {
    public int solution(int n, int[][] computers) {
        int answer = 0;
        boolean[] visited = new boolean[n];
        
        for(int i=0; i<n; i++){
            if(!visited[i]){
                dfs(computers, visited, i);
                answer++;
            }
        }
        return answer;
    }
    
    void dfs(int[][] computer, boolean[] visited, int now){
        visited[now] = true;
        for(int i=0; i<computer.length; i++){
            if(computer[now][i] == 1 && !visited[i]){
                dfs(computer, visited, i);
            }
        }
    }
}