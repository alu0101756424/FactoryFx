package factory;


import components.customgrid.CustomGrid;
import components.customgrid.TabletCustomGrid;
import components.gridpanel.GridPane;
import components.gridpanel.TabletGridPane;
import components.list.Listshow;
import components.list.TabletListshow;
import easy.Producto;

import java.util.List;

public class TabletFactory extends UiFactory {
    @Override
    public Listshow createList(List<Producto> items) {
        return new TabletListshow(items);
    }

    @Override
    public GridPane createGridPane(List<Producto> items) {
        return new TabletGridPane(items);
    }

    @Override
    public CustomGrid createCustomGrid(List<Producto> items) {
        return new TabletCustomGrid(items);
    }
}
