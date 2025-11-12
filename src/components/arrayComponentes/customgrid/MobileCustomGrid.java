package components.arrayComponentes.customgrid;

import components.productCard.ProductCard;
import easy.Producto;
import javafx.geometry.Insets;
import javafx.scene.layout.*;

import java.util.List;

public class MobileCustomGrid extends CustomGrid {


    public MobileCustomGrid(List<Producto> items, List<Boolean> featuredStates) {
        super(items , featuredStates);
    }

    @Override
    protected Pane createMainContainer() {
        VBox mainVBox = new VBox();
        mainVBox.setSpacing(16);
        mainVBox.setPadding(new Insets(20));
        return mainVBox;
    }

    @Override
    protected void buildLayout(Pane mainContainer) {
        VBox mainVBox = (VBox) mainContainer;

        int i = 0;
        // 'items' y 'featuredStates' vienen de las clases base
        while (i < items.size()) {

            boolean isFeatured = featuredStates.get(i);
            Producto currentProduct = items.get(i);

            if (isFeatured) {
                ProductCard cardComponent = new ProductCard(currentProduct, true);
                mainVBox.getChildren().add(cardComponent.getRoot());
                i++;
            } else {
                HBox row = new HBox(16);

                ProductCard card1 = new ProductCard(currentProduct, false);
                HBox.setHgrow(card1.getRoot(), Priority.ALWAYS);
                row.getChildren().add(card1.getRoot());
                i++;

                if (i < items.size()) {

                    if (featuredStates.get(i)) {
                        // El siguiente item ES destacado, así que no lo añadimos.
                        // Añadimos un spacer y dejamos que el bucle lo pille
                        // como destacado en la siguiente iteración.
                        Region spacer = new Region();
                        HBox.setHgrow(spacer, Priority.ALWAYS);
                        row.getChildren().add(spacer);

                    } else {
                        ProductCard card2 = new ProductCard(items.get(i), false);
                        HBox.setHgrow(card2.getRoot(), Priority.ALWAYS);
                        row.getChildren().add(card2.getRoot());
                        i++; // Consume el segundo item
                    }

                } else {
                    Region spacer = new Region();
                    HBox.setHgrow(spacer, Priority.ALWAYS);
                    row.getChildren().add(spacer);
                }

                mainVBox.getChildren().add(row);
            }
        }
    }
}