package board

import board.Direction.*

fun createSquareBoard(width: Int): SquareBoard = SquareBoardImpl(width)
fun <T> createGameBoard(width: Int): GameBoard<T> = GameBoardImpl(width)


class GameBoardImpl<T>(override val width: Int) : GameBoard<T>, SquareBoard by SquareBoardImpl(width) {

    private val cellMap: MutableMap<Cell, T?> = getAllCells().associateWith { null }.toMutableMap()

    override fun get(cell: Cell): T? {
        return cellMap[cell]
    }

    override fun set(cell: Cell, value: T?) {
        cellMap[cell] = value
    }

    override fun filter(predicate: (T?) -> Boolean): Collection<Cell> {
        return cellMap.filterValues(predicate).keys
    }

    override fun find(predicate: (T?) -> Boolean): Cell? {
        return cellMap.entries.firstOrNull { predicate(it.value) }?.key
    }

    override fun any(predicate: (T?) -> Boolean): Boolean {
        return cellMap.values.any(predicate)
    }

    override fun all(predicate: (T?) -> Boolean): Boolean {
        return cellMap.values.all(predicate)
    }

}

class SquareBoardImpl(override val width: Int) : SquareBoard {

    private val cells = (1..width).flatMap { i ->
        (1..width).map { j ->
            Cell(i, j)
        }
    }

    override fun getAllCells(): Collection<Cell> {
        return cells
    }

    override fun getRow(i: Int, jRange: IntProgression): List<Cell> {
        val filteredCells = cells.filter { cell -> cell.i == i && cell.j in jRange }
        return if (jRange.first > jRange.last) filteredCells.reversed()
        else filteredCells
    }

    override fun getColumn(iRange: IntProgression, j: Int): List<Cell> {
        val filteredCells = cells.filter { cell -> cell.j == j && cell.i in iRange }
        return if (iRange.first > iRange.last) filteredCells.reversed()
        else filteredCells
    }

    override fun getCell(i: Int, j: Int): Cell {
        return cells.first { it -> it.i == i && it.j == j }
    }

    override fun getCellOrNull(i: Int, j: Int): Cell? {
        return cells.firstOrNull { it -> it.i == i && it.j == j }
    }

    override fun Cell.getNeighbour(direction: Direction): Cell? {
        return when(direction) {
            UP -> getCellOrNull(i - 1, j)
            DOWN -> getCellOrNull(i + 1, j)
            RIGHT -> getCellOrNull(i, j + 1)
            LEFT -> getCellOrNull(i, j - 1)
        }
    }
}

