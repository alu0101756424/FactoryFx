package components.arrayComponentes.gridpanel;

import easy.Producto;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.util.List;

public class DesktopGridPane extends GridPane {
    public DesktopGridPane(List<Producto> items) {
        super();
        this.items = items;
    }

    @Override
    public void render() {
        if (!(root instanceof javafx.scene.layout.GridPane)) {
            root = new javafx.scene.layout.GridPane();
        }
        javafx.scene.layout.GridPane grid = (javafx.scene.layout.GridPane) root;
        grid.getChildren().clear();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setPadding(new Insets(16));
        grid.setStyle("-fx-background-color: #fafafa;");

        if (items == null || items.isEmpty()) {
            Label empty = new Label("No hay platos disponibles");
            empty.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            VBox wrapper = new VBox(empty);
            wrapper.setAlignment(Pos.CENTER);
            wrapper.setPadding(new Insets(24));
            // ocupar al menos 3 columnas
            int columns = 3;
            grid.add(wrapper, 0, 0, columns, 1);
            return;
        }

        int columns = 6; // al menos 3 columnas
        for (int i = 0; i < items.size(); i++) {
            Producto item = items.get(i);

            ImageView imageView = null;
            String imgUrl = item.getImagen();
            if (imgUrl != null && !imgUrl.trim().isEmpty()) {
                try {
                    Image img = new Image(imgUrl, true);
                    imageView = new ImageView(img);
                    imageView.setFitWidth(220);
                    imageView.setFitHeight(140);
                    imageView.setPreserveRatio(true);
                    imageView.setSmooth(true);
                } catch (Exception e) {
                    System.err.println("No se pudo cargar la imagen: " + imgUrl);
                }
            }

            Label name = new Label(item.getNombre());
            name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #222;");

            Label secondary = new Label(item.toString());
            secondary.setStyle("-fx-font-size: 12px; -fx-text-fill: #444;");

            VBox card = (imageView != null) ? new VBox(8, imageView, name, secondary) : new VBox(6, name, secondary);
            card.setPadding(new Insets(10));
            card.setStyle(
                    "-fx-background-color: #ffffff; " +
                            "-fx-border-color: #e6e6e6; " +
                            "-fx-border-radius: 6; " +
                            "-fx-background-radius: 6;"
            );

            int col = i % columns;
            int row = i / columns;
            grid.add(card, col, row);

            System.out.println("Rendering desktop grid pane");
        }
    }
}
