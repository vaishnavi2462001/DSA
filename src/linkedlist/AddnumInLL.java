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
public class AddnumInLL {
	
	private static Node arraytoLL(int[] a) {
		 Node head=new Node(a[0]);
		 Node prev=head;
		 for(int i=1;i<a.length;i++) {
			 Node temp=new Node(a[i]);
			 prev.next=temp;
			 prev=temp;
			 temp=temp.next;
		 }
		 return head;
	}
	
	private static void printAll(Node head) {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		
	}
	
	private static Node addnum(Node n1, Node n2) {
		Node result=new Node(0);
		Node temp=result;
		int carry=0;
		while(n1!=null || n2!=null || carry!=0) {
			int sum=carry;
			if(n1!=null) {
				sum=sum+n1.data;
				n1=n1.next;
			}
			if(n2!=null) {
				sum=sum+n2.data;
				n2=n2.next;
			}
			carry=sum/10;
			temp.next=new Node(sum%10);
			temp=temp.next;
		}
		return result.next;              
	}

	public static void main(String[] args) {
		int a[]= {1, 2, 3, 6};
		int b[]= {9};
		Node n1=arraytoLL(a);
		Node n2=arraytoLL(b);
		Node n3=addnum(n1, n2);
		printAll(n3);
	}

}
