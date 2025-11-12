package components.arrayComponentes.gridpanel;

import components.arrayComponentes.UiComponentArray;
import easy.Producto;

import java.util.List;

public abstract class GridPane extends UiComponentArray {
    public GridPane(List<Producto> items) {
        super(items);
    }
}
