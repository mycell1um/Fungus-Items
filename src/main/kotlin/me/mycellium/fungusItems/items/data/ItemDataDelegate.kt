package me.mycellium.fungusItems.items.data

import me.mycellium.fungusItems.items.components.HasData
import org.bukkit.persistence.PersistentDataType
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty


class ItemDataDelegate<T : Any>(
    val id: String? = null,
    val type: PersistentDataType<*, T>,
    val default: T
) : ReadWriteProperty<HasData, T> {

    constructor(type: PersistentDataType<*, T>, default: T) : this(null, type, default)

    override fun getValue(thisRef: HasData, property: KProperty<*>): T {
        return thisRef.ctx.get(if (id.isNullOrBlank()) property.name else id, type) ?: default
    }

    override fun setValue(thisRef: HasData, property: KProperty<*>, value: T) {
        thisRef.ctx.set(if (id.isNullOrBlank()) property.name else id, type, value)
    }
}