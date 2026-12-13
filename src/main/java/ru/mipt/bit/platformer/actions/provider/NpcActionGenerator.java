package ru.mipt.bit.platformer.actions.provider;

import ru.mipt.bit.platformer.actions.AbstractAction;
import ru.mipt.bit.platformer.objects.Tank;

/**
 * Port: стратегия/политика выбора следующего действия для NPC-танка.
 * Позволяет заменить алгоритм AI без изменения прикладной логики.
 * Слой: application
 */
public interface NpcActionGenerator {
    AbstractAction getNextAction(Tank tank);
}
