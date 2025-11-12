package components;

import easy.Producto;
import javafx.scene.layout.Pane;

import java.util.List;

public abstract class UiComponent {
    protected Pane root;
    protected List<Producto> items;
    public void setitems(List<Producto> items) {
        this.items = items;
    }
    public abstract void render();
    public Pane getRoot() {
        return root;
    }
}
