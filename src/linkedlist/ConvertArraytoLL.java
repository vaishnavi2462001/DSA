package linkedlist;

class Node {                   // creating a node
	int data;
	Node next;

	Node(int data, Node next) {
		this.data = data;
		this.next = next;
	}

	Node(int data) {
		this.data = data;
		this.next = null;
	}
}

public class ConvertArraytoLL {

	// convert array to linkedlist
	
	public static Node array2linkedlist(int[] a) {
		Node head=new Node(a[0]);
		Node node=head;
		for(int i=0;i<a.length;i++) {
			Node temp=new Node(a[i]);
			node.next=temp;
			node=temp;
		}
		return head;
	}
	
	
	public static void main(String[] args) {
		int a[] = { 100, 11, 2, 22, 0 };
		System.out.print(array2linkedlist(a).data);
		
		
		

	}

}
