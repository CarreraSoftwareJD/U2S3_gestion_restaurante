package controlador;

import controlador.CategoriaControlador;
import modelo.Categoria;
import modelo.DatosMemoria;
import vista.CategoriaVista;

import org.junit.*;
import static org.junit.Assert.*;
import javax.swing.*;

public class CategoriaControladorTest {

    CategoriaVista vista;
    CategoriaControlador controlador;

    @Before
    public void setUp() {
        vista = new CategoriaVista();
        DatosMemoria.listaCategorias.clear();
        DatosMemoria.listaPlatillos.clear();
        controlador = new CategoriaControlador(vista);
    }
   

    @Test
    public void testRegistrarCategoriaConNombreValido() {
        vista.txtNombre.setText("Bebidas");
        int categoriasAntes = DatosMemoria.listaCategorias.size();
        vista.btnRegistrar.doClick();
        assertEquals(categoriasAntes + 1, DatosMemoria.listaCategorias.size());
        assertEquals("Bebidas", DatosMemoria.listaCategorias.get(categoriasAntes).getNombre());
    }

    @Test
    public void testRegistrarCategoriaConNombreVacio() {
        vista.txtNombre.setText("");
        int categoriasAntes = DatosMemoria.listaCategorias.size();
        vista.btnRegistrar.doClick();
        assertEquals(categoriasAntes, DatosMemoria.listaCategorias.size());
    }

    @Test
    public void testActualizarCategoria() {
        Categoria cat = new Categoria(1, "Postres");
        DatosMemoria.listaCategorias.add(cat);
        controlador.visualizarCategorias();
        vista.tablaCategorias.setRowSelectionInterval(0, 0);
        vista.txtNombre.setText("Dulces");
        vista.btnActualizar.doClick();
        assertEquals("Dulces", DatosMemoria.listaCategorias.get(0).getNombre());
    }

    @Test
    public void testEliminarCategoriaSinPlatillos() {
        Categoria cat = new Categoria(1, "Entradas");
        DatosMemoria.listaCategorias.add(cat);
        controlador.visualizarCategorias();
        vista.tablaCategorias.setRowSelectionInterval(0, 0);
        vista.btnEliminar.doClick();
        assertTrue(DatosMemoria.listaCategorias.isEmpty());
    }

    @Test
    public void testBuscarCategoriaExistente() {
        DatosMemoria.listaCategorias.add(new Categoria(1, "Ensaladas"));
        controlador.visualizarCategorias();
        vista.txtBuscar.setText("ensalada");
        vista.btnBuscar.doClick();
        assertEquals(1, vista.modeloCategorias.getRowCount());
        assertEquals("Ensaladas", vista.modeloCategorias.getValueAt(0, 1));
    }
}
