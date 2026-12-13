package ru.mipt.bit.platformer.actions;

/**
 * Port: единый интерфейс игровой команды (use-case),
 * которую может инициировать игрок, AI или другой источник ввода.
 * Слой: application
 */
public interface AbstractAction {
    void execute();
}
