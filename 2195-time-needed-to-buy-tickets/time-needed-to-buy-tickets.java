class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q= new LinkedList<>();
        int time=0;
        for(int i=0;i<tickets.length;i++){
            q.offer(i);

        }
        while(!q.isEmpty()){
            int person=q.poll();
            tickets[person]--;
            time++;
            if(person==k && tickets[person]==0){
                return time;
            }
            if(tickets[person]>0){
                q.offer(person);
            }
        }
        return time;
    }
}