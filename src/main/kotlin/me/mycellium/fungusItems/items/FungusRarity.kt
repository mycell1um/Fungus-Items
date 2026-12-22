package me.mycellium.fungusItems.items

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextColor
import org.bukkit.Color

enum class FungusRarity(val color: TextColor) {
    UNKNOWN(NamedTextColor.DARK_GRAY),
    COMMON(NamedTextColor.WHITE),
    UNCOMMON(NamedTextColor.GREEN),
    RARE(NamedTextColor.BLUE),
    EPIC(NamedTextColor.DARK_PURPLE),
    LEGENDARY(NamedTextColor.GOLD);

    companion object {
        fun FungusRarity.toComponent(): Component = Component.text(name).color(color)
    }
}