package ru.mipt.bit.platformer.actions.provider;

import ru.mipt.bit.platformer.actions.AbstractAction;

import java.util.List;

/**
 * Port: поставщик игровых команд для очередного тика
 * (например, команды NPC или другого внешнего источника).
 * Слой: application
 */
public interface ActionProvider {
    List<AbstractAction> getActions();
}
