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
public class Add1toLLNumber {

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
    private static Node rev(Node head){
    	Node prev=null;
    	Node curr=head;
    	while(curr!=null) {
    		Node next=curr.next;
    		curr.next=prev;
    		prev=curr;
    		curr=next;
    	}
    	return prev;
    }
    
    private static Node add1(Node head) {
    	if(head==null) return null;
    	head=rev(head);
    	int carry=1;
    	Node temp=head;
    	while(temp!=null) {
    		temp.data=temp.data+carry;
    		if(temp.data>9) {
    			carry=1;
    			temp.data=0;
    		}
    		else {
    			carry=0;
    		}
    		temp=temp.next;
    }
    	if(carry==1) {
    		Node newnode=new Node(1);
    		head=rev(head);
    		newnode.next=head;
    		return newnode;
    }
    	head=rev(head);
        return head;
    }
    
	public static void main(String[] args) {
		int[] a= {1, 9, 9,9};
		Node head=arraytoLL(a);
		head=add1(head);
		printAll(head);

	}

}


	
   


