package io.github.some_example_name;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Main extends Game {

    public SpriteBatch batch;
    public OrthographicCamera camera;

    public static final int SCR_WIDTH = 1280;
    public static final int SCR_HEIGHT = 720;

    public ScreenGame screenGame;
    public ScreenMenu screenMenu;
    public ScreenRestart screenRestart;
    private Preferences preferences;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);
        preferences = Gdx.app.getPreferences("flappy-bird-save");

        screenGame = new ScreenGame(this);
        screenMenu = new ScreenMenu(this);
        screenRestart = new ScreenRestart(this);

        setScreen(screenMenu);
    }

    public int getBestScore() {
        return preferences.getInteger("bestScore", 0);
    }

    public void saveBestScore(int score) {
        if (score > getBestScore()) {
            preferences.putInteger("bestScore", score);
            preferences.flush();
        }
    }


    @Override
    public void dispose() {
        screenGame.dispose();
        screenMenu.dispose();
        screenRestart.dispose();
        batch.dispose();
    }
}
