public class tastStudent {
    public static void main(String[] args){
        student s1 = new student(68,"Somchai", 3.75);
        student s2 = new student(68,"Weera", 3.65);
        student s3 = new student(68,"Manee", 3.32);
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        IO.println(s1.gatInfo());
    }
}
