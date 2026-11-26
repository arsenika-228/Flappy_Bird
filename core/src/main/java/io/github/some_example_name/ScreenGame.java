package io.github.some_example_name;

import static io.github.some_example_name.Main.SCR_HEIGHT;
import static io.github.some_example_name.Main.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

public class ScreenGame implements Screen {

    Main Main;

    Bird bird;
    PointCounter pointCounter;
    PointCounter levelText;
    PointCounter pauseButtonText;
    PointCounter pauseTitle;
    PointCounter pauseHelp;
    PointCounter startText;
    MovingBackround background;

    int tubeCount = 3;
    Tube[] tubes;

    int gamePoints;
    int gameLevel;
    boolean isGameOver;
    boolean isGameStarted;
    boolean isPaused;

    public ScreenGame(Main Main) {
        this.Main = Main;

        initTubes();
        background = new MovingBackround("game_bg.png");
        bird = new Bird(20, SCR_HEIGHT / 2, 250, 200);
        pointCounter = new PointCounter(35, 680, 3f);
        levelText = new PointCounter(35, 625, 2f);
        pauseButtonText = new PointCounter(1100, 680, 2.2f);
        pauseTitle = new PointCounter(505, 430, 4f);
        pauseHelp = new PointCounter(420, 360, 2f);
        startText = new PointCounter(430, 430, 3f);
    }


    @Override
    public void show() {
        gamePoints = 0;
        gameLevel = 1;
        isGameOver = false;
        isGameStarted = false;
        isPaused = false;
        bird.reset(SCR_HEIGHT / 2 - bird.height / 2);

        for (int i = 0; i < tubeCount; i++) {
            tubes[i].setDifficulty(gameLevel);
            tubes[i].reset(i);
        }
    }

    @Override
    public void render(float delta) {

        if (isGameOver) {
            Main.screenRestart.gamePoints = gamePoints;
            Main.setScreen(Main.screenRestart);
            return;
        }

        boolean screenTouched = Gdx.input.justTouched();
        boolean pausePressed = Gdx.input.isKeyJustPressed(Input.Keys.P);

        if (screenTouched) {
            Vector3 touch = Main.camera.unproject(
                new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (touch.x >= 1060 && touch.x <= SCR_WIDTH
                && touch.y >= 610 && touch.y <= SCR_HEIGHT) {
                pausePressed = true;
                screenTouched = false;
            }
        }

        if (pausePressed && isGameStarted) {
            isPaused = !isPaused;
        }

        boolean playerPressed = screenTouched
            || Gdx.input.isKeyJustPressed(Input.Keys.SPACE);

        if (playerPressed && !isPaused) {
            isGameStarted = true;
            bird.onClick();
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Main.setScreen(Main.screenMenu);
            return;
        }

        float safeDelta = Math.min(delta, 0.05f);

        if (isGameStarted && !isPaused) {
            background.move(safeDelta);
            bird.fly(safeDelta);

            if (!bird.isInField()) {
                isGameOver = true;
            }

            for (Tube tube : tubes) {
                tube.move(safeDelta);

                if (tube.isHit(bird)) {
                    isGameOver = true;
                } else if (tube.needAddPoint(bird)) {
                    gamePoints += 1;
                    tube.setPointReceived();

                    int newLevel = gamePoints / 5 + 1;
                    if (newLevel != gameLevel) {
                        gameLevel = newLevel;
                        updateTubeDifficulty();
                    }
                }
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        Main.camera.update();
        Main.batch.setProjectionMatrix(Main.camera.combined);
        Main.batch.begin();

        background.draw(Main.batch);
        bird.draw(Main.batch);
        for (Tube tube : tubes) tube.draw(Main.batch);
        pointCounter.draw(Main.batch, gamePoints);
        levelText.drawTextWithShadow(Main.batch, "LEVEL: " + gameLevel);
        pauseButtonText.drawTextWithShadow(Main.batch, isPaused ? "PLAY" : "PAUSE");

        if (!isGameStarted) {
            startText.drawText(Main.batch, "TAP OR PRESS SPACE");
        }

        if (isPaused) {
            pauseTitle.drawTextWithShadow(Main.batch, "PAUSED");
            pauseHelp.drawTextWithShadow(Main.batch, "TAP PLAY OR PRESS P");
        }

        Main.batch.end();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        bird.dispose();
        background.dispose();
        pointCounter.dispose();
        levelText.dispose();
        pauseButtonText.dispose();
        pauseTitle.dispose();
        pauseHelp.dispose();
        startText.dispose();
        for (int i = 0; i < tubeCount; i++) {
            tubes[i].dispose();
        }
    }

    void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }

    void updateTubeDifficulty() {
        for (Tube tube : tubes) {
            tube.setDifficulty(gameLevel);
        }
    }

}
