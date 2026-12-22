package me.mycellium.fungusItems.items.data

import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType

data class ItemDataKey<T : Any>(val id: String, val type: PersistentDataType<*, T>) {
    val key = NamespacedKey.minecraft(id)

    companion object {
        fun <T: Any> ItemStack.getData(data: ItemDataKey<T>) {
            this.itemMeta.persistentDataContainer.get(data.key, data.type)
        }

        fun <T : Any> ItemStack.setData(data: ItemDataKey<T>, value: T) {
            this.itemMeta.persistentDataContainer.set(data.key, data.type, value)
        }
    }
}