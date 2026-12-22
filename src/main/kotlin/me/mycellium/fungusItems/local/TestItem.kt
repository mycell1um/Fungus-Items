package me.mycellium.fungusItems.local

import me.mycellium.fungusItems.items.AbstractFungusItem
import me.mycellium.fungusItems.items.FungusRarity
import me.mycellium.fungusItems.items.FungusType
import me.mycellium.fungusItems.items.components.HasData
import me.mycellium.fungusItems.items.data.ItemDataDelegate
import me.mycellium.fungusItems.items.components.IsUnique
import me.mycellium.fungusItems.items.data.ItemContext
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.persistence.PersistentDataType


class TestItem : AbstractFungusItem(
    id = "test_item",
    material = Material.COOKED_BEEF,
    name = Component.text("Test Item"),
    type = FungusType.MATERIAL,
    rarity = FungusRarity.LEGENDARY
), IsUnique, HasData {

    var kills by ItemDataDelegate(PersistentDataType.INTEGER, 0)

    override fun getLore(): List<Component> {
        return listOf(
            Component.text("This is a test item!", NamedTextColor.DARK_GRAY),
            Component.text("This is not Cooked Beef.", NamedTextColor.DARK_GRAY),
            Component.empty(),
            Component.text("Kills: ", NamedTextColor.GRAY).append(Component.text(kills, NamedTextColor.RED)),
        )
    }

    override fun onAttack(ctx: ItemContext, player: Player, event: EntityDamageByEntityEvent) {
        kills++
    }
}