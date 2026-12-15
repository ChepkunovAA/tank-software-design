package ru.mipt.bit.platformer.input;

import ru.mipt.bit.platformer.actions.AbstractAction;


/**
 * Port: источник команд игрока.
 * Скрывает конкретный механизм ввода (клавиатура, сеть, бот и т.д.) от игрового цикла.
 * Слой: application
 */
public interface InputHandler {
    AbstractAction getActionTriggered();
}
