public class Student {

    private String name;
    private int score;

    public Student(String name,int score){
        this.name = name;
        this.score = score;
    }

    public void printInfo(){
        System.out.println("名前は"+name+"点数は"+score);
    }
}