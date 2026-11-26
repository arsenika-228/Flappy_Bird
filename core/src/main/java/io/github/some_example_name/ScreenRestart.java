package io.github.some_example_name;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

public class ScreenRestart implements Screen {

    Main Main;

    MovingBackround background;
    PointCounter pointCounter;
    PointCounter bestPointCounter;
    PointCounter newRecordText;
    PointCounter title;
    TextButton buttonRestart;
    TextButton buttonMenu;

    int gamePoints;
    boolean isNewRecord;

    public ScreenRestart(Main Main) {
        this.Main = Main;

        pointCounter = new PointCounter(750, 530);
        bestPointCounter = new PointCounter(750, 400, 4f);
        newRecordText = new PointCounter(750, 325, 2.5f);
        title = new PointCounter(700, 650, 5f);
        buttonRestart = new TextButton(100, 400, "Restart");
        buttonMenu = new TextButton(100, 150, "Menu");
        background = new MovingBackround("restart_bg.png");
    }

    @Override
    public void show() {
        isNewRecord = gamePoints > Main.getBestScore();
        Main.saveBestScore(gamePoints);
    }

    @Override
    public void render(float delta) {

        if (Gdx.input.isKeyJustPressed(Input.Keys.R)
            || Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            Main.setScreen(Main.screenGame);
            return;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.M)
            || Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Main.setScreen(Main.screenMenu);
            return;
        }

        if (Gdx.input.justTouched()) {

            Vector3 touch = Main.camera.unproject(
                new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonRestart.isHit((int) touch.x, (int) touch.y)) {
                Main.setScreen(Main.screenGame);
            }
            if (buttonMenu.isHit((int) touch.x, (int) touch.y)) {
                Main.setScreen(Main.screenMenu);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        Main.camera.update();
        Main.batch.setProjectionMatrix(Main.camera.combined);
        Main.batch.begin();

        background.draw(Main.batch);
        title.drawText(Main.batch, "GAME OVER");
        buttonMenu.draw(Main.batch);
        buttonRestart.draw(Main.batch);
        pointCounter.draw(Main.batch, gamePoints);
        bestPointCounter.drawText(Main.batch, "Best: " + Main.getBestScore());
        if (isNewRecord) {
            newRecordText.drawTextWithShadow(Main.batch, "NEW BEST!");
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
        background.dispose();
        buttonRestart.dispose();
        buttonMenu.dispose();
        pointCounter.dispose();
        bestPointCounter.dispose();
        newRecordText.dispose();
        title.dispose();
    }
}
