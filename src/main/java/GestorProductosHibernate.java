import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Scanner;

public class GestorProductosHibernate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SessionFactory sf = HibernateUtil.getSessionFactory();

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\nMenú");
            System.out.println("1. Insertar productos");
            System.out.println("2. Consultar producto por ID");
            System.out.println("3. Modificar productos");
            System.out.println("4. Eliminar productos");
            System.out.println("5. Mostrar todos los productos (HQL)");
            System.out.println("6. Mostrar productos con precio superior a una cantidad (HQL)");
            System.out.println("7. Mostrar productos con stock inferior a una cantidad (HQL)");
            System.out.println("8. Buscar producto por nombre (HQL)");
            System.out.println("9. Mostrar productos ordenados por precio de mayor a menor (HQL)");
            System.out.println("0. Salir");

            System.out.println("Introduce una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    agregarProducto(sc);
                    break;

                case 2:
                    consultarProductos(sc);
                    break;

                case 3:
                    modificarEntidades(sc);
                    break;

                case 4:
                    eliminarProducto(sc);
                    break;

                case 5:
                    mostrarTodosLosProductos();
                    break;

                case 6:
                    mostrarProductosPrecioSuperior(sc);
                    break;

                case 7:
                    mostrarProductosStockInferior(sc);
                    break;

                case 8:
                    buscarProductoPorNombre(sc);
                    break;

                case 9:
                    mostrarProductosOrdenadosPorPrecioDesc();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción incorrecta");
                    break;
            }
        }

        sf.close();
        sc.close();
    }

    // 1. AGREGAR PRODUCTO
    public static void agregarProducto(Scanner sc) {

        SessionFactory sf = HibernateUtil.getSessionFactory();

        System.out.println("Nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.println("Precio: ");
        double precio = sc.nextDouble();

        System.out.println("Stock: ");
        int stock = sc.nextInt();

        System.out.println("ID de categoria: ");
        int idCategoria = sc.nextInt();

        sc.nextLine();

        Producto producto = new Producto(nombre, precio, stock, idCategoria);

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.persist(producto);
            tx.commit();
            System.out.println("Producto insertado correctamente");

        } catch (ConstraintViolationException e) {
            tx.rollback();
            System.out.println("Error: comprueba que la categoría existe.");

        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error: " + e.getMessage());

        } finally {
            session.close();
        }
    }

    // 2. CONSULTAR PRODUCTO POR ID
    public static void consultarProductos(Scanner sc) {

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();

        System.out.println("Introduce el id del producto que quieres buscar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Producto producto = session.get(Producto.class, id);

        if (producto != null) {
            System.out.println(producto);
        } else {
            System.out.println("Producto no encontrado");
        }

        session.close();
    }

    // 3. MODIFICAR PRODUCTO
    public static void modificarEntidades(Scanner sc) {

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        System.out.println("Introduce el id del producto que quieres modificar: ");
        int id = sc.nextInt();

        Producto producto = session.get(Producto.class, id);

        try {

            if (producto != null) {

                System.out.println("Precio actual: " + producto.getPrecio());
                System.out.println("Introduce el nuevo precio: ");
                double precioMod = sc.nextDouble();

                producto.setPrecio(precioMod);

                System.out.println("Stock actual: " + producto.getStock());
                System.out.println("Introduce el nuevo stock: ");
                int stockMod = sc.nextInt();

                producto.setStock(stockMod);

                sc.nextLine();

                tx.commit();
                System.out.println("Producto modificado correctamente");

            } else {
                System.out.println("Producto no encontrado");
                tx.rollback();
            }

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            System.out.println("Error: " + e.getMessage());

        } finally {
            session.close();
        }
    }

    // 4. ELIMINAR PRODUCTO
    public static void eliminarProducto(Scanner sc) {

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        System.out.println("Introduce el id del producto que quieres eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Producto producto = session.get(Producto.class, id);

        try {

            if (producto != null) {
                session.remove(producto);
                tx.commit();
                System.out.println("Producto eliminado correctamente");
            } else {
                System.out.println("Producto no encontrado");
                tx.rollback();
            }

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            System.out.println("Error: " + e.getMessage());

        } finally {
            session.close();
        }
    }

    // CONSULTAS HQL (Actividad 9.7)
    // 5. MOSTRAR TODOS LOS PRODUCTOS
    public static void mostrarTodosLosProductos() {

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();

        // Crea la consulta HQL
        Query<Producto> query = session.createQuery("FROM Producto", Producto.class);

        // Ejecuta la consulta
        List<Producto> productos = query.getResultList();

        // Muestra los productos recuperados
        for (Producto producto : productos) {
            System.out.println(producto);
        }

        session.close();
    }

    // 6. MOSTRAR PRODUCTOS CON PRECIO SUPERIOR A UNA CANTIDAD INDICADA
    public static void mostrarProductosPrecioSuperior(Scanner sc) {

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();

        System.out.println("Introduce el precio mínimo: ");
        double precio = sc.nextDouble();
        sc.nextLine();

        Query<Producto> query = session.createQuery(
                "FROM Producto p WHERE p.precio > :precio", Producto.class);

        query.setParameter("precio", precio);

        List<Producto> productos = query.getResultList();

        if (productos.isEmpty()) {
            System.out.println("No se encontraron productos con un precio superior a " + precio);
        } else {
            for (Producto producto : productos) {
                System.out.println(producto);
            }
        }

        session.close();
    }

    // 7. MOSTRAR PRODUCTOS CON STOCK INFERIOR A UNA CANTIDAD INDICADA
    public static void mostrarProductosStockInferior(Scanner sc) {

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();

        System.out.println("Introduce el stock máximo: ");
        int stock = sc.nextInt();
        sc.nextLine();

        Query<Producto> query = session.createQuery(
                "FROM Producto p WHERE p.stock < :stock", Producto.class);

        query.setParameter("stock", stock);

        List<Producto> productos = query.getResultList();

        if (productos.isEmpty()) {
            System.out.println("No se encontraron productos con un stock inferior a " + stock);
        } else {
            for (Producto producto : productos) {
                System.out.println(producto);
            }
        }

        session.close();
    }

    // 8. BUSCAR UN PRODUCTO POR SU NOMBRE
    public static void buscarProductoPorNombre(Scanner sc) {

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();

        System.out.println("Introduce el nombre del producto: ");
        String nombre = sc.nextLine();

        Query<Producto> query = session.createQuery(
                "FROM Producto p WHERE p.nombre = :nombre", Producto.class);

        //asigna el valor del parámetro
        query.setParameter("nombre", nombre);

        //ejecuta la consulta esperando un único resultado
        Producto producto = query.uniqueResult();

        if (producto != null) {
            System.out.println(producto);
        } else {
            System.out.println("Producto no encontrado.");
        }

        session.close();
    }

    // 9. MOSTRAR TODOS LOS PRODUCTOS ORDENADOS POR PRECIO DE MAYOR A MENOR
    public static void mostrarProductosOrdenadosPorPrecioDesc() {

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();

        //crea la consulta HQL ordenada de forma descendente
        Query<Producto> query = session.createQuery(
                "FROM Producto p ORDER BY p.precio DESC", Producto.class);
        List<Producto> productos = query.getResultList();

        for (Producto producto : productos) {
            System.out.println(producto);
        }

        session.close();
    }
}