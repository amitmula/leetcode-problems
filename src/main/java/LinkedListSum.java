public class LinkedListSum {

  public static void main(String args[]) {
    LinkedListSum solution = new LinkedListSum();
    /*
    //Example Input 1
    ListNode node1 = new ListNode(2);
    node1.next = new ListNode(4);
    node1.next.next = new ListNode(3);
    ListNode node2 = new ListNode(5);
    node2.next = new ListNode(6);
    node2.next.next = new ListNode(4);
    */

    /*
    //Example Input 2
    ListNode node1 = new ListNode(0);
    ListNode node2 = new ListNode(0);
    */

    /*
    //Example Input 3
    ListNode node1 = new ListNode(9);
    node1.next = new ListNode(9);
    node1.next.next = new ListNode(9);
    node1.next.next.next = new ListNode(9);
    node1.next.next.next.next = new ListNode(9);
    node1.next.next.next.next.next = new ListNode(9);
    node1.next.next.next.next.next.next = new ListNode(9);
    ListNode node2 = new ListNode(9);
    node2.next = new ListNode(9);
    node2.next.next = new ListNode(9);
    node2.next.next.next = new ListNode(9);
    */

    /*
    //Example Input 4
    ListNode node1 = new ListNode(9);
    node1.next = null;

    ListNode node2 = new ListNode(1);
    node2.next = new ListNode(9);
    node2.next.next = new ListNode(9);
    node2.next.next.next = new ListNode(9);
    node2.next.next.next.next = new ListNode(9);
    node2.next.next.next.next.next = new ListNode(9);
    node2.next.next.next.next.next.next = new ListNode(9);
    node2.next.next.next.next.next.next.next = new ListNode(9);
    node2.next.next.next.next.next.next.next.next = new ListNode(9);
    node2.next.next.next.next.next.next.next.next.next = new ListNode(9);
    */

    //Test case 5
    ListNode node1 = new ListNode(9);
    node1.next = new ListNode(9);
    node1.next.next = new ListNode(9);
    node1.next.next.next = new ListNode(9);
    node1.next.next.next.next = new ListNode(9);
    node1.next.next.next.next.next = new ListNode(9);
    node1.next.next.next.next.next.next = new ListNode(9);

    ListNode node2 = new ListNode(9);
    node2.next = new ListNode(9);
    node2.next.next = new ListNode(9);
    node2.next.next.next = new ListNode(9);

    /*ListNode node2 = new ListNode(1);
    node2.next = new ListNode(0);
    node2.next.next = new ListNode(0);
    node2.next.next.next = new ListNode(0);
    node2.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(0);
    node2.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new ListNode(1);*/


    ListNode sumNode = solution.addTwoNumbers(node1, node2);
    sumNode.printList();

    /*long num1 = 9;
    long num2 = 9999999991L;
    System.out.println(num1 + num2);*/
  }

  public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode root = null, current = new ListNode();
    int carry = 0;
    do {
      int res = l1.val + l2.val + carry;
      carry = 0;
      if(res / 10 > 0) carry = 1;
      current.val = res % 10;
      if (root == null) {
        root = current;
      }
      if(l1.next != null || l2.next != null) {
        current.next = new ListNode();
        current = current.next;
      }
      l1 = l1.next;
      l2 = l2.next;
    } while(l1 != null && l2 != null);
    while (l1 != null) {
      int res = l1.val + carry;
      carry = 0;
      if(res / 10 > 0) carry = 1;
      current.val = res % 10;
      if(l1.next != null) {
        current.next = new ListNode();
        current = current.next;
      }
      l1 = l1.next;
    }
    while (l2 != null) {
      int res = l2.val + carry;
      carry = 0;
      if(res / 10 > 0) carry = 1;
      current.val = res % 10;
      if(l2.next != null) {
        current.next = new ListNode();
        current = current.next;
      }
      l2 = l2.next;
    }
    if(carry == 1) {
      current.next = new ListNode(carry, null);
    }
    return root;
  }

  private long getNum(ListNode ln) {
    int counter = 0;
    long num = 0;
    do {
      num += ln.val * Math.pow(10, counter++);
      ln = ln.next;
    } while (ln != null);
    return num;
  }

  private ListNode getList(long num) {
    long[] numArr = getNumArr(num);
    ListNode root = null, current = new ListNode();
    for(int i=0; i<numArr.length; i++) {
      current.val = (int) numArr[i];
      if(i == 0) {
        root = current;
      }
      if(i < numArr.length - 1) {
        current.next = new ListNode();
        current = current.next;
      }
    }
    return root;
  }

  private long[] getNumArr(long num) {
    if(num == 0) {
      return new long[]{0};
    }
    long temp = num; int count = 0;
    while(temp != 0) {
      count++;
      temp /= 10;
    }
    long[] arr = new long[count];
    count = 0;
    while(num != 0) {
      arr[count++] = num % 10;
      num /= 10;
    }
    return arr;
  }
}

class ListNode {
  int val;
  ListNode next;
  ListNode() {}
  ListNode(int val) { this.val = val; }
  ListNode(int val, ListNode next) { this.val = val; this.next = next; }

  public void printList() {
    int counter = 0;
    ListNode current = this;
    while(current != null) {
      if(counter > 0) {
        System.out.print(" -> ");
      }
      System.out.print("["+current.val+"]");
      current = current.next;
      counter++;
    }
    System.out.println();
  }
}
