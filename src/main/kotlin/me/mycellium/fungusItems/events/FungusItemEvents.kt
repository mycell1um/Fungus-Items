package me.mycellium.fungusItems.events

import me.mycellium.fungusItems.items.AbstractFungusItem
import me.mycellium.fungusItems.items.ItemManager
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.event.block.BlockPlaceEvent
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.entity.EntityPickupItemEvent
import org.bukkit.event.player.PlayerDropItemEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.ItemStack

class FungusItemEvents : Listener {
    private fun withItem(stack: ItemStack, action: AbstractFungusItem.() -> Unit) {
        val item = ItemManager.find(stack) ?: return
        action(item)
    }

    @EventHandler
    fun onInteract(event: PlayerInteractEvent) {
        withItem(event.item ?: return) {

        }

        withItem(event.item ?: return) {
            item.onInteract(event.player, stack, event)
        }
    }

    @EventHandler
    fun onAttack(event: EntityDamageByEntityEvent) {
        val player = event.damager as? Player
        if (player != null) {
            withItem(player.inventory.itemInMainHand) { item, stack -> item.onAttack(player, stack, event) }
        }
    }

    @EventHandler
    fun onKill(event: EntityDeathEvent) {
        val player = event.damageSource as? Player ?: return
        if (player != null) {
            withItem(player.inventory.itemInMainHand) { item, stack -> item.onAttack(player, stack, event) }
        }
    }

    @EventHandler
    fun onAttacked(event: EntityDamageEvent) {
        val player = event.entity as? Player
        if (player != null) {
            withItem(player.inventory.itemInMainHand) { item, stack -> item.onAttacked(player, stack, event) }
            withItem(player.inventory.itemInOffHand) { item, stack -> item.onAttacked(player, stack, event) }
            player.inventory.armorContents.filterNotNull().forEach { armor ->
                withItem(armor) { item, stack -> item.onAttacked(player, stack, event) }
            }
        }
    }

    @EventHandler
    fun onPlace(event: BlockPlaceEvent) =
        withItem(event.itemInHand) { item, stack -> item.onPlace(event.player, stack, event) }

    @EventHandler
    fun onBreak(event: BlockBreakEvent) =
        withItem(event.player.inventory.itemInMainHand) { item, stack -> item.onBreak(event.player, stack, event) }

    @EventHandler
    fun onDrop(event: PlayerDropItemEvent) =
        withItem(event.itemDrop.itemStack) { item, stack -> item.onDrop(event.player, stack, event) }

    @EventHandler
    fun onPickup(event: EntityPickupItemEvent) {
        val player = event.entity as? Player ?: return
        withItem(event.item.itemStack) { item, stack -> item.onPickup(player, stack, event) }
    }
}