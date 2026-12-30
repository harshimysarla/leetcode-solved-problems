class MyCircularQueue {
    int[] q;
    int capacity;
    int currsize;
    int front;
    int rear;

    public MyCircularQueue(int k) {
        
        q=new int[k];
        capacity=k;
        front=0;
        rear=-1;
        currsize=0;

        
    }
    
    public boolean enQueue(int value) {
        if(currsize==capacity){
            return false;
        }
        else{
            rear=(rear+1)%capacity;
            q[rear]=value;
            currsize++;
        }
        return true;


        
    }
    
    public boolean deQueue() {
        if(currsize==0){
            return false;
        }else{
            front=(front+1)%capacity;
            currsize--;
        }
        return true;
    }
    
    public int Front() {
        if(currsize==0){
            return -1;
        }
        return q[front];
        
    }
    
    public int Rear() {
        if(currsize==0){
            return -1;
        }
        return q[rear];
        
    }
    
    public boolean isEmpty() {
        return currsize==0;
    }
    
    public boolean isFull() {
        return currsize==capacity;
        
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */