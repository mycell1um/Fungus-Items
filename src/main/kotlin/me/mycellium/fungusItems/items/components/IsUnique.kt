package me.mycellium.fungusItems.items.components

import java.util.UUID

interface IsUnique {

    fun getUUID(): UUID = UUID.randomUUID()

    fun getTimestamp(): Long = System.currentTimeMillis()
}