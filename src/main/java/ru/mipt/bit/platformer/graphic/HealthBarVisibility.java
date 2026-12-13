package ru.mipt.bit.platformer.graphic;

/**
 * Слой application: хранит состояние видимости health bar,
 * переключаемое командой и читаемое графическим адаптером.
 */
public class HealthBarVisibility {

    private boolean visible;

    public HealthBarVisibility() {
        this(false);
    }

    public HealthBarVisibility(boolean visible) {
        this.visible = visible;
    }

    public void toggle() {
        visible = !visible;
    }

    public boolean isVisible() {
        return visible;
    }
}
