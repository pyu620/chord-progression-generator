import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        
        
        char mood = 'x';
    
        System.out.println("What mood do you want for your chord progression");
        System.out.println("Select: bright? / dark");
        
        Scanner moodScanner = new Scanner(System.in);
        String inMood = moodScanner.nextLine();
        
        

        if (inMood.equals("bright")){
            mood = 'b';
        } else if(inMood.equals("dark")){
            mood = 'd';
        }

         char genre = 'y';

        System.out.println("What genre is your chord progression for?");
        System.out.println("Select: jazz / pop / rock");

    
        Scanner genreScanner = new Scanner(System.in);
        String inGenre = genreScanner.nextLine();

        if(inGenre.equals("jazz")){
            genre = 'j';
        } else if(inGenre.equals("pop")){
            genre = 'p';
        } else if(inGenre.equals("rocfk")){
            genre = 'r';
        }
    
        //user's selection

        String [] Cmaj = {"Cmaj", "Dm", "Em", "Fmaj", "G", "Am", "Bdim"};
        String [] Cmin = {"Cm", "Ddim", "Ebmaj", "Fm", "Gm", "Abmaj", "Bbm"};
        String [] tension = {"7", "9", "b9", "13"};

        System.out.println(Cmaj[1]);

        
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    } 
}