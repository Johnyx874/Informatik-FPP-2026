package core_objects;

import high_level_objects.Button;
import high_level_objects.SignalLight;
import logic_systems.Event;
import logic_systems.Input;
import graphics.RendererGUI;
import graphics.Shader;
import graphics.Window;
import utility.Log;

import java.util.ArrayList;

public class UserInterface {

    RendererGUI renderer;
    ArrayList<Button> buttons = new ArrayList<>();
    ArrayList<ObjectGUI> objects = new ArrayList<>();

    public UserInterface(Window window, Shader shader) {

        renderer = new RendererGUI(window, shader);

    }

    public SignalLight createSignalLight(String name, float x, float y, float scale, String texPath) {

        SignalLight obj =
                new SignalLight(name, x, y, scale, texPath);

        objects.add(obj);

        return obj;
    }

    public Button createButton(String name, float x, float y, float width, float height, String texPath) {

        Button obj =
                new Button(name, x, y, width, height, texPath);

        buttons.add(obj);
        objects.add(obj);

        Log.print("game_objects.ObjectGUI '" + obj.name + "' created!");

        return obj;
    }

    public void cleanup() {
        objects.removeIf(obj -> obj.shouldDestroy);
    }

    public void updateObjects(Input input) {

        Event.leftButtonPressed = false;
        Event.rightButtonPressed = false;
        Event.middleButtonPressed = false;


        for (ObjectGUI obj : objects) {
            if (obj instanceof SignalLight) {
                obj.update();
            }
        }

        for (Button button : buttons) {

            button.switchToNormal();

            if (input.mouse.hovering(button)) {
                button.switchToHovered();
            }

            if (input.mouse.leftHeld(button)) {

                button.switchToPressed();

                if (input.mouse.leftClicked(button)) {
                    Event.playerHasGravity = !Event.playerHasGravity;
                }

                switch (button.name) {
                    case "Left high_level_objects.Button" -> Event.leftButtonPressed = true;
                    case "Right high_level_objects.Button" -> Event.rightButtonPressed = true;
                    case "Middle high_level_objects.Button" -> Event.middleButtonPressed = true;
                }

            }

        }


    }

    public void render() {
        renderer.renderGUI(objects);
    }
}
