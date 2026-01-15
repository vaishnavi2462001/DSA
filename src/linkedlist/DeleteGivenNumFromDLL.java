package linkedlist;

class Node {
	int data;
	Node next;
	Node back;

	Node(int data, Node next, Node prev) {
		this.data = data;
		this.next = next;
		this.back=back;
		
	}

	Node(int data) {
		this.data = data;
		this.next = null;
		this.back= null;
	}
}



public class DeleteGivenNumFromDLL {
	
	private static Node array2DLL(int[] a) {
		Node head = new Node(a[0]);
		Node prev = head;
		for (int i = 1; i < a.length; i++) {
			Node temp = new Node(a[i]);
			prev.next = temp;
			temp.back=prev;
			prev = temp;
		}
		return head;
	}

	private static void printAll(Node head) {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
	}
	
	private static Node deleteEle(Node head, int key) {
		Node temp=head;
		if(head==null || head.data==key && head.next==null) return null;
		while(temp!=null) {
			if(temp.data==key) {
				if(temp==head) {
					head=head.next;
				}
				Node nextnode=temp.next;
				Node prevnode=temp.back;
				if(nextnode != null) {
					nextnode.back=prevnode;
				}
				if(prevnode!=null) {
					prevnode.next=nextnode;
				}
				temp=temp.next;
			}
			else {
				temp=temp.next;
			}
		}
		return head;
		
	}

	public static void main(String[] args) {
		int[] a= {1, 2, 3, 1, 22};
		Node head=array2DLL(a);
		printAll(head);
		
	}

}
