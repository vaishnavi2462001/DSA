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
public class YLLIntersection {
	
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
	
	private static Node yintersect(Node head1, Node head2) {
		Node temp1=head1;
		Node temp2=head2;
		while(temp1!=temp2) {
			temp1=(temp1!=null)?temp1.next:head2;
			temp2=(temp2!=null)?temp2.next:head1;
		}
		return temp1;
	}

	public static void main(String[] args) {
		 int[] a= {10, 15, 30};
		 int[] b= {3, 6, 9, 15, 30};
		 Node head1=arraytoLL(a);
		 Node head2=arraytoLL(b);
		 Node temp=yintersect(head1, head2);
		 printAll(temp);

	}

}
