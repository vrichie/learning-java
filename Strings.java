public class Strings {
    public static void main(String[] args){
        // by default strings are immutable, how to make them mutable
        StringBuffer s=new StringBuffer("Rich");
        String s1="John";
        s.append("ard");
        s1="jake";
        System.out.println(s1);
        System.out.println(s);

//        arrays
        int[] nums={6,8,3,2};
        for(int n :nums){
            System.out.println(n);
        }
    }
}
