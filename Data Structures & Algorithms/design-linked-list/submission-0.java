class MyLinkedList {
    private ListNode1 head;
    private ListNode1 tail;
    private int currentLength;

    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.currentLength = 0;
    }

    public int get(int index) {
        if (index >= currentLength || index < 0) {
            return -1;
        }


        int i = 0;
        ListNode1 searchNode = head;
        while (i < index) {
            searchNode = searchNode.next;
            i++;
        }

        return searchNode.val;
    }

    public void addAtHead(int val) {
        ListNode1 newNode = new ListNode1(val);
        if (currentLength == 0) {
            head = newNode;
            tail = head;
        } else {
            newNode.next = head;
            head = newNode;
        }
        currentLength++;

    }

    public void addAtTail(int val) {
        if (currentLength == 0) {
            addAtHead(val);
            return;
        } else {
            tail.next = new ListNode1(val);
            tail = tail.next;
        }
        currentLength++;
    }

    public void addAtIndex(int index, int val) {
        if (!(index > currentLength || index < 0)) {
            int i = 0;
            ListNode1 tempHead = head;
            if (index == 0) {
                addAtHead(val);
                return;
            }
            if (index == currentLength) {
                addAtTail(val);
                return;
            }

            while (i < index - 1) {
                tempHead = tempHead.next;
                i++;
            }
            ListNode1 continuation = tempHead.next;
            ListNode1 newVal = new ListNode1(val);
            newVal.next = continuation;
            tempHead.next = newVal;
            currentLength++;


        }


    }

    private void removeHead() {
        head = head.next;
        currentLength--;
    }

    private void removeTail() {

        if (currentLength == 1) {
            tail = null;
            head = null;
            currentLength--;
            return;
        }

        int i = 1;
        ListNode1 tempHead = head;
        while (i <= currentLength) {
            if (i == currentLength - 1) {
                tail = tempHead;
            }
            tempHead = tempHead.next;
            i++;
        }
        tail.next = null;
        currentLength--;
    }

    public void deleteAtIndex(int index) {


        if (!(index >= currentLength || index < 0)) {

            if (index == 0) {
                //remove head
                removeHead();
                if (currentLength == 0) {
                    tail = null;
                }

                return;
            }

            if (index == currentLength - 1) {
                //remove tail
                removeTail();
                return;
            }
            int i = 0;

            ListNode1 tempHead = head;
            ListNode1 before_remove_node = null;
            ListNode1 after_remove_node = null;

            while (i <= index) {

                if (i == index - 1) {
                    //capture the elements before the index to be  deleted
                    before_remove_node = tempHead;
                }

                if (i == index) {
                    //capture the elements after the index to be deleted
                    after_remove_node = tempHead.next;
                    before_remove_node.next = after_remove_node;
                }
                tempHead = tempHead.next;
                i++;
            }
            currentLength--;
        }
    }
}

class ListNode1 {
    int val;
    ListNode1 next;

    ListNode1() {
    }

    ListNode1(int val) {
        this.val = val;
    }

    ListNode1(int val, ListNode1 next) {
        this.val = val;
        this.next = next;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */