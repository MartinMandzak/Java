/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public static int convertNumber(ListNode l){
        int num = 0;
        int tail_decimal = 0;
        while (l != null){
            num = (int) (num + l.val * Math.pow(10, tail_decimal));
            tail_decimal ++;
            l = l.next;
        }
        return num;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int total = convertNumber(l1) + convertNumber(l2);
        String totalStr = String.valueOf(total);

        ListNode dummyHead = new ListNode(0);
        ListNode tail = dummyHead;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            // Get values (use 0 if we ran out of nodes in one list)
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            int sum = val1 + val2 + carry;
            carry = sum / 10;
            int digit = sum % 10;

            tail.next = new ListNode(digit);
            tail = tail.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return dummyHead.next;
    }
    public static void main(String[] args){
        // l1 = [2,4,3]
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        // l2 = [5,6,4]
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
        System.out.println(new Solution().addTwoNumbers(l1, l2));
    }
}