package components.arrayComponentes.gridpanel;

import easy.Producto;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.util.List;

public class MobileGridPane extends GridPane {
    public MobileGridPane(List<Producto> items) {
        super();
        this.items = items;
    }

    @Override
    public void render() {
        if (!(root instanceof VBox)) {
            this.root = new VBox();
        }
        VBox container = (VBox) this.root;
        container.getChildren().clear();
        container.setSpacing(12);
        container.setPadding(new Insets(16));
        container.setStyle("-fx-background-color: #fafafa;");

        if (items == null || items.isEmpty()) {
            Label empty = new Label("No hay platos disponibles");
            empty.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            VBox wrapper = new VBox(empty);
            wrapper.setAlignment(Pos.CENTER);
            wrapper.setPadding(new Insets(24));
            container.getChildren().add(wrapper);
            System.out.println("Rendering mobile grid (empty)");
            return;
        }

        for (Producto item : items) {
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

            Label secondary = new Label();
            secondary.setStyle("-fx-font-size: 12px; -fx-text-fill: #444;");

            VBox card = (imageView != null) ? new VBox(8, imageView, name, secondary) : new VBox(6, name, secondary);
            card.setPadding(new Insets(10));
            card.setStyle(
                    "-fx-background-color: #ffffff; " +
                            "-fx-border-color: #e6e6e6; " +
                            "-fx-border-radius: 6; " +
                            "-fx-background-radius: 6;"
            );

            container.getChildren().add(card);
        }

        System.out.println("Rendering mobile grid pane");
    }
}
