class node {
    int value ;
    node left ;
    node right ;
    node(int value){
        this.value = value ;
    }
} 
public class basic{

    public static int product(node root){
       if(root == null )return 1 ;
       return root.value * product(root.left) *  product(root.right);
    }

    public static int min(node root ){
      if(root == null )return Integer.MAX_VALUE;
       return Math.min(root.value , Math.min(min(root.left),min(root.right)));
 }

    public static int height(node root){
        if(root == null ) return 0 ;
         if(root.left == null && root.right == null) return 0 ;
         int h1 = 1 + height(root.right) ;
         int h2 = 1 + height(root.left) ;
         return Math.max(h1,h2);
    }

    public static int max(node root){
     if(root == null)return Integer.MIN_VALUE;
      int l = max(root.left);
      int r = max(root.right);
      int m = Integer.MIN_VALUE ;
      if(l>=r)m = l ;
      if(l<r)m = r ;
      if(root.value>m)return root.value ;
      else return m ;
 }
    
    public static int sum(node root ){
       if(root==null) return 0 ;
       return root.value + sum(root.left)+sum(root.right);
    } 

     public static int size(node root){
       if(root == null)return 0 ;
       return size(root.left) +size(root.right) + 1 ;
        }
     static void display(node root){
    if(root==null)return ;
       System.out.print(root.value+" -> ");
       if(root.left != null)System.out.print(root.left.value+" , ");
       else  System.out.print("Null , "); 
        if(root.right != null)System.out.println(root.right.value+" , ");
       else  System.out.println("Null"); 
       display(root.left) ;
       display(root.right) ;
    }
public static void main(String[] args) {
     node root = new node(3);
     node a = new node(-3);
     node b = new node(-10);
     root.left = a;
     root.right = b;
      node c = new node(-2);
     node d = new node(4);
     a.left = c;
     a.right = d;
     node e = new node(2);
     b.right = e ;
      node f = new node(5);
     b.left = f ;
      node g = new node(6);
     e.left = g ;
     display(root);
     System.out.println("SIZE : "+ size(root));
     System.out.println("Sum : "+ sum(root));
     System.out.println("Max : "+ max(root));
     System.out.println("Height : "+ height(root));
      System.out.println("Min : "+ min(root));
      System.out.println("Product : "+ product(root));
} 

}