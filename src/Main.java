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
        String [] tension = {"", "7", "9", "b9", "13"};

       int chord1 = 0;
       int chord2 = 1;
       int chord3 = 2;
       int chord4 = 3;
       int tensionNote = 0;

        System.out.println(Cmaj[chord1]+tension[tensionNote] + "-->" + Cmaj[chord2]+tension[tensionNote] + "-->" + Cmaj[chord3]+tension[tensionNote] + "-->" + Cmaj[chord4]+tension[tensionNote]);

        if(mood == 'b'){
            if (genre == 'j'){
                tensionNote = 2;
            } else if(genre == 'p'){
                tensionNote = 1;
            } else if(genre == 'r'){
                tensionNote = 0;
            }
            System.out.println(Cmaj[chord1]+tension[tensionNote] + "-->" + Cmaj[chord2]+tension[tensionNote] + "-->" + Cmaj[chord3]+tension[tensionNote] + "-->" + Cmaj[chord4]+tension[tensionNote]);

            }
        if(mood == 'd'){
             if (genre == 'j'){
                tensionNote = 2;
            } else if(genre == 'p'){
                tensionNote = 1;
            } else if(genre == 'r'){
                tensionNote = 0;
            }
            System.out.println(Cmin[chord1]+tension[tensionNote] + "-->" + Cmin[chord2]+tension[tensionNote] + "-->" + Cmin[chord3]+tension[tensionNote] + "-->" + Cmin[chord4]+tension[tensionNote]);

        }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    } 
}