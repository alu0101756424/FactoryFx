import components.UiComponent;
import easy.Producto;

import factory.DesktopFactory;
import factory.MobileFactory;
import factory.TabletFactory;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import factory.UiFactory;

import java.util.List;

public class MainApp extends Application {
    static List<Producto> productos;
    static List<Boolean> featuredStates;
    @Override
    public void start(Stage stage) {
        UiFactory factory = new DesktopFactory();

        UiComponent list = factory.createCustomGrid(productos, featuredStates);
        list.render();

        Scene scene = new Scene(list.getRoot(), 1080, 720);
        stage.setScene(scene);
        stage.setTitle("Abstract Factory - JavaFX Demo");
        stage.show();
    }

    public static void main(String[] args) {
        Producto a = new Producto("Producto A", "/easy/resources/A.jpg");
        Producto b = new Producto("Producto B", "/easy/resources/B.jpg");
        Producto c = new Producto("Producto C", "/easy/resources/C.jpg");
        Producto d = new Producto("Producto D", "/easy/resources/D.jpg");
        Producto e = new Producto("Producto E", "/easy/resources/E.jpg");
        Producto f = new Producto("Producto F", "/easy/resources/F.jpg");
        Producto g = new Producto("Producto G", "/easy/resources/G.jpg");
        Producto h = new Producto("Producto H", "/easy/resources/H.jpg");
        Producto i = new Producto("Producto I", "/easy/resources/I.jpg");
        Producto j = new Producto("Producto J", "/easy/resources/J.jpg");
        Producto k = new Producto("Producto K", "/easy/resources/K.jpg");
        Producto l = new Producto("Producto L", "/easy/resources/L.jpg");
        productos = List.of(a, b, c, d, e, f, g, h, i, j, k, l);
        featuredStates = List.of(false, false, true, false, false, false, false, true, false, false, false, false);
        launch();
    }
}
