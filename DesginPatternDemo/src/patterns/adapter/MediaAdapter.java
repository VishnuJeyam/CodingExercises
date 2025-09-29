package patterns.adapter;
public class MediaAdapter implements MediaPlayer {
    private AdvancedMediaPlayer advancedPlayer;
    public MediaAdapter() { advancedPlayer = new AdvancedMediaPlayer(); }
    public void play(String fileName) {
        if (fileName.endsWith(".mp3")) {
            System.out.println("Playing MP3 file: " + fileName);
        } else if (fileName.endsWith(".mp4")) {
            advancedPlayer.playMp4(fileName);
        } else {
            System.out.println("Invalid file format: " + fileName);
        }
    }
}