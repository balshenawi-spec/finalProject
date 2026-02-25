
import finishproject.Slide;

public class Main {
    public static void main(String[] args) {
        Slideshow myPresentation = new Slideshow("My Vacation Project");
        
        myPresentation.addSlide(new Slide("C:/images/photo1.jpg", 5));
        myPresentation.addSlide(new Slide("C:/images/photo2.png", 3));
        
        myPresentation.setAudio("C:/audio/background.mp3");

        System.out.println("Total slides: " + myPresentation.getSlideCount());
        System.out.println("Total Presentation Duration: " + myPresentation.getTotalDuration() + " seconds.");
    }
}