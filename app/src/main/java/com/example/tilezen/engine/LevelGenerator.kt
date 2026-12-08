package com.example.tilezen.engine

import com.example.tilezen.model.Tile
import com.example.tilezen.model.TileType
import kotlin.math.abs

object LevelGenerator {
    fun generateLevel(level: Int): List<Tile> {
        val pairCount = (8 + (level - 1) * 2).coerceAtMost(24)
        val availableTypes = TileType.entries.take((4 + level / 2).coerceAtMost(TileType.entries.size))
        val slots = buildLayeredSlots(pairCount * 2)

        val tilePool = mutableListOf<TileType>()
        repeat(pairCount) { i ->
            val type = availableTypes[i % availableTypes.size]
            tilePool.add(type)
            tilePool.add(type)
        }
        tilePool.shuffle()

        val rawTiles = slots.mapIndexed { idx, (layer, gx, gy) ->
            Tile(id = idx + 1, type = tilePool[idx], layer = layer, gridX = gx, gridY = gy)
        }
        return recomputeBlockedState(rawTiles)
    }

    private fun buildLayeredSlots(total: Int): List<Triple<Int, Float, Float>> {
        val coords = mutableListOf<Triple<Int, Float, Float>>()
        var layer = 0
        while (coords.size < total) {
            val offset = if (layer % 2 == 1) 0.5f else 0f
            val maxCols = if (layer % 2 == 1) 4 else 5
            val maxRows = if (layer % 2 == 1) 5 else 6
            for (r in 0 until maxRows) {
                for (c in 0 until maxCols) {
                    if (coords.size < total) {
                        coords.add(Triple(layer, c + offset, r + offset))
                    }
                }
            }
            layer++
        }
        return coords
    }

    fun recomputeBlockedState(tiles: List<Tile>): List<Tile> {
        return tiles.map { tile ->
            val blocked = tiles.any { other ->
                other.layer > tile.layer &&
                    abs(other.gridX - tile.gridX) < 0.85f &&
                    abs(other.gridY - tile.gridY) < 0.85f
            }
            tile.copy(isBlocked = blocked)
        }
    }
}
