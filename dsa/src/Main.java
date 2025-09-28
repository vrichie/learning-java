import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        String[] colors=new String[5];
//        colors[0]="red";
//        colors[1]="red";
//        colors[2]="green";
//        System.out.println(Arrays.toString(colors));
//        for(String c:colors){
//            System.out.println(c);
//        }
//        int[] numbers={1,4,6,3,6,3,5};
//
//        for(int i=0;i<numbers.length;i++){
//            System.out.println(numbers[i]);
//        }
//        Arrays.stream(colors).forEach(System.out::println);

//        2D arrays
//        char[][] board = new char[3][3];
//        for(int i=0;i<3;i++){
//            for(int j=0;j<3;j++){
//                board[i][j]='-';
//            }
//        }
//        board[0][0]='0';
//        board[1][0]='0';
//        board[2][0]='0';
//        char[][] boardTwo=new char[][]{
//                new char[] {'0','_','_'},
//                new char[] {'0','_','_'},
//                new char[] {'0','_','_'},
//        };
//
//        System.out.println(Arrays.deepToString(board));
//        System.out.println(Arrays.deepToString(boardTwo));

//        lists
        List<String> colorsUnmodifiable = List.of("blue", "green");
        List<String> colors = new ArrayList<>();
        colors.add("blue");
        colors.add("red");
        colors.add("yellow");
        System.out.println(colors);
        System.out.println(colors.size());
        System.out.println(colors.contains("yellow"));
        System.out.println(colors.contains("pink"));
        for (String c : colors) {
            System.out.println(c);
        }
        colors.forEach(System.out::println);
    }
}