package components.arrayComponentes.customgrid;

import components.productCard.ProductCard;
import easy.Producto;
import javafx.geometry.Insets;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

import java.util.List;

public class DesktopCustomGrid extends CustomGrid {

    private static final int NUM_COLS_NORMAL = 6;

    private static final int FEATURED_COL_SPAN = 2;
    private static final int FEATURED_ROW_SPAN = 2;

    public DesktopCustomGrid(List<Producto> items, List<Boolean> featuredStates) {
        super(items, featuredStates);
    }


    @Override
    protected Pane createMainContainer() {
        GridPane gridPane = new GridPane();
        gridPane.setHgap(16);
        gridPane.setVgap(16);
        gridPane.setPadding(new Insets(20));
        for (int i = 0; i < NUM_COLS_NORMAL; i++) {
            ColumnConstraints colConst = new ColumnConstraints();
            colConst.setPercentWidth(100.0 / NUM_COLS_NORMAL);
            gridPane.getColumnConstraints().add(colConst);
        }
        return gridPane;
    }

    @Override
    protected void buildLayout(Pane mainContainer) {
        GridPane gridPane = (GridPane) mainContainer;

        boolean[][] cellOccupied = new boolean[100][NUM_COLS_NORMAL];
        int i = 0;
        int row = 0;
        int col = 0;

        while (i < items.size()) {

            while (cellOccupied[row][col]) {
                col++;
                if (col >= NUM_COLS_NORMAL) {
                    col = 0;
                    row++;
                }
            }

            Producto currentProduct = items.get(i);
            boolean isFeatured = featuredStates.get(i);

            int colSpan = isFeatured ? FEATURED_COL_SPAN : 1;
            int rowSpan = isFeatured ? FEATURED_ROW_SPAN : 1;

            if (isFeatured && (col + colSpan > NUM_COLS_NORMAL)) {
                col = 0;
                row++;
                continue;
            }

            ProductCard cardComponent = new ProductCard(currentProduct, isFeatured);
            gridPane.add(cardComponent.getRoot(), col, row, colSpan, rowSpan);

            GridPane.setFillHeight(cardComponent.getRoot(), true);
            GridPane.setFillWidth(cardComponent.getRoot(), true);

            for (int r = 0; r < rowSpan; r++) {
                for (int c = 0; c < colSpan; c++) {
                    if (row + r < 100 && col + c < NUM_COLS_NORMAL) {
                        cellOccupied[row + r][col + c] = true;
                    }
                }
            }

            i++;
        }
    }
}