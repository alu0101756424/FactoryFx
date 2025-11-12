package factory;

import components.arrayComponentes.customgrid.CustomGrid;
import components.arrayComponentes.customgrid.DesktopCustomGrid;
import components.arrayComponentes.gridpanel.DesktopGridPane;
import components.arrayComponentes.gridpanel.GridPane;
import components.arrayComponentes.list.DesktopListshow;
import components.arrayComponentes.list.Listshow;
import easy.Producto;

import java.util.List;

public class DesktopFactory extends UiFactory {
    @Override
    public Listshow createList(List<Producto> items) {
        return new DesktopListshow(items);
    }

    @Override
    public GridPane createGridPane(List<Producto> items) {
        return new DesktopGridPane(items);
    }

    @Override
    public CustomGrid createCustomGrid(List<Producto> items, List<Boolean> featuredStates) {
        return new DesktopCustomGrid(items, featuredStates);
    }
}
