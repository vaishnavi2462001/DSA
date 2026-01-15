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


public class OptimalLengthOfLoopInLL {
	
	private static Node arraytoLL(int[] a) {
		Node head = new Node(a[0]);
		Node prev = head;
		for (int i = 1; i < a.length; i++) {
			Node temp = new Node(a[i]);
			prev.next = temp;
			prev = temp;
			temp = temp.next;
		}
		return head;
	}
	
	private static int checkloop(Node head) {
		Node slow=head;
		Node fast=head;
		while(fast!=null && fast.next!=null) {
			slow=slow.next;
			fast=fast.next.next;
		if(fast==slow) {
			return len(slow,fast);
		}
		}
		return 0;
	}
	
	private static int len(Node slow,Node fast) {
		int count=1;
		fast=fast.next;
		while(slow!=fast) {
			count++;
			fast=fast.next;
		}
		return count;
	}

	public static void main(String[] args) {
		int[] a= {1, 2, 3, 4};

	}

}
