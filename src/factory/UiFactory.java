package factory;

import components.arrayComponentes.customgrid.CustomGrid;
import components.arrayComponentes.gridpanel.GridPane;
import components.arrayComponentes.list.Listshow;
import easy.Producto;

import java.util.List;

public abstract class UiFactory {
    public abstract Listshow createList(List<Producto> items);
    public abstract GridPane createGridPane(List<Producto> items);
    public abstract CustomGrid createCustomGrid(List<Producto> items, List<Boolean> featuredStates);
}
