package factory;

import components.customgrid.CustomGrid;
import components.gridpanel.GridPane;
import components.list.Listshow;
import easy.Producto;

import java.util.List;

public abstract class UiFactory {
    public abstract Listshow createList(List<Producto> items);
    public abstract GridPane createGridPane(List<Producto> items);
    public abstract CustomGrid createCustomGrid(List<Producto> items);
}
