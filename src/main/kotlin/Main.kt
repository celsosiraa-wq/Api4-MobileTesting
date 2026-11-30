import org.json.JSONObject
import java.net.URL
import javax.swing.*

data class Producto(val id: Int, val name: String,
    val description: String, val price: Double,
    val currency: String, val in_stock: Boolean)

fun leerProductos(json: String): List<Producto> {
    val lista = JSONObject(json).getJSONArray("products")
    return (0 until lista.length()).map { i ->
        val p = lista.getJSONObject(i)
        Producto(p.getInt("id"), p.getString("name"),
            p.getString("description"), p.getDouble("price"),
            p.getString("currency"), p.getBoolean("in_stock"))
    }
}

fun mostrarProductos(productos: List<Producto>, pantalla: JList<String>) {
    pantalla.setListData(productos.map {
        "${it.name} - ${it.currency} ${it.price}"
    }.toTypedArray())
}

fun main() {
    val conexion = URL("https://jsonkeeper.com/b/MX0A").openConnection()
    conexion.connectTimeout = 10000
    conexion.readTimeout = 10000
    val productos = leerProductos(conexion.getInputStream()
        .bufferedReader().use { it.readText() })
    SwingUtilities.invokeLater {
        val lista = JList<String>()
        mostrarProductos(productos, lista)
        JFrame("Listado de productos").apply {
            defaultCloseOperation = JFrame.EXIT_ON_CLOSE
            add(JScrollPane(lista))
            setSize(420, 300)
            isVisible = true
        }
    }
}
