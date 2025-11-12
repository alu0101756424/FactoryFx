package components.arrayComponentes.customgrid;

import easy.Producto;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;

import java.util.List;

/**
 * Un CustomGrid refactorizado usando el enfoque "VBox de HBoxes".
 *
 * Esta versión implementa la lógica de layout exacta:
 * - Filas de 2 (HBox) para ítems normales.
 * - Una fila de 1 (VBox) para el ítem destacado.
 * - Rellena con un spacer si una fila de 2 queda incompleta (para
 * que el ítem solo ocupe 50% y no se "destaque").
 */
public class MobileCustomGrid extends CustomGrid {

    // --- Estilos CSS Centralizados ---
    private static final String STYLE_GRID_BACKGROUND = "-fx-background-color: #f4f4f8;";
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


    public MobileCustomGrid(List<Producto> items) {
        super();
        this.items = items;
    }

    @Override
    public void render() {
        int featuredIndex = 3; // El TERCER ítem

        // --- 1. Configuración del Contenedor Principal (Sin cambios) ---
        VBox mainVBox;
        ScrollPane scrollPane;
        if (this.root == null) {
            this.root = new StackPane();
        }
        if (this.root.getChildren().size() == 1 && this.root.getChildren().get(0) instanceof ScrollPane) {
            scrollPane = (ScrollPane) this.root.getChildren().get(0);
            mainVBox = (VBox) scrollPane.getContent();
        } else {
            this.root.getChildren().clear();
            mainVBox = new VBox();
            mainVBox.setSpacing(16);
            mainVBox.setPadding(new Insets(20));
            mainVBox.setStyle(STYLE_GRID_BACKGROUND);
            scrollPane = new ScrollPane(mainVBox);
            scrollPane.setFitToWidth(true);
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
            scrollPane.prefWidthProperty().bind(this.root.widthProperty());
            scrollPane.prefHeightProperty().bind(this.root.heightProperty());
            this.root.getChildren().add(scrollPane);
        }

        // --- 2. Limpieza y Manejo de Grid Vacío (Sin cambios) ---
        mainVBox.getChildren().clear();
        if (items == null || items.isEmpty()) {
            Label empty = new Label("No hay platos disponibles");
            empty.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            VBox wrapper = new VBox(empty);
            wrapper.setAlignment(Pos.CENTER);
            wrapper.setPadding(new Insets(24));
            mainVBox.getChildren().add(wrapper);
            return;
        }

        // --- 3. Lógica de Renderizado (con Spacer Vinculado) ---
        int i = 0;
        while (i < items.size()) {

            // CASO A: El ítem actual es el destacado
            if (i == featuredIndex) {
                VBox featuredCard = createCard(items.get(i), true);
                mainVBox.getChildren().add(featuredCard);
                i++; // Consumimos 1 (el destacado)

                // CASO B: El ítem actual NO es destacado
            } else {

                // Miramos si podemos hacer una fila de 2
                if ((i + 1) < items.size() && (i + 1) != featuredIndex) {

                    // SÍ: Creamos una fila de 2
                    HBox rowHBox = new HBox(16);
                    rowHBox.setAlignment(Pos.TOP_LEFT);

                    VBox card1 = createCard(items.get(i), false);
                    HBox.setHgrow(card1, Priority.ALWAYS);
                    card1.setMaxWidth(Double.MAX_VALUE);

                    VBox card2 = createCard(items.get(i + 1), false);
                    HBox.setHgrow(card2, Priority.ALWAYS);
                    card2.setMaxWidth(Double.MAX_VALUE);

                    rowHBox.getChildren().addAll(card1, card2);
                    mainVBox.getChildren().add(rowHBox);

                    i += 2; // Consumimos 2 (la pareja)

                } else {

                    // NO: Este ítem está solo (fila incompleta)
                    HBox rowHBox = new HBox(16);
                    rowHBox.setAlignment(Pos.TOP_LEFT);

                    VBox card1 = createCard(items.get(i), false); // isFeatured = false
                    Region spacer = new Region();

                    // --- LA CORRECCIÓN ---
                    // Forzamos a AMBOS a que su ancho preferido sea la mitad
                    // del HBox, menos la mitad del espaciado.
                    // Esto obliga al spacer a ocupar su 50%.
                    card1.prefWidthProperty().bind(
                            rowHBox.widthProperty().divide(2).subtract(rowHBox.getSpacing() / 2)
                    );
                    spacer.prefWidthProperty().bind(
                            rowHBox.widthProperty().divide(2).subtract(rowHBox.getSpacing() / 2)
                    );
                    // --- FIN DE LA CORRECCIÓN ---

                    rowHBox.getChildren().addAll(card1, spacer);
                    mainVBox.getChildren().add(rowHBox);

                    i++; // Consumimos 1 (el que estaba solo)
                }
            }
        }

        System.out.println("Rendering mobile custom grid COMPLETE (Width-Binding Logic)");
    }

    /**
     * Construye y estiliza una sola tarjeta de producto.
     * (Sin cambios)
     */
    private VBox createCard(Producto item, boolean isFeatured) {
        Node imageNode = createCardImage(item, isFeatured);

        Label name = new Label(item.getNombre());
        name.setStyle(STYLE_CARD_TITLE);
        name.setWrapText(true);

        String secondaryText = "Descripción...";
        if (item.toString() != null && !item.toString().trim().isEmpty() && !item.toString().startsWith("easy.Producto@")) {
            secondaryText = item.toString();
        }
        Label secondary = new Label(secondaryText);
        secondary.setStyle(STYLE_CARD_SECONDARY);
        secondary.setWrapText(true);

        String priceText = String.format("%.2f €", item.getNombre().length() * 1.5); // Dummy data
        Label price = new Label(priceText);
        price.setStyle(STYLE_CARD_PRICE);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        VBox card = new VBox(imageNode, name, secondary, spacer, price);

        card.setFillWidth(true);
        card.setPadding(new Insets(10));
        card.setSpacing(6);
        card.setAlignment(Pos.TOP_LEFT);

        card.setStyle(STYLE_CARD_BASE);
        card.setCursor(Cursor.HAND);
        card.setOnMouseEntered(e -> card.setStyle(STYLE_CARD_HOVER));
        card.setOnMouseExited(e -> card.setStyle(STYLE_CARD_BASE));
        card.setOnMouseClicked(e -> System.out.println("Clic en: " + item.getNombre()));

        return card;
    }

    /**
     * Crea el nodo de imagen (ImageView) o un Placeholder si la imagen falla.
     * (Sin cambios)
     */
    private Node createCardImage(Producto item, boolean isFeatured) {
        StackPane imageContainer = new StackPane();
        imageContainer.setAlignment(Pos.TOP_CENTER);
        // La altura depende de si es destacado o no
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