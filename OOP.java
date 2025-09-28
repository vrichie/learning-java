
class Keyboard{
//    creating a constant
    final String type="normal";
    private int keys;
    private String color;
    static String brand="apple";

//    setter
    public void setKeys(int keys){
        keys=this.keys;
    }
    public void setColor(String color){
        color=this.color;
    }
//    getters

    public int getKeys() {
        return keys;
    }

    public String getColor() {
        return color;
    }

    public Keyboard(int keys, String color){
        this.keys=keys;
        this.color=color;

    }
    public void pressed(){
        System.out.println("Key pressed"+color);
    }
    public  void reset(){
        System.out.println("Keyboard reset");
    }
//    method overloading
    public void  reset(int keys){
        keys=this.keys;
        System.out.println("Keyboard reset to "+keys);
    }
}
//inheritance
class AdvKeyboard extends Keyboard{
    public AdvKeyboard(int keys, String color) {
        super(keys, color);
    }

    public void hitNum(){
        System.out.println("sent number");
    }
//    method overriding
    public void reset(){
        System.out.println("Advanced keyboard was reset");
    }
}

public class OOP {
    public static void main(String[] args){
        int num;
        num = 8;

        Keyboard obj=new Keyboard(100,"red");
//        AdvKeyboard newObj=new AdvKeyboard();
        obj.pressed();
//        newObj.hitNum();
        System.out.println(Keyboard.brand);
    }
}
