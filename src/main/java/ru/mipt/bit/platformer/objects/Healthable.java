package ru.mipt.bit.platformer.objects;

/**
 * Domain слой: объект, имеющий здоровье и способный отображать health bar.
 */
public interface Healthable {

    int getHitpoints();

    int getMaxHitpoints();
}
