package linkedlist;

class Node{
	int data;
	Node next;
	Node back;
	
	Node(int data, Node next, Node back){
	this.data=data;
	this.next=next;
	this.back=back;
	}
	
	Node(int data){
		this.data=data;
		this.next=null;
		this.back=null;
	}
}


public class DLLDeletions {
	
	private static Node arraytodouble(int[] a) {
		Node head=new Node(a[0]);
		Node prev=head;
		for(int i=1;i<a.length;i++) {
			Node temp=new Node(a[i],null,prev);
			prev.next=temp;
			prev=temp;
		}
		return head;
		
	}
	
	private static Node printAll(Node head) {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		return head;
	}
	
	private static Node deletefirst(Node head) {
		if(head==null) {
			return null;
		}
		if(head.next==null) {
			return null;
		}
		Node temp=head;
		head=head.next;
		head.back=null;
		temp.next=null;
		return head;
	}
	
	private static Node deletelast(Node head) {
		if(head==null) {      //no node
			return null;
		}
		else if(head.next==null && head.back==null) {      //single node
			return null;
		}
		
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		Node left=temp.back;
		left.next=null;
		temp.back=null;
		return head;
		
	}
	
	private static Node deleteKth(Node head, int k) {
		if(head==null) {
			return null;
		}
		if(k==1) {
			Node temp=head;
			head=head.next;
			head.back=null;
			temp.next=null;
			return head;
		}
		int count=0;
		Node temp=head;
		while(temp!=null) {
			count++;
			if(count==k) {
				Node prev=temp.back;
				Node front=temp.next;
				if(front==null) {
					prev.next=null;
					temp.back=null;
					return head;
				}
				prev.next=front;
				front.back=prev;
				temp.next=null;
				temp.back=null;
				
			}
			temp=temp.next;
		}
		return head;
		
		
	}
	
	
	//delete by element
	private static Node deleteElement(Node head, int ele) {
		if(head==null) {
			return null;
		}
		if(head.data==ele) {
			head=head.next;
			head.back=null;
			return head;
		}
		Node temp=head;
		while(temp!=null) {
			if(temp.data==ele) {
				Node left=temp.back;
				Node right=temp.next;
				if(right==null) {
					left.next=null;
					temp.back=null;
					return head;
				}
				left.next=right;
				right.back=left;
				temp.next=null;
				temp.back=null;
				
			}
			temp=temp.next;
		}
		return head;
	}

	public static void main(String[] args) {
		int[] a= {1, 2, 3, 4, 5};
		Node head=arraytodouble(a);
		printAll(head);
		System.out.println();
		head=deletefirst(head);
		printAll(head);
		System.out.println();

	}

}
