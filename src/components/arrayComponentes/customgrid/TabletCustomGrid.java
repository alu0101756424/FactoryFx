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
 * REFACTORIZADO para usar GridPane.
 *
 * Esta es la única arquitectura que permite "rellenar huecos" (flowing)
 * con elementos que ocupan múltiples celdas (spanning).
 * La lógica de 'VBox de HBox' era demasiado rígida y causaba "saltos de línea".
 */
public class TabletCustomGrid extends CustomGrid {

    // --- Constantes de Layout ---
    // Cambiado a 3 columnas para Tablet
    private static final int NUM_COLS_NORMAL = 3;

    // El índice que dispara el destacado (Item 2 -> índice 1)
    private static final int FEATURED_ITEM_INDEX = 0;

    // Cuánto ocupa un item destacado (2/3 de ancho -> 2 cols. 2 filas de alto)
    private static final int FEATURED_COL_SPAN = 2;
    private static final int FEATURED_ROW_SPAN = 2;

    // --- Estilos CSS (Sin cambios) ---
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


    public TabletCustomGrid(List<Producto> items) {
        super();
        this.items = items;
    }

    /**
     * Lógica de renderizado basada en GridPane
     */
    @Override
    public void render() {
        // --- 1. Configuración del Contenedor Principal (AHORA USA GRIDPANE) ---
        GridPane gridPane; // ¡¡El nuevo contenedor!!
        ScrollPane scrollPane;
        if (this.root == null) {
            this.root = new StackPane();
        }

        // Limpiar el root por si acaso
        this.root.getChildren().clear();

        gridPane = new GridPane();
        gridPane.setHgap(16);
        gridPane.setVgap(16);
        gridPane.setPadding(new Insets(20));
        gridPane.setStyle(STYLE_GRID_BACKGROUND);

        // --- Configurar las 3 columnas para que sean % (responsive) ---
        for (int i = 0; i < NUM_COLS_NORMAL; i++) {
            ColumnConstraints colConst = new ColumnConstraints();
            colConst.setPercentWidth(100.0 / NUM_COLS_NORMAL);
            gridPane.getColumnConstraints().add(colConst);
        }

        scrollPane = new ScrollPane(gridPane);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        scrollPane.prefWidthProperty().bind(this.root.widthProperty());
        scrollPane.prefHeightProperty().bind(this.root.heightProperty());

        this.root.getChildren().add(scrollPane);

        // --- 2. Limpieza y Manejo de Grid Vacío (Sin cambios) ---
        gridPane.getChildren().clear();
        if (items == null || items.isEmpty()) {
            Label empty = new Label("No hay platos disponibles");
            empty.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            // ... (resto del código de grid vacío)
            VBox wrapper = new VBox(empty); // Añadido para que compile
            wrapper.setAlignment(Pos.CENTER);
            wrapper.setPadding(new Insets(24));
            gridPane.add(wrapper, 0, 0);
            return;
        }

        // --- 3. Lógica de Renderizado (Basada en Matriz) ---

        // Matriz para rastrear qué celdas están ocupadas
        // (Asumimos un máximo de 100 filas)
        boolean[][] cellOccupied = new boolean[100][NUM_COLS_NORMAL];

        int i = 0; // Contador de Items
        int row = 0;
        int col = 0;

        while (i < items.size()) {
            // 1. Buscar la siguiente celda libre
            // Si la celda [row][col] está ocupada, sigue buscando
            while (cellOccupied[row][col]) {
                col++;
                if (col >= NUM_COLS_NORMAL) { // Si llegas al final de la fila
                    col = 0;
                    row++; // Baja a la siguiente fila
                }
            }

            // 2. Decidir el tamaño (span) del item actual
            int colSpan = 1;
            int rowSpan = 1;
            boolean isFeatured = false;

            if (i == FEATURED_ITEM_INDEX) {
                // Comprobar si el destacado (2x2) cabe donde estamos
                if (col + FEATURED_COL_SPAN <= NUM_COLS_NORMAL) {
                    colSpan = FEATURED_COL_SPAN;
                    rowSpan = FEATURED_ROW_SPAN;
                    isFeatured = true;
                } else {
                    // No cabe (ej: estamos en la col 2 de 3, y necesitamos 2),
                    // así que marcamos esta celda como "no usable" (ocupada)
                    // y dejamos que el bucle busque el siguiente hueco.
                    cellOccupied[row][col] = true;
                    continue; // Vuelve al paso 1 (buscar celda libre)
                }
            }

            // 3. Crear y añadir la tarjeta
            VBox card = createCard(items.get(i), isFeatured);
            gridPane.add(card, col, row, colSpan, rowSpan);

            // Forzar que la tarjeta crezca para llenar la celda
            card.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            GridPane.setFillHeight(card, true);
            GridPane.setFillWidth(card, true);

            // 4. Marcar las celdas como ocupadas
            for (int r = 0; r < rowSpan; r++) {
                for (int c = 0; c < colSpan; c++) {
                    if (row + r < 100 && col + c < NUM_COLS_NORMAL) {
                        cellOccupied[row + r][col + c] = true;
                    }
                }
            }

            // 5. Avanzar al siguiente item
            i++;
        }

        System.out.println("Rendering Tablet (GridPane) COMPLETE");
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

        card.setMinHeight(150);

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