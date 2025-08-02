public class printPath {
    public static void print(int sr,int sc,int er,int ec,String s){
        if(sr > er || sc > ec) return;
        if(sr == er && sc == ec) {
            System.out.println(s);
            return;
        }
        // Rightway
        print(sr,sc+1,er,ec,s+"R");
        // downway
        print(sr+1,sc,er,ec,s+"D");


    }
    public static void main(String[] args) {
        int rows = 3,col = 3;
        print(1,1,rows,col,"");
    }
}
