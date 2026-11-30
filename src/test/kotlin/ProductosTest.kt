import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import javax.swing.JList

class ProductosTest {

    @Test
    fun listadoConProductos() {
        val productos = listOf(
            Producto(1, "iPhone 13", "Telefono",
                999.99, "USD", true),
            Producto(2, "Samsung Galaxy S21", "Telefono",
                899.99, "USD", true)
        )

        val pantalla = JList<String>()
        mostrarProductos(productos, pantalla)

        assertEquals(2, pantalla.model.size)
        assertEquals("iPhone 13 - USD 999.99",
            pantalla.model.getElementAt(0))
        assertEquals("Samsung Galaxy S21 - USD 899.99",
            pantalla.model.getElementAt(1))
    }

    @Test
    fun listadoVacio() {
        val pantalla = JList<String>()
        mostrarProductos(emptyList(), pantalla)

        assertEquals(0, pantalla.model.size)
    }
}
