package io.github.some_example_name;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class PointCounter {
    int x, y;
    BitmapFont font;

    public PointCounter(int x, int y) {
        this(x, y, 5f);
    }

    public PointCounter(int x, int y, float fontSize) {
        this.x = x;
        this.y = y;

        font = new BitmapFont();
        font.getData().setScale(fontSize);
        font.setColor(Color.WHITE);
    }

    public void draw(Batch batch, int countOfPoints) {
        font.draw(batch, "Score: " + countOfPoints, x, y);
    }

    public void drawText(Batch batch, String text) {
        font.draw(batch, text, x, y);
    }

    public void drawTextWithShadow(Batch batch, String text) {
        font.setColor(0.1f, 0.1f, 0.2f, 0.7f);
        font.draw(batch, text, x + 5, y - 5);

        font.setColor(Color.WHITE);
        font.draw(batch, text, x, y);
    }

    public void dispose() {
        font.dispose();
    }

}
