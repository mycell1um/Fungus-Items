package me.mycellium.fungusItems.items

import me.mycellium.fungusItems.items.components.IsUnique
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import java.util.UUID

object ItemManager {
    private val instances = mutableMapOf<String, AbstractFungusItem>()

    fun register(item: AbstractFungusItem) {
        require(instances.putIfAbsent(item.id.lowercase(), item) == null) {
            "Item '${item.id}' is already registered."
        }
    }

    fun get(id: String) = instances[id.lowercase()]

    fun find(stack: ItemStack?): AbstractFungusItem? {
        val id = stack?.itemMeta?.persistentDataContainer?.get(ITEM_ID_KEY, PersistentDataType.STRING) ?: return null
        return get(id)
    }

    fun AbstractFungusItem.build(amount: Int = 1): ItemStack = ItemStack.of(material, amount).apply {
        editMeta { meta ->
            meta.customName(name)
            meta.lore()

            meta.persistentDataContainer.apply {
                set(ITEM_ID_KEY, PersistentDataType.STRING, id)
                if (this is IsUnique) {
                    set(UUID_KEY, PersistentDataType.STRING, UUID.randomUUID().toString())
                    set(TIMESTAMP_KEY, PersistentDataType.LONG, System.currentTimeMillis())
                }
            }
        }
    }

    val ITEM_ID_KEY = NamespacedKey.minecraft("item_id")
    val UUID_KEY = NamespacedKey.minecraft("uuid")
    val TIMESTAMP_KEY = NamespacedKey.minecraft("timestamp")
}
