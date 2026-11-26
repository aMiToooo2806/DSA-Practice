//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
           int[]nums = {12,35,1,10,34,1};
           int secondLargestNumber = secondLargest(nums);
           System.out.println(secondLargestNumber);
        }

    public static int secondLargest(int[] nums) {
          int largest = Integer.MIN_VALUE;
          int sec_largest = Integer.MIN_VALUE;

          for(int i = 0; i<nums.length; i++)
          {
              if(nums[i] > largest) {
                  sec_largest = largest;
                  largest = nums[i];
              }
              if(largest > nums[i] && sec_largest < nums[i]) sec_largest = nums[i];
          }
        return sec_largest == Integer.MIN_VALUE ? -1 : sec_largest;
    }
}
