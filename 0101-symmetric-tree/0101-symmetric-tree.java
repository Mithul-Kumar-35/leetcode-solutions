class Solution {
    public boolean checkisSymmetric(TreeNode root1 , TreeNode root2){

        if(root1 == null || root2 == null){
            return root1 == root2;
        }

        if(root1.val == root2.val){

            boolean ans1 = checkisSymmetric(root1.left , root2.right);
            boolean ans2 = checkisSymmetric(root1.right , root2.left);
            return ans1 && ans2;

        }else{
            return false;
        }
    }


    public boolean isSymmetric(TreeNode root) {
        
        if(root == null){
            return true;
        }

        return checkisSymmetric(root.right , root.left);
    }
}