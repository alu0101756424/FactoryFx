package components;

import javafx.scene.layout.Pane;

public abstract class UiComponent {
    protected Pane root;
    public Pane getRoot() {
        return root;
    }


    public void render() {
    }
}
