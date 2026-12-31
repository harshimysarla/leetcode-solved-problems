class MyCircularDeque {
    int[] q;
    int capacity;
    int currsize;
    int front;
    int rear;

    public MyCircularDeque(int k) {
        q=new int[k];
        capacity=k;
        currsize=0;
        front=0;
        rear=-1;

    }

    public boolean insertFront(int value) {
        if(isFull()){
            return false;
        }
        front=(front-1+capacity)%capacity;
        q[front]=value;
        
        if(isEmpty()){
            rear=front;
        }
        currsize++;
        return true;


    }

    public boolean insertLast(int value) {
        if(isFull()){
            return false;
        }
        rear=(rear+1)%capacity;
        q[rear]=value;
        
        if(isEmpty()){
            front=rear;
        }
        currsize++;
        return true;

    }

    public boolean deleteFront() {
        if(isEmpty()){
            return false;
        }
        front=(front+1)%capacity;
        currsize--;
        return true;

    }

    public boolean deleteLast() {
        if(isEmpty()){
            return false;
        }
        rear=(rear-1+capacity)%capacity;
        currsize--;
        return true;

    }

    public int getFront() {
        if(isEmpty()){
            return -1;
        }
        return q[front];

    }

    public int getRear() {
        if(isEmpty()){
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
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */