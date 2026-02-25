package finishproject;

public class Slide {
    private String imagePath;
    private int durationInSeconds;

    public Slide(String imagePath, int durationInSeconds) {
        this.imagePath = imagePath;
        this.durationInSeconds = durationInSeconds;
    }

    public String getImagePath() {
        return imagePath;
    }

    public int getDuration() {
        return durationInSeconds;
    }

    public void setDuration(int durationInSeconds) {
        if(durationInSeconds > 0) {
            this.durationInSeconds = durationInSeconds;
        } else {
            System.out.println("Duration must be greater than zero.");
        }
    }
}