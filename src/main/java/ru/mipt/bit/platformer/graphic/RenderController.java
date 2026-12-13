package ru.mipt.bit.platformer.graphic;

/**
 * Port: управление отрисовкой игрового состояния.
 * Прикладной/запускающий код вызывает его, не зная о деталях графического движка.
 * Слой: application
 */
public interface RenderController {

    void render();

    void dispose();
}
