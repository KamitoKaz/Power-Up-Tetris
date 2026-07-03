package FinalProject;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineEvent.Type;
import javax.sound.sampled.LineListener;

public class Sounds {
	//Instantiating needed variable types
	Clip musicClip;
	URL url[] = new URL[12];
	//Placing sounds to url array
	public Sounds () {
		url[0] = getClass().getResource("/OpeningBGM.wav");
		url[1] = getClass().getResource("/GamePlayBGM.wav");
		url[2] = getClass().getResource("/PauseBGM.wav");
		url[3] = getClass().getResource("/gameOver.wav");
		url[4] = getClass().getResource("/deleteLine.wav");
		url[5] = getClass().getResource("/cantRotatewav.wav");
		url[6] = getClass().getResource("/rotation.wav");
		url[7] = getClass().getResource("/placed.wav");
		url[8] = getClass().getResource("/switch.wav");
		url[9] = getClass().getResource("/levelUp.wav");
		url[10] = getClass().getResource("/deleteLineGold.wav");
		url[11] = getClass().getResource("/casino1.wav");
	}
	
	//When called, the parameter should have what sounds it will play
	public void play (int i, boolean music) {
		
		try {
			//The boolean is categorizing which is sound effects or music
			AudioInputStream ais = AudioSystem.getAudioInputStream(url[i]);
			Clip clip = AudioSystem.getClip();
			
			if (music) {
				//If music, transfer is to another variable
				musicClip = clip;
			}
			//Pass ais or audio to clip
			clip.open(ais);
			clip.addLineListener(new LineListener() {
				//To save memory usage in computer, after playing close the clip
				@Override
				public void update(LineEvent event) {
					// TODO Auto-generated method stub
						if (event.getType() == Type.STOP) {
							clip.close();
						}
					}
			});
			ais.close();
			//Play the sound
			clip.start();
			
		} catch (Exception e) {
		}
	}
	//Loop the music
	public void loop() {
		musicClip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	//Stop music from looping
	public void stop() {
		musicClip.stop();
		musicClip.close();
	}
}

