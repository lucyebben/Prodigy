import java.util.List;
import java.util.ArrayList;

public class Chord {
    String name;
    String soundFile;
    String imageFile;
    private static List<Chord> chords = new ArrayList<>();

    public Chord(String n, String sound, String image) {
        name = n;
        soundFile = sound;
        imageFile = image;

        chords.add(this);
    }

    public static List<Chord> getChords() {
        return chords;
    }

    public String name() {
        return name;
    }

    public String image() {
        return imageFile;
    }

    public String sound() {
        return soundFile;
    }
    
}
