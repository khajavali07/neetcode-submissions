class Solution {
    private record state(int[] arr,int val){}
    private static final int[][] directions = {{0,-1},{-1,0},{0,1},{1,0}};
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int time = 0;
        int fresh = 0;
        Queue<state> rotten = new ArrayDeque<>();
        for(int r=0;r<rows;r++){
            for(int c=0;c<cols;c++){
                if(grid[r][c] == 2){
                    rotten.offer(new state(new int[]{r,c},time));
                }
                else if(grid[r][c] == 1){
                    fresh++;
                }
            }
        }
        while(!rotten.isEmpty()){
            state curr = rotten.poll();
            for(int[] dir:directions){
                int cr = curr.arr()[0] + dir[0];
                int cc = curr.arr()[1] + dir[1];
                int t =  curr.val();
                time = Math.max(time,t);
                if(((cc>=0 && cc<cols )&&(cr>=0 && cr<rows)) && (grid[cr][cc] == 1)){
                    rotten.offer(new state(new int[]{cr,cc},t+1));
                    grid[cr][cc] = 2;
                    fresh--;
                }
            }
        }
        return fresh==0?time:-1;
    }
}