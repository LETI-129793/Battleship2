package battleship;

/**
 * Opções de visualização do tabuleiro.
 *
 * @param showShots  se verdadeiro, mostra os tiros e o respetivo resultado
 * @param showLegend se verdadeiro, mostra a legenda dos símbolos usados
 */
public record BoardView(boolean showShots, boolean showLegend) {
}
