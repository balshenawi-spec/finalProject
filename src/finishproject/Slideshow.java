import finishproject.Slide;
import java.util.ArrayList;
import java.util.List;

public class Slideshow {
    private String title;
    private List<Slide> slides;
    private String audioPath;

    public Slideshow(String title) {
        this.title = title;
        this.slides = new ArrayList<>();
        this.audioPath = "";
    }

    public void addSlide(Slide slide) {
        if (slide != null) {
            slides.add(slide);
            System.out.println("Slide added successfully to: " + title);
        }
    }

    public int getTotalDuration() {
        int total = 0;
        for (Slide slide : slides) {
            total += slide.getDuration();
        }
        return total;
    }

    public void setAudio(String audioPath) {
        this.audioPath = audioPath;
    }
    
    public int getSlideCount() {
        return slides.size();
    }
}