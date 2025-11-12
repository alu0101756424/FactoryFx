package components.list;

import components.UiComponent;

public abstract class List extends UiComponent {
    protected java.util.List<List> items;
    public void setitems(java.util.List<List> items) {
        this.items = items;
    }
}
