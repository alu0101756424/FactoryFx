package components.list;

import javafx.scene.layout.VBox;

import javafx.scene.control.Label;

public class MobileList extends List{
    @Override
    public void render() {
        VBox container = new VBox(10);
        container.setStyle("-fx-padding: 20; -fx-background-color: #f4f4f4;");
        for (List item : items) {
            Label label = new Label(item.toString());
            label.setStyle("-fx-font-size: 18px; -fx-text-fill: #333;");
            container.getChildren().add(label);
        }
        this.root = container;
        System.out.println("Rendering mobile list");
    }
}
