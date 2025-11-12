package factory;

import components.customgrid.CustomGrid;
import components.customgrid.MobileCustomGrid;
import components.gridpanel.GridPane;
import components.gridpanel.MobileGridPane;
import components.list.Listshow;
import components.list.MobileListshow;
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
    public CustomGrid createCustomGrid(List<Producto> items) {
        return new MobileCustomGrid(items);
    }

}
