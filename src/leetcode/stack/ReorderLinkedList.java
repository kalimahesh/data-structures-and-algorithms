package leetcode.stack;

import java.util.Stack;

public class ReorderLinkedList {
StringBuilder sb;


    public void reorderList(ListNode head) {

        String s = "abc";

      char[] chars =  s.toCharArray();
      for (Character c : chars){


      }
        Stack<ListNode> nodes = new Stack<>();
        while (head.next != null) {
            nodes.push(head.next);
        }



        while (head.next != null){
           ListNode currentNode = nodes.pop();
           head.next = currentNode;
        }
    }

    public static void main(String[] args) {

    }
}
