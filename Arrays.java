class Student{
    int rollNo;
    String name;

    public Student(int rollNo,String name){
        this.rollNo=rollNo;
        this.name=name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNo=" + rollNo +
                '}';
    }
}


public class Arrays {

    public static void main(String[] args){

//        arrays
        int[] nums={6,8,3,2};
        for(int n :nums){
            System.out.println(n);
        }
        Student[] s=new Student[4];
        s[0] = new Student(4,"rich");
        s[1] = new Student(1,"richa");
        s[2] = new Student(2,"richar");
        s[3] = new Student(3,"richard");
        for(Student stu : s){
            System.out.println(stu);
        }

    }
}
