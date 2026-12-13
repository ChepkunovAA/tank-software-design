package ru.mipt.bit.platformer.input;

import com.badlogic.gdx.Gdx;
import ru.mipt.bit.platformer.actions.AbstractAction;

import java.util.HashMap;
import java.util.Map;

/**
 * Adapter: реализация порта {@link InputHandler} поверх LibGDX-клавиатуры.
 * Слой: infrastructure
 */
public class KeyboardInputHandler implements InputHandler {

    private final Map<Integer, AbstractAction> actionMap = new HashMap<>();

    public KeyboardInputHandler addKey(Integer key, AbstractAction action) {
        actionMap.put(key, action);
        return this;
    }

    @Override
    public AbstractAction getActionTriggered() {
        for (Map.Entry<Integer, AbstractAction> entry: actionMap.entrySet()) {
            if (Gdx.input.isKeyPressed(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }
}