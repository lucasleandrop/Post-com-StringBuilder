import Entities.Comment;
import Entities.Post;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        Comment c1 = new Comment("Tenha uma ótima viagem");
        Comment c2 = new Comment("Oh que bacana");
        Post p1 = new Post(sdf.parse("21/10/2025 13:00:05"),"Viagem a Londres","Estou indo viajar a Londres!!!",12);
        p1.addComments(c1);
        p1.addComments(c2);




        Comment c3 = new Comment("Que Lindo");
        Comment c4 = new Comment("Oh Onde você comprou? Adorei!");
        Comment c5 = new Comment("Que maravilha!!!");
        Post p2 = new Post(sdf.parse("21/10/2023 23:00:05"),"Comprinha na Gucci","Olha esse sapato que maravilhoso!!!",1232);
        p2.addComments(c3);
        p2.addComments(c4);
        p2.addComments(c5);




        System.out.println(p1);
        System.out.println(p2);



    }
}
