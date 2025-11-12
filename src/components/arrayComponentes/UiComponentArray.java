package components.arrayComponentes;

import components.UiComponent;
import easy.Producto;
import javafx.scene.layout.Pane;

import java.util.List;

public abstract class UiComponentArray extends UiComponent {
    protected List<Producto> items;
    public UiComponentArray(List<Producto> items) {
        this.items = items;
    }
    public void setitems(List<Producto> items) {
        this.items = items;
    }
}
