package me.mycellium.fungusItems

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents
import me.mycellium.fungusItems.commands.FungusItemCommand
import me.mycellium.fungusItems.events.FungusItemEvents
import me.mycellium.fungusItems.items.ItemManager
import me.mycellium.fungusItems.local.TestItem
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.plugin.java.JavaPlugin
import java.awt.event.ItemListener

object FungusItems : JavaPlugin() {
    override fun onEnable() {
        logger.info("Registering items")

        lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS) { event ->
            event.registrar().register(FungusItemCommand.root())
        }

        ItemManager.register(TestItem)
        server.pluginManager.registerEvents(FungusItemEvents(), this)
        server.pluginManager.registerEvents(TestListener(), this)
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}

class TestListener : Listener {
    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        val player = event.player
        player.sendMessage(Component.text("You are now registered!", NamedTextColor.GREEN))
    }
}
