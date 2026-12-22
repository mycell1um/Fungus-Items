package me.mycellium.fungusItems.commands

import com.mojang.brigadier.arguments.IntegerArgumentType
import com.mojang.brigadier.arguments.StringArgumentType
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.tree.LiteralCommandNode
import io.papermc.paper.command.brigadier.CommandSourceStack
import io.papermc.paper.command.brigadier.Commands
import io.papermc.paper.command.brigadier.Commands.argument
import me.mycellium.fungusItems.items.ItemManager
import me.mycellium.fungusItems.items.ItemManager.build
import org.bukkit.entity.Player

object FungusItemCommand {
    fun root(): LiteralCommandNode<CommandSourceStack> {
        return Commands.literal("item")
            .then(
                argument("item", StringArgumentType.word())
                    .then(
                        argument("amount", IntegerArgumentType.integer(1))
                            .executes { context ->
                                val player = context.source.executor as? Player

                                if (player == null) {
                                    context.source.sender.sendMessage("This command can only be executed by a player.")
                                    return@executes 0
                                }

                                val item = ItemManager.get(StringArgumentType.getString(context, "item")) ?: return@executes 0
                                val amount = IntegerArgumentType.getInteger(context, "amount")

                                player.inventory.addItem(item.build(amount))
                                1
                            }
                    )
            )
            .build()
    }
}