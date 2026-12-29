class Node{
    int k,v;
Node prev,next;

    Node(int key, int val){
        this.k = key;
        this.v = val;
        this.prev = null;
        this.next = null;
    }

}

class LRUCache {
HashMap<Integer , Node> map;
Node head, tail;
int size;

    public LRUCache(int capacity) {
this.head = null;
this.tail = null;
map = new HashMap<>();        
this.size = capacity;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        Node node = map.get(key);
        int res = node.v;

        if(node != head){
           detachNode(node);
           addToHead(node);
        }   

    return res;
    }

    public void addToHead(Node node){
        if(head == null){
            head = node;
            tail = node;
        }
        else{
            node.next = head;
            head.prev = node;
            head = node;
        }
    }
    
public void detachNode(Node node){
    if(node.prev == null && node.next == null) return;

    if(node.prev != null && node.next != null){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    else if(node.prev == null){
        Node next = node.next;
        node.next = null;
        next.prev = null;
        head = next;
    }
    else{
        Node prev = node.prev;
        node.prev = null;
        prev.next = null;
        tail = prev;
    }

        node.next = null;
        node.prev = null;
}

    public void put(int key, int value) {
        if(map.containsKey(key)){
          map.get(key).v = value;
          Node node = map.get(key);

          if(node != head){
            detachNode(node);
            addToHead(node);
          }
        }
        else{
           if(map.size() >= size){
            int k = tail.k;
            map.remove(k);

            if(head == tail){
                head = null;
                tail = null;
            }
            else{
                Node prev = tail.prev;
                tail.prev = null;
                prev.next = null;
                tail = prev;
            }
            
           }

           Node newNode = new Node(key, value);
           map.put(key , newNode);
           addToHead(newNode);
        }
    }
}
