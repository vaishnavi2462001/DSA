package linkedlist;
class Node{
    int data;
    Node next;
    Node(int data, Node next){
        this.data=data;
        this.next=next;
    }
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

	
public class OptimalLLDeleteMiddle {
	private static Node arraytoLL(int[] a){
        Node head=new Node(a[0]);
        Node prev=head;
        for(int i=1;i<a.length;i++){
        Node temp=new Node(a[i]);
        prev.next=temp;
        prev=temp;
        temp=temp.next;
        }
        return head;
    }
    private static void printAll(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }

    private static Node deletemid(Node head) {
    	Node slow=head;
    	Node fast=head;
    	fast=fast.next.next;
    	while(fast!=null && fast.next!=null) {
    		slow=slow.next;
    		fast=fast.next.next;
    	}
    	slow.next=slow.next.next;
    	return head;
    }
	public static void main(String[] args) {
		int[] a= {1, 2, 3,11};
		Node head=arraytoLL(a);
		head=deletemid(head);
		printAll(head);

	}

}
