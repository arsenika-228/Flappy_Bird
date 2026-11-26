package io.github.some_example_name;

import static io.github.some_example_name.Main.SCR_HEIGHT;
import static io.github.some_example_name.Main.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {

    Texture textureUpperTube;
    Texture textureDownTube;

    Random random;

    float x;
    int gapY;
    int distanceBetweenTubes;

    boolean isPointReceived;

    float speed = 300;
    final int width = 200;
    final int height = 700;
    int gapHeight = 400;
    int nextGapHeight = 400;
    int padding = 100;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();

        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);

        textureUpperTube = new Texture("tube_flipped.png");
        textureDownTube = new Texture("tube.png");

        reset(tubeIdx);
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move(float delta) {
        x -= speed * delta;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            makeNewGap();
        }
    }

    public void reset(int tubeIndex) {
        x = SCR_WIDTH + distanceBetweenTubes * tubeIndex;
        isPointReceived = false;
        makeNewGap();
    }

    public void setDifficulty(int level) {
        speed = 300 + (level - 1) * 35;
        nextGapHeight = Math.max(300, 400 - (level - 1) * 20);
    }

    private void makeNewGap() {
        gapHeight = nextGapHeight;
        int randomArea = SCR_HEIGHT - 2 * (padding + gapHeight / 2);
        gapY = gapHeight / 2 + padding + random.nextInt(randomArea);
    }

    public boolean isHit(Bird bird) {
        int marginX = 25;
        int marginY = 20;

        float birdLeft = bird.x + marginX;
        float birdRight = bird.x + bird.width - marginX;
        float birdBottom = bird.y + marginY;
        float birdTop = bird.y + bird.height - marginY;

        boolean birdIsNearTube = birdRight >= x && birdLeft <= x + width;

        // down tube collision
        if (birdBottom <= gapY - gapHeight / 2 && birdIsNearTube)
            return true;
        // upper tube collision
        if (birdTop >= gapY + gapHeight / 2 && birdIsNearTube)
            return true;

        return false;
    }

    public boolean needAddPoint(Bird bird) {
        return !isPointReceived && bird.x > x + width;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }
}
