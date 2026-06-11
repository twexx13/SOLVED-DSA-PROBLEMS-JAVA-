/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
      int n= nums.length;
      if(n==0){
        return null;
      }  
      return helpfunction(nums, 0,n-1 );
    }
    private TreeNode helpfunction(int [] nums,int i, int j){
        int mid=(i+j)/2 ;
        if(i > j){
            return null;
        }
        TreeNode root =  new TreeNode(nums[mid]);
        root.left = helpfunction(nums,i,mid-1);
        root.right =helpfunction(nums,mid+1,j);
        return root;
    }
}