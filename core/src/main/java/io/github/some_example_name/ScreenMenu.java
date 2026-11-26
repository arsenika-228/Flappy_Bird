package io.github.some_example_name;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

public class ScreenMenu implements Screen {

    Main Main;

    MovingBackround background;
    TextButton buttonStart;
    TextButton buttonExit;
    Bird menuBird;
    PointCounter title;
    PointCounter subtitle;
    PointCounter bestScoreText;

    float animationTime;

    public ScreenMenu(Main Main) {
        this.Main = Main;

        buttonStart = new TextButton(740, 330, "PLAY", 360, 120, 3.5f);
        buttonExit = new TextButton(740, 180, "EXIT", 360, 120, 3.5f);

        background = new MovingBackround("game_bg.png");
        menuBird = new Bird(190, 280, 320, 240);

        title = new PointCounter(385, 660, 6f);
        subtitle = new PointCounter(475, 575, 2.2f);
        bestScoreText = new PointCounter(780, 510, 2.5f);
    }

    @Override
    public void show() {
        animationTime = 0;
        menuBird.reset(280);
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)
            || Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            Main.setScreen(Main.screenGame);
            return;
        }

        if (Gdx.input.justTouched()) {

            Vector3 touch = Main.camera.unproject(
                new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonStart.isHit((int) touch.x, (int) touch.y)) {
                Main.setScreen(Main.screenGame);
                return;
            }
            if (buttonExit.isHit((int) touch.x, (int) touch.y)) {
                Gdx.app.exit();
            }
        }

        float safeDelta = Math.min(delta, 0.05f);
        animationTime += safeDelta;
        background.move(safeDelta * 0.35f);

        float birdY = 280 + MathUtils.sin(animationTime * 2.5f) * 20;
        menuBird.setY(birdY);

        ScreenUtils.clear(1, 0, 0, 1);
        Main.camera.update();
        Main.batch.setProjectionMatrix(Main.camera.combined);
        Main.batch.begin();

        background.draw(Main.batch);
        title.drawTextWithShadow(Main.batch, "FLAPPY BIRD");
        subtitle.drawTextWithShadow(Main.batch, "FLY THROUGH THE CITY");
        bestScoreText.drawTextWithShadow(Main.batch, "BEST: " + Main.getBestScore());
        menuBird.draw(Main.batch);
        buttonStart.draw(Main.batch);
        buttonExit.draw(Main.batch);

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
        buttonExit.dispose();
        buttonStart.dispose();
        menuBird.dispose();
        title.dispose();
        subtitle.dispose();
        bestScoreText.dispose();
    }
}
