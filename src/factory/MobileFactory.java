package factory;

import components.arrayComponentes.customgrid.CustomGrid;
import components.arrayComponentes.customgrid.DesktopCustomGrid;
import components.arrayComponentes.customgrid.MobileCustomGrid;
import components.arrayComponentes.gridpanel.GridPane;
import components.arrayComponentes.gridpanel.MobileGridPane;
import components.arrayComponentes.list.Listshow;
import components.arrayComponentes.list.MobileListshow;
import easy.Producto;

import java.util.List;

public class MobileFactory extends UiFactory {
    @Override
    public Listshow createList(List<Producto> items) {
        return new MobileListshow(items);
    }

    @Override
    public GridPane createGridPane(List<Producto> items) {
        return new MobileGridPane(items);
    }

    @Override
    public CustomGrid createCustomGrid(List<Producto> items, List<Boolean> featuredStates) {
        return new MobileCustomGrid(items, featuredStates);
    }
}
