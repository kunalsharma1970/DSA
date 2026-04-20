class Node{
  int data;
  Node left,right;

  Node(int data){
    this.data=data;
    left=right=null;
  }
}

public class Code{
  int index=-1;
  Node createNode(int[]arr){
    index++;
    if(arr[index]==-1) return null;
    Node temp=new Node(arr[index]);
    temp.left=createNode(arr);
    temp.right=createNode(arr);
    return temp;
  }
  int countNode(Node root){
    if(root==null) return 0;
    return countNode(root.left)+countNode(root.right)+1;
  }
  int sumNode(Node root){
    if(root==null)return 0;
    return sumNode(root.left)+sumNode(root.right)+root.data;
  }
  int siblingNode(Node root){
    int count=0;
    if(root==null) return 0;
    if(root.left!=null && root.right!=null) count=1;
    return siblingNode(root.left)+siblingNode(root.right)+count;
  }
  int parent(Node root){
    int count=0;
    if(root==null) return 0;
    if(root.left!=null || root.right!=null) count=1;
    return parent(root.left)+parent(root.right)+count;
  }
  int child(Node root){
    int count=0;
    if(root==null) return 0;
    if(root.left!=null || root.right!=null) count=1;
    return child(root.left)+child(root.right);
  }
  public static void main(String[] args) {
    Code c1=new Code();
    int[]arr={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
    Node root=c1.createNode(arr);
    System.out.println(root.data+" ");
    System.out.println(c1.countNode(root));
    System.out.println(c1.sumNode(root));
    System.out.println(c1.siblingNode(root));
    System.out.println(c1.parent(root));
    System.out.println(c1.child(root));
  }

}