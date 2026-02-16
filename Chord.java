import java.util.List;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class Chord {
    String id;
    String name;
    String soundFile;
    String imageFile;
    String properties;

    private static List<Chord> chords = new ArrayList<>();

    public Chord(String i, String n, String sound, String image) {
        id = i;
        name = n;
        soundFile = sound;
        imageFile = image;

        loadProperties();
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

    public String getProperties() {
        return properties;
    }

    private void loadProperties() {
        String filePath = "resources/info/" + id + ".txt";

        try (InputStream in = getClass().getResourceAsStream(filePath)) {
            if (in == null) {
                properties = "No info available";
            }

            else {
                properties = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }

        } catch(IOException e) {
            properties = "Error loading properties.";
        }

    
    }
    
}
