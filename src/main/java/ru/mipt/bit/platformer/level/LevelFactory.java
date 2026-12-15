package ru.mipt.bit.platformer.level;

import ru.mipt.bit.platformer.game.GameWorld;

/**
 * Port: фабрика создания/загрузки игрового мира.
 * Изолирует запуск от источника уровня.
 * Слой: application
 */
public interface LevelFactory {

    GameWorld generate();
}