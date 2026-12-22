package me.mycellium.fungusItems.items.components

import me.mycellium.fungusItems.items.data.ItemContext

interface HasData {
    val ctx: ItemContext

    fun registerData()
}