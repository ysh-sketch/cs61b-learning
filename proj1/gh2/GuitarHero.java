package gh2;
import edu.princeton.cs.algs4.StdAudio;
import edu.princeton.cs.algs4.StdDraw;

public class GuitarHero {

    public static void main(String[] args){
        String keyboard = "q2we4r5ty7u8i9op-[=zxdcfvgbnjmk,.;/' ";
        GuitarString[] strings = new GuitarString[37];
        for (int i = 0; i < 37; i++) {
            double frequency = 440 * Math.pow(2, (i - 24) / 12.0);  // ← 公式在这里用！
            strings[i] = new GuitarString(frequency);
        }
        StdDraw.show();
        while(true){
            if (StdDraw.hasNextKeyTyped()){
                char k = StdDraw.nextKeyTyped();
                int index = keyboard.indexOf(k);
                if (index != -1) {
                    strings[index].pluck();
                }
            }
            double sample = 0;
            for (int i = 0; i < 37; i++) {
                sample += strings[i].sample();   // 37根弦的声音叠加
            }
            StdAudio.play(sample);
            for (int i = 0; i < 37; i++) {
                strings[i].tic();
            }
        }
    }
}
