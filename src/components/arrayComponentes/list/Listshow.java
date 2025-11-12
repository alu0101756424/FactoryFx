package components.arrayComponentes.list;

import components.arrayComponentes.UiComponentArray;
import easy.Producto;

import java.util.List;


public abstract class Listshow extends UiComponentArray {


    public Listshow(List<Producto> items) {
        super(items);
    }
}
