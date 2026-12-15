package ru.mipt.bit.platformer.game;

import ru.mipt.bit.platformer.objects.FieldObject;

/**
 * Port: контракт уведомлений о изменениях объектов мира.
 * Реализуется адаптерами, которым нужно реагировать на добавление/удаление объектов (например, рендерингом).
 * Слой: application
 */
public interface WorldObserver {

    void onObjectAdded(FieldObject object);

    void onObjectRemoved(FieldObject object);
}
