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



public class LLinsertions {
	
	private static void printAll(Node head) {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
	}
	
	private static Node array2ll(int[] a) {
		Node head=new Node(a[0]);
		Node prev=head;
		for(int i=1;i<a.length;i++) {
			Node temp=new Node(a[i]);
			prev.next=temp;
			prev=temp;
		}
		return head;
	}
	
	//insert at beginning
	private static Node insertFirst(Node head, int value) {
		if(head==null) {
			Node temp=new Node(value);
			return temp;
		}
		Node temp=new Node(value);
		temp.next=head;
		return temp;
	}
	
	
	//insert at end
	private static Node insertLast(Node head, int value) {
		if(head==null) {
			Node temp=new Node(value);
			return temp;
		}
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		Node last=new Node(value);
		temp.next=last;
		
		return head;
	}
	
	
	//insert at kth position
	private static Node insertkth(Node head, int k, int value) {
		if(head==null) return head;
		if(k==1) {
			Node temp=new Node(value);
			temp.next=head;
			return temp;
		}
		int count=0;
		Node temp=head;
		while(temp!=null) {
			count++;
			if(count==(k-1)) {
				Node save=temp.next;
				Node newnode=new Node(value);
				temp.next=newnode;
				newnode.next=save;
			}
			temp=temp.next;
		}
		return head;
	}

	private static Node insertbeforeElement(Node head, int before, int value) {
		if(head==null) return head;
		if(before==1) {
			Node node =new Node(value);
			node.next=head;
			return node;
		}
		Node temp=head;
		Node prev=head;
		while(temp!=null){
		if(temp.data==before) {
			Node node=new Node(value);
			node.next=temp;
			prev.next=node;
		}
		prev=temp;
		temp=temp.next;
		}
		return head;
	}
	
	
	public static void main(String[] args) {
		int a[]= {1, 2, 3, 4, 5, 6, 7,8};
		Node head=array2ll(a);
		printAll(head);
		System.out.println();
		head=insertFirst(head,10);
		printAll(head);
		System.out.println();
		head=insertLast(head,20);
		printAll(head);
		System.out.println();
		head=insertkth(head,1,300);
		printAll(head);
		System.out.println();
		head=insertbeforeElement(head,1,500);
		printAll(head);
		System.out.println();
		
	}

}
