package components.arrayComponentes.list;

import easy.Producto;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;

public class TabletListshow extends Listshow {
    public TabletListshow(List<Producto> items) {
        super();
        this.items = items;
    }

    @Override
    public void render() {
        VBox container = new VBox(12);
        container.setPadding(new Insets(24));
        container.setStyle("-fx-background-color: #ffffff;");

        if (items == null || items.isEmpty()) {
            Label empty = new Label("No hay productos");
            empty.setStyle("-fx-font-size: 18px; -fx-text-fill: #666;");
            container.getChildren().add(empty);
        } else {
            for (Producto item : items) {
                HBox row = new HBox(16);
                Label name = new Label(item.getNombre());
                name.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #222;");
                Label secondary = new Label();
                secondary.setStyle("-fx-font-size: 14px; -fx-text-fill: #444;");
                row.getChildren().addAll(name, secondary);
                container.getChildren().add(row);
            }
        }
        this.root = container;
        System.out.println("Rendering tablet list");
    }
}
