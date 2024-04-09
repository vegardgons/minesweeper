package no.uib.inf101.grid;

/**
 * A GridCell contains a CellPosition and an E.
 *
 * @param cellPosition  the position of the cell
 * @param value         the value of the cell
 */
public record GridCell<E>(CellPosition pos, E value) {}

