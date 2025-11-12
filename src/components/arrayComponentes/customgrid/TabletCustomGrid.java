package components.arrayComponentes.customgrid;

import components.productCard.ProductCard;
import easy.Producto;
import javafx.geometry.Insets;
import javafx.scene.layout.*;

import java.util.List;

public class TabletCustomGrid extends CustomGrid {

    // --- Constantes de Layout (Específicas de Tablet) ---
    private static final int NUM_COLS_NORMAL = 3;
    private static final int NUM_ROWS_IN_SPAN = 2; // Cuántas filas ocupa el destacado

    // private static final int FEATURED_ITEM_INDEX = 3; // <-- ¡Eliminado!

    public TabletCustomGrid(List<Producto> items, List<Boolean> featuredStates) {
        super(items, featuredStates);
    }

    /**
     * Implementación 1: Definir el contenedor principal.
     */
    @Override
    protected Pane createMainContainer() {
        // El contenedor principal es un VBox que apilará las filas
        VBox mainVBox = new VBox();
        mainVBox.setSpacing(16);
        mainVBox.setPadding(new Insets(20));
        return mainVBox;
    }

    /**
     * Implementación 2: Definir la lógica de layout.
     */
    @Override
    protected void buildLayout(Pane mainContainer) {
        VBox mainVBox = (VBox) mainContainer;

        int i = 0;
        // 'items' y 'featuredStates' vienen de las clases base
        while (i < items.size()) {

            boolean isFeatured = featuredStates.get(i);
            Producto currentProduct = items.get(i);

            if (isFeatured) {
                HBox featuredRow = new HBox(16);

                ProductCard featuredCard = new ProductCard(currentProduct, true);
                featuredCard.getRoot().prefWidthProperty().bind(mainVBox.widthProperty().multiply(0.66));
                featuredRow.getChildren().add(featuredCard.getRoot());
                i++;

                VBox sideVBox = new VBox(16);
                HBox.setHgrow(sideVBox, Priority.ALWAYS);

                for (int j = 0; j < NUM_ROWS_IN_SPAN && i < items.size(); j++) {

                    if (featuredStates.get(i)) {
                        break;
                    }

                    ProductCard sideCard = new ProductCard(items.get(i), false);
                    sideVBox.getChildren().add(sideCard.getRoot());
                    i++;
                }
                featuredRow.getChildren().add(sideVBox);
                mainVBox.getChildren().add(featuredRow);

            } else {
                GridPane normalRow = new GridPane();
                normalRow.setHgap(16);
                normalRow.setVgap(16);

                for (int col = 0; col < NUM_COLS_NORMAL; col++) {
                    ColumnConstraints colConst = new ColumnConstraints();
                    colConst.setPercentWidth(100.0 / NUM_COLS_NORMAL);
                    normalRow.getColumnConstraints().add(colConst);

                    if (i >= items.size()) {
                        break;
                    }

                    // Comprobar si el item actual es destacado
                    if (featuredStates.get(i)) {
                        break;
                    }

                    ProductCard card = new ProductCard(items.get(i), false);
                    normalRow.add(card.getRoot(), col, 0); // Añadir a la fila 0
                    GridPane.setFillWidth(card.getRoot(), true);
                    i++;
                }
                mainVBox.getChildren().add(normalRow);
            }
        }
    }
}