package components.list;

import easy.Producto;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.List;

public class DesktopListshow extends Listshow {
    public DesktopListshow(List<Producto> items) {
        super();
        this.items = items;
    }

    @Override
    public void render() {
        VBox container = new VBox(12);
        container.setPadding(new Insets(24));
        container.setStyle("-fx-background-color: #fafafa;");

        if (items == null || items.isEmpty()) {
            Label empty = new Label("No hay productos");
            empty.setStyle("-fx-font-size: 18px; -fx-text-fill: #666;");
            VBox wrapper = new VBox(empty);
            wrapper.setPadding(new Insets(16));
            this.root = wrapper;
            System.out.println("Rendering desktop list (empty)");
            return;
        }

        for (Producto item : items) {
            HBox row = new HBox(12);
            row.setPadding(new Insets(8));
            row.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e6e6e6; -fx-border-radius: 4; -fx-background-radius: 4;");

            // Imagen (si existe URL válida en getImagen)
            ImageView imageView = null;
            String imgUrl = item.getImagen();
            if (imgUrl != null && !imgUrl.trim().isEmpty()) {
                try {
                    Image img = new Image(imgUrl, true);
                    imageView = new ImageView(img);
                    imageView.setFitWidth(100);
                    imageView.setFitHeight(75);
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

            VBox texts = new VBox(4, name, secondary);
            HBox.setHgrow(texts, Priority.ALWAYS);

            if (imageView != null) {
                row.getChildren().addAll(imageView, texts);
            } else {
                row.getChildren().add(texts);
            }

            container.getChildren().add(row);
        }

        this.root = container;
        System.out.println("Rendering desktop list");
    }
}
