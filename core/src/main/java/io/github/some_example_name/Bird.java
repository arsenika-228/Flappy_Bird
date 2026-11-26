package io.github.some_example_name;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import static io.github.some_example_name.Main.SCR_HEIGHT;


public class Bird {

    int x;
    float y;
    int width, height;

    float verticalSpeed;
    final float jumpSpeed = 480;
    final float gravity = -1000;
    final float maxFallSpeed = -650;

    int frameCounter;
    Texture[] framesArray;

    public Bird(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        frameCounter = 0;

        framesArray = new Texture[]{
            new Texture("bird0.png"),
            new Texture("bird1.png"),
            new Texture("bird2.png"),
            new Texture("bird1.png"),
        };
    }

    public void reset(int y) {
        this.y = y;
        verticalSpeed = 0;
        frameCounter = 0;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void onClick() {
        verticalSpeed = jumpSpeed;
    }

    public void fly(float delta) {
        verticalSpeed += gravity * delta;

        if (verticalSpeed < maxFallSpeed) {
            verticalSpeed = maxFallSpeed;
        }

        y += verticalSpeed * delta;
    }

    public boolean isInField() {
        return y >= 0 && y + height <= SCR_HEIGHT;
    }

    public void draw(Batch batch) {
        int frameMultiplier = 10;
        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);
        if (frameCounter++ == framesArray.length * frameMultiplier - 1) frameCounter = 0;
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }

}
