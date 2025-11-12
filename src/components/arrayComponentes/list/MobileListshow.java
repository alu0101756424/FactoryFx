package components.arrayComponentes.list;

import easy.Producto;
import javafx.scene.layout.VBox;

import javafx.scene.control.Label;

import java.util.List;

public class MobileListshow extends Listshow {
    public MobileListshow(List<Producto> items) {
        this.items = items;
    }
    @Override
    public void render() {
        VBox container = new VBox(10);
        container.setStyle("-fx-padding: 20; -fx-background-color: #f4f4f4;");
        for (Producto item : items) {
            Label label = new Label(item.getNombre());
            label.setStyle("-fx-font-size: 18px; -fx-text-fill: #333;");
            container.getChildren().add(label);
        }
        this.root = container;
        System.out.println("Rendering mobile list");
    }
}
