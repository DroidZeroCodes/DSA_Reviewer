import java.util.ArrayList;

public class LinkedList {

    private ListNode head;
    private ListNode tail;

    public LinkedList() {}

    public int get(int index) {
        //Go through each node, while recording the index.
        //Increase the index if the target index is not reached and there's still a next node.
        //Also change the current node to the next node for the same condition.
        //Index starts at 0 which is the head.
        //Return -1 if out of bounds.

        ListNode curr = this.head;
        int i = 0;

        while(curr != null){
            if (i == index) {
                return curr.getValue();
            }

            i++;
            curr = curr.getNext();
        }

        return -1;
    }

    public void insertHead(int val) {
        //Create a new list node with the new value, while it's next node is the previous head;
        //If the tail does not exist (from new linked list),
        //set it to the newhead which is also the only node (thus it's both the head and tail);

        ListNode newHead = new ListNode(val, this.head);
        this.head = newHead;

        if (this.head.getNext() == null){
            this.tail = this.head;
        }
    }

    public void insertTail(int val) {
        //Create a new list node with the new value, there should be no next value.
        //If there is a an existing tail, set it's next value to the new tail;
        //Then replace the old tail with the new tail.
        //But, if there is no head which means it's also new, then set the head to the new tail;

        ListNode newTail = new ListNode(val);

        if(this.tail != null) {
            this.tail.setNext(newTail);
        }

        this.tail = newTail;

        if(this.head == null) {
            this.head = this.tail;
        }
    }

    public boolean remove(int index) {
        //First check if the index is 0, which is the head;
        //If it's the head simply change the head of the linked list to the next node
        //If not, go through each node recording the index for each iteration
        //and stop when the recorded index is no longer less than target index (stop at the node before the target node)
        //Replace the next node of the current node to the next node of the target node
        //Return true when a replacement occured.

        if (this.head != null){

            if (index == 0) {
                if (this.head == this.tail) {
                    this.tail = null;
                }

                this.head = this.head.getNext();
                return true;
            }

            ListNode curr = this.head;
            int i = 0;

            while(i < index && curr != null){
                i++;
                curr = curr.getNext();
            }

            if (curr != null && curr.getNext() != null){
                ListNode targetNode = curr.getNext();

                if (targetNode == this.tail) {
                    this.tail = curr;
                }

                curr.setNext(targetNode.getNext());
                return true;
            }
        }

        return false;
    }

    public ListNode getHead() {
        return head;
    }

    public ListNode getTail() {
        return tail;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList<>();
        ListNode curr = this.head;
        while (curr != null) {
            res.add(curr.getValue());
            curr = curr.getNext();
        }
        return res;
    }
}



