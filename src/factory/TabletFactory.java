package factory;


import components.arrayComponentes.customgrid.CustomGrid;
import components.arrayComponentes.customgrid.DesktopCustomGrid;
import components.arrayComponentes.customgrid.TabletCustomGrid;
import components.arrayComponentes.gridpanel.GridPane;
import components.arrayComponentes.gridpanel.TabletGridPane;
import components.arrayComponentes.list.Listshow;
import components.arrayComponentes.list.TabletListshow;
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
    public CustomGrid createCustomGrid(List<Producto> items, List<Boolean> featuredStates) {
        return new TabletCustomGrid(items, featuredStates);
    }
}
