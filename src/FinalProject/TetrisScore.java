package FinalProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TetrisScore implements Serializable{
	//Variables need to be saved
	int score;
	int level;
	int line;
	String playerName;
	
	public TetrisScore(int level, String playerName, int score, int line) {
		this.level = level;
		this.playerName = playerName;
		this.score = score;
		this.line =line;
	}
}

class SaveLoad{
	//Instantiate where needed variables to be saved
	GameManager gm;
	public SaveLoad(GameManager gm) {
		this.gm = gm;
	}
	public void save(List<TetrisScore> score) {
		//Write the array list to dat file
		try {
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("tetrisScores.dat")));
			oos.writeObject(score);
			
		} catch (Exception e) {
			System.out.println("Save error!");
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<TetrisScore> load() {
		//Read file and send it to array list
		try {
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("tetrisScores.dat")));
			return (List<TetrisScore>)ois.readObject();
			
		} catch(Exception e) {
			System.out.println("Load error!");
		}
		return new ArrayList<>();
	}
}