// Player.java

package high_level_objects;

import graphics.Animation;
import graphics.Texture;
import logic_systems.Event;
import logic_systems.Input;
import utility.Vector2;

import static org.lwjgl.glfw.GLFW.*;

public class Player extends Entity {

    Animation animationLeft = new Animation(3, 0.5f);
    Animation animationRight = new Animation(3, 0.5f);

    /*

    Animation animation = new Animation();

    animation.addTexture("nach links gucken");
    animation.addTexture("nach rechts gucken");

    animation.addSlide("links gehen 1");
    animation.addSlide("links gehen 2");
    animation.addSlide("links gehen 3");

    animation.addSlide("rechts gehen 1");
    animation.addSlide("rechts gehen 2");
    animation.addSlide("rechts gehen 3");

    if (input.pressed(GLFW_KEY_A)) {
            velocity.x = -movementSpeed;
            if (input.clicked(GLFW_KEY_A)) animationLeft.resetState();
            texture = animationLeft.update(deltaTime);
    }

    */

    Texture idleTexture;
    Texture jumpIdleTexture;
    Texture jumpLeftTexture;
    Texture jumpRightTexture;

    float movementSpeed;
    float jumpStrength;

    public Player(float x, float y) {

        super("Purpur", x, y, 100, 100, "./assets/purpur/purpur.png");

        String path = "./assets/purpur/";

        idleTexture = new Texture(path + "purpur_idle.png");
        jumpIdleTexture = new Texture(path + "jump/idle.png");
        jumpLeftTexture = new Texture(path + "jump/left.png");
        jumpRightTexture =  new Texture(path + "jump/right.png");

        animationLeft.addSlide(path + "walk_left/slide_1.png");
        animationLeft.addSlide(path + "walk_left/slide_2.png");
        animationLeft.addSlide(path + "walk_left/slide_3.png");
        animationLeft.addSlide(path + "walk_left/slide_2.png");

        animationRight.addSlide(path + "walk_right/slide_1.png");
        animationRight.addSlide(path + "walk_right/slide_2.png");
        animationRight.addSlide(path + "walk_right/slide_3.png");
        animationRight.addSlide(path + "walk_right/slide_2.png");

        movementSpeed = 300;
        jumpStrength = 500f;
    }

    private void move(Input input, float deltaTime) {

        texture = idleTexture;
        velocity.x = 0;
        if (!Event.playerHasGravity) { velocity.y = 0; }

        if (input.pressed(GLFW_KEY_A)) {
            velocity.x = -movementSpeed;
            if (input.clicked(GLFW_KEY_A)) animationLeft.resetState();
            texture = animationLeft.update(deltaTime);
        }
        if (input.pressed(GLFW_KEY_D)) {
            velocity.x = movementSpeed;
            if (input.clicked(GLFW_KEY_D)) animationRight.resetState();
            texture = animationRight.update(deltaTime);
        }
        if (input.pressed(GLFW_KEY_W) && !Event.playerHasGravity) {
            velocity.y = -movementSpeed;
        }
        if (input.pressed(GLFW_KEY_S) && !Event.playerHasGravity) {
            velocity.y = movementSpeed;
        }

        if (isGrounded && input.clicked(GLFW_KEY_SPACE)) {
            velocity.y -= jumpStrength;
        }

        if (!isGrounded) { texture = jumpIdleTexture; }
        if (!isGrounded && input.pressed(GLFW_KEY_A)) { texture = jumpLeftTexture; }
        if (!isGrounded && input.pressed(GLFW_KEY_D)) { texture = jumpRightTexture; }

    }

    private void buttonMove() {
        if (Event.leftButtonPressed) {
            velocity.x = -movementSpeed;
        }
        else if (Event.rightButtonPressed) {
            velocity.x = movementSpeed;
        }
        else if (Event.middleButtonPressed && isGrounded) {
            velocity.y -= 1f;
        }
        else {
            velocity.x = 0;
        }
    }

    private void checkDragged(Input input) {
        if (input.mouse.leftHeld(this)) {
            position.x = input.mouse.position.x - width / 2f;
            position.y = input.mouse.position.y - height / 2f;

            velocity = new Vector2(0,0);
        }
    }

    @Override
    public void update(float deltaTime) {}

    public void update(Input input, float deltaTime) {

        move(input, deltaTime);

        //buttonMove();

        /*
        if (input.clicked(GLFW_KEY_R) && texture == texHelmetOn) {
            texture = texHelmetOff;
            utility.Log.print("< AHHH! I CAN'T BREATHE!! >");

            movementSpeed = 1f;
        }
        else if (input.clicked(GLFW_KEY_R) && texture == texHelmetOff) {
            texture = texHelmetOn;
            utility.Log.print("< Puh.. some air.. >");

            movementSpeed = 2f;
        }
         */

        checkDragged(input);

        //animation.update(deltaTime);

        //this.texture = animation.iterateFacingLeft(deltaTime);

        super.update(deltaTime);

    }



}
