package components.productCard;

import components.UiComponent;
import components.arrayComponentes.UiComponentArray; // Importa la nueva clase base
import easy.Producto;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;

/**
 * Componente ProductCard que encapsula la lógica y la vista de una tarjeta de producto.
 * Extiende UiComponent, por lo que "posee" una vista (un VBox) en lugar de "ser" una.
 */
public class ProductCard extends UiComponent{

    // --- Estilos CSS (Siguen perteneciendo a la tarjeta) ---
    // (Estos deberían moverse a un archivo .css externo para una implementación ideal)
    private static final String STYLE_CARD_BASE =
            "-fx-background-color: #ffffff; " +
                    "-fx-border-color: #e0e0e0; " +
                    "-fx-border-width: 1px; " +
                    "-fx-border-radius: 8px; " +
                    "-fx-background-radius: 8px; " +
                    "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 8, 0.1, 0, 2);";

    private static final String STYLE_CARD_HOVER =
            "-fx-background-color: #ffffff; " +
                    "-fx-border-color: #c0c0c0; " +
                    "-fx-border-width: 1px; " +
                    "-fx-border-radius: 8px; " +
                    "-fx-background-radius: 8px; " +
                    "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.10), 12, 0.2, 0, 4);";

    private static final String STYLE_CARD_TITLE = "-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #222;";
    private static final String STYLE_CARD_SECONDARY = "-fx-font-size: 13px; -fx-text-fill: #555;";
    private static final String STYLE_CARD_PRICE = "-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #006080;";

    // --- Estado Interno ---
    private final Producto item;
    private final boolean isFeatured;

    public ProductCard(Producto item, boolean isFeatured) {
        super();
        this.item = item;
        this.isFeatured = isFeatured;

        // 1. Crear el nodo de la vista (el VBox)
        VBox cardView = new VBox();

        // 2. Poblarlo con la lógica de construcción
        buildCardUI(cardView);

        // 3. Asignar el VBox poblado al campo 'root' de la clase base
        this.root = cardView; // <--- ¡ESTA ES LA CORRECCIÓN!
    }

    /**
     * Rellena el VBox raíz con todos los elementos de la tarjeta.
     * @param cardView El VBox que actúa como raíz de esta tarjeta.
     */
    private void buildCardUI(VBox cardView) {
        Node imageNode = createCardImage();

        Label name = new Label(item.getNombre());
        name.setStyle(STYLE_CARD_TITLE);

        Label secondary = new Label();
        secondary.setStyle(STYLE_CARD_SECONDARY);
        secondary.setWrapText(true);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label price = new Label();
        price.setStyle(STYLE_CARD_PRICE);

        // Aplicar todos los elementos y estilos al VBox 'cardView'
        cardView.getChildren().addAll(imageNode, name, secondary, spacer, price);
        cardView.setSpacing(4);
        cardView.setPadding(new Insets(0, 0, 10, 0));
        cardView.setStyle(STYLE_CARD_BASE);
        cardView.setMinHeight(150);

        // Lógica de Hover y Clic
        cardView.setOnMouseEntered(e -> cardView.setStyle(STYLE_CARD_HOVER));
        cardView.setOnMouseExited(e -> cardView.setStyle(STYLE_CARD_BASE));
        cardView.setCursor(Cursor.HAND);
    }

    /**
     * Crea el nodo de la imagen (o placeholder).
     * Ya no necesita los parámetros, puede usar los campos de la clase.
     */
    private Node createCardImage() {
        StackPane imageContainer = new StackPane();
        imageContainer.setPrefHeight(isFeatured ? 200 : 120);
        imageContainer.setStyle("-fx-background-radius: 8 8 0 0; -fx-background-color: #eee;");

        Rectangle clipRect = new Rectangle();
        clipRect.widthProperty().bind(imageContainer.widthProperty());
        clipRect.heightProperty().bind(imageContainer.heightProperty());
        clipRect.setArcWidth(15);
        clipRect.setArcHeight(15);
        imageContainer.setClip(clipRect);

        String imgUrl = item.getImagen();
        if (imgUrl != null && !imgUrl.trim().isEmpty()) {
            try {
                Image img = new Image(imgUrl, true);
                if (img.isError()) throw new Exception("Error al cargar imagen");

                ImageView imageView = new ImageView(img);
                imageView.setPreserveRatio(true);
                imageView.setSmooth(true);
                imageView.fitWidthProperty().bind(imageContainer.widthProperty());

                imageContainer.getChildren().add(imageView);
                return imageContainer;
            } catch (Exception e) {
                // Sigue para mostrar el placeholder
            }
        }

        Label placeholderIcon = new Label("?");
        placeholderIcon.setStyle("-fx-font-size: 28px; -fx-text-fill: #aaaaaa; -fx-font-weight: bold;");
        imageContainer.getChildren().add(placeholderIcon);
        return imageContainer;
    }
}