package components.arrayComponentes.customgrid;

import components.arrayComponentes.UiComponentArray;
import easy.Producto;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;


public abstract class CustomGrid extends UiComponentArray {

    protected static final String STYLE_GRID_BACKGROUND = "-fx-background-color: #f4f4f8;";

    protected List<Boolean> featuredStates;

    public CustomGrid(List<Producto> items, List<Boolean> featuredStates) {
        super(items);

        if (items == null && featuredStates == null) {
            this.featuredStates = new ArrayList<>();
        } else if (items == null || featuredStates == null) {
            throw new IllegalArgumentException("items y featuredStates no pueden ser nulos de forma independiente.");
        } else if (items.size() != featuredStates.size()) {
            throw new IllegalArgumentException(
                    "Error de Listas Paralelas: La lista de productos (" + items.size() +
                            ") y la lista de estados (" + featuredStates.size() + ") deben tener el mismo tamaño."
            );
        } else {
            this.featuredStates = featuredStates;
        }
    }


    @Override
    public final void render() {
        Pane mainContainer = createMainContainer();
        mainContainer.setStyle(STYLE_GRID_BACKGROUND);

        ScrollPane scrollPane = new ScrollPane(mainContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        StackPane rootPane = new StackPane(scrollPane);
        scrollPane.prefWidthProperty().bind(rootPane.widthProperty());
        scrollPane.prefHeightProperty().bind(rootPane.heightProperty());

        this.root = rootPane;

        if (items == null || items.isEmpty()) {
            renderEmptyGrid(mainContainer); // Método helper común
            return;
        }

        buildLayout(mainContainer);
    }

    protected abstract Pane createMainContainer();

    protected abstract void buildLayout(Pane mainContainer);



    protected void renderEmptyGrid(Pane mainContainer) {
        Label empty = new Label("No hay productos disponibles");
        empty.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
        VBox wrapper = new VBox(empty);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setPadding(new Insets(24));
        mainContainer.getChildren().add(wrapper);
    }
}