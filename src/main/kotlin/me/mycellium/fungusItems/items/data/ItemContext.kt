package me.mycellium.fungusItems.items.data

import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin

class ItemContext(
    val plugin: JavaPlugin,
    val itemStack: ItemStack
) {

    private fun key(id: String) = NamespacedKey(plugin, id)

    fun <T : Any> get(id: String, type: PersistentDataType<*, T>): T? =
        itemStack.itemMeta.persistentDataContainer.get(key(id), type)

    fun <T : Any> set(id: String, type: PersistentDataType<*, T>, value: T) {
        itemStack.editMeta { meta ->
            meta.persistentDataContainer.set(key(id), type, value)
        }
    }
}