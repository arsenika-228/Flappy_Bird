package io.github.some_example_name;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class MovingBackround {
    Texture texture;

    float texture1X, texture2X;
    float speed = 120;

    public MovingBackround(String pathToTexture) {
        texture1X = 0;
        texture2X = Main.SCR_WIDTH;
        texture = new Texture(pathToTexture);
    }

    public void move(float delta) {
        texture1X -= speed * delta;
        texture2X -= speed * delta;

        if (texture1X <= -Main.SCR_WIDTH) {
            texture1X = texture2X + Main.SCR_WIDTH;
        }
        if (texture2X <= -Main.SCR_WIDTH) {
            texture2X = texture1X + Main.SCR_WIDTH;
        }
    }

    public void draw(Batch batch) {
        batch.draw(texture, texture1X, 0, Main.SCR_WIDTH, Main.SCR_HEIGHT);
        batch.draw(texture, texture2X, 0, Main.SCR_WIDTH, Main.SCR_HEIGHT);
    }

    public void dispose() {
        texture.dispose();
    }

}
