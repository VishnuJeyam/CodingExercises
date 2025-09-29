package patterns.adapter;
public class AdapterDemo {
    public static void main(String[] args) {
        MediaPlayer player = new MediaAdapter();
        player.play("song.mp3");
        player.play("video.mp4");
        player.play("document.pdf");
    }
}