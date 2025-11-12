package factory;

import components.customgrid.CustomGrid;
import components.customgrid.DesktopCustomGrid;
import components.gridpanel.DesktopGridPane;
import components.gridpanel.GridPane;
import components.list.DesktopListshow;
import components.list.Listshow;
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
    public CustomGrid createCustomGrid(List<Producto> items) {
        return new DesktopCustomGrid(items);
    }
}
