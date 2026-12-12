import java.util.ArrayList;
import java.util.Scanner;

class Review {
    private String comment;
    public Review(String comment){
        this.comment = comment;
    }

    public String getcomment(){
        return comment;
    }
}

public class CommentCollector {
    public static ArrayList<String> collectComments(ArrayList<Review> reviews){
        ArrayList<String> comments = new ArrayList<String>();

        for(int i = 0; i < reviews.size(); i++){
            String comment = reviews.get(i).getcomment();

            if (comment.contains("!")){
                comments.add(comment);
            }
        }

        return comments;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        ArrayList<Review> reviews = new ArrayList<Review>();

        System.out.print("How many reviews do u want to enter: ");
        int number = scn.nextInt();
        scn.nextLine();
        int j = 0;
        while(j < number){
            System.out.print("Enter the review " + (j + 1) + ": ");
            String comment = scn.nextLine();
            reviews.add(new Review(comment));
            j++;
        }

        ArrayList<String> result = collectComments(reviews);
        System.out.println("\nComments containing !:");

        for(int i = 0; i < result.size(); i++){
            System.out.println(result.get(i));
        }
    }
}
