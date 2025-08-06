//Driver Class --> butuh method
public class FriendTest {
    public static void main(String[] args) {
        //membuat abject
        Friend rahman = new Friend("rahman", 15, "Kerja di luar negeri", "olaraga");
        rahman.print();
         
        
        Friend grisli = new Friend("grisli", 16, "data sains tist", "belajar");
        grisli.print();


         Friend el = new Friend("el", 16, "fullstack developer", "memasak" );
         el.print();


         Friend rohman = new Friend("rohman", 15, "web desain", "run");
         rohman.print();

         Friend fabriyan = new Friend("fabriyan", 15, "computer sains", "menonton flim");
         fabriyan.print();
         
    }
}