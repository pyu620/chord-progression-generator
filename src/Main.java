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
        } else if(inGenre.equals("rock")){
            genre = 'r';
        }
    
        //user's selection

        String [] Cmaj = {"Cmaj", "Dm", "Em", "Fmaj", "G", "Am", "Bdim"};
        String [] Cmin = {"Cm", "Ddim", "Ebmaj", "Fm", "Gm", "Abmaj", "Bbm"};
        String [] tension = {"", "7", "9", "b9", "13"};

       int chord1 = 0;
       int chord2 = 1;
       int chord3 = 4;
       int chord4 = 0;
       int tension1 = 0;
       int tension2 = 0;
       int tension3 = 0;
       int tension4 = 0;

       int [][] jazzChordp = {
        {0,1,4,0},
        {5,1,4,0},
        {3,4,6,0},
        {1,4,2,5}
       };

       int [][] popChorp = {
        {0,1,4,0},
        {5,1,4,0},
        {3,4,6,0},
        {1,4,2,5}

       };


       int [][] rockChorp = {
        {0,4,5,3},
        {0,3,5,4},
        {0,2,6,3},
        {0,2,3,5}
       };
        if(mood == 'b'){
            if (genre == 'j'){
                tension1 = 2;
                tension2 = 2;
                tension3 = 4;
                tension4 = 1;
            } else if(genre == 'p'){
                tension1 = 1;
                tension2 = 1;
                tension3 = 4;
                tension4 = 0;
            } else if(genre == 'r'){
                tension1 = 0;
                tension2 = 0;
                tension3 = 4;
                tension4 = 0;
            }
            System.out.println(Cmaj[chord1]+tension[tension1] + "-->" + Cmaj[chord2]+tension[tension2] + "-->" + Cmaj[chord3]+tension[tension3] + "-->" + Cmaj[chord4]+tension[tension4]);

            }
        if(mood == 'd'){
             if (genre == 'j'){
                tension1 = 2;
                tension2 = 2;
                tension3 = 4;
                tension4 = 1;
            } else if(genre == 'p'){
                tension1 = 1;
                tension2 = 1;
                tension3 = 4;
                tension4 = 0;
            } else if(genre == 'r'){
                tension1 = 0;
                tension2 = 0;
                tension3 = 4;
                tension4 = 0;
            }
            System.out.println(Cmin[chord1]+tension[tension1] + "-->" + Cmin[chord2]+tension[tension2] + "-->" + Cmin[chord3]+tension[tension3] + "-->" + Cmin[chord4]+tension[tension4]);

        }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    } 
}