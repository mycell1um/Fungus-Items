package me.mycellium.fungusItems.items

import me.mycellium.fungusItems.items.data.ItemContext
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.event.block.BlockPlaceEvent
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.entity.EntityPickupItemEvent
import org.bukkit.event.player.PlayerDropItemEvent
import org.bukkit.event.player.PlayerInteractEvent

abstract class AbstractFungusItem(
    val id: String,
    val material: Material,
    val name: Component,
    val type: FungusType,
    val rarity: FungusRarity,
) {
    open fun onInteract(ctx: ItemContext, player: Player, event: PlayerInteractEvent) { event.isCancelled = true }
    open fun onAttack(ctx: ItemContext, player: Player, event: EntityDamageByEntityEvent) {}
    open fun onAttacked(ctx: ItemContext, player: Player, event: EntityDamageEvent) {}
    open fun onPlace(ctx: ItemContext, player: Player, event: BlockPlaceEvent) { event.isCancelled = true }
    open fun onBreak(ctx: ItemContext, player: Player, event: BlockBreakEvent) {}
    open fun onDrop(ctx: ItemContext, player: Player, event: PlayerDropItemEvent) {}
    open fun onPickup(ctx: ItemContext, player: Player, event: EntityPickupItemEvent) {}
}
