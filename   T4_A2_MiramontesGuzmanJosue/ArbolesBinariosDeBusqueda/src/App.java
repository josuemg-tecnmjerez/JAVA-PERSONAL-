import javax.swing.JOptionPane;

public class App {

    public static void main(String[] args) throws Exception {

        System.out.println("Arbol Binario de busqueda!");

        int opcion = 0;
        int opcionRecorrido;
        int elemento;
        String nombre;

        ArbolBinario arbolito = new ArbolBinario();

        do {

            try {

                opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(
                        null,
                        "1. Crear arbol\n"
                        + "2. Insertar nodo\n"
                        + "3. Eliminar nodo\n"
                        + "4. Mostrar nodos\n"
                        + "5. Mostrar dato mayor\n"
                        + "6. Mostrar dato menor\n"
                        + "7. Buscar dato\n"
                        + "8. Salir\n\n"
                        + "Elige una opcion.....",
                        "Arboles binarios",
                        JOptionPane.QUESTION_MESSAGE
                    )
                );

                switch (opcion) {

                    case 1:

                        arbolito = new ArbolBinario();

                        JOptionPane.showMessageDialog(
                            null,
                            "El arbol fue creado correctamente",
                            "Crear arbol",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        break;

                    case 2:

                        elemento = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                null,
                                "Ingrese el numero del nodo",
                                "Agregando nodo",
                                JOptionPane.QUESTION_MESSAGE
                            )
                        );

                        nombre = JOptionPane.showInputDialog(
                            null,
                            "Ingrese el nombre del nodo....",
                            "Agregando nodo",
                            JOptionPane.QUESTION_MESSAGE
                        );

                        arbolito.agregarNodo(elemento, nombre);

                        JOptionPane.showMessageDialog(
                            null,
                            "Nodo agregado correctamente",
                            "Agregando nodo",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        break;

                    case 3:

                        if (!arbolito.estaVacio()) {

                            elemento = Integer.parseInt(
                                JOptionPane.showInputDialog(
                                    null,
                                    "Ingrese el dato que desea eliminar",
                                    "Eliminar nodo",
                                    JOptionPane.QUESTION_MESSAGE
                                )
                            );

                            if (arbolito.eliminarNodo(elemento)) {

                                JOptionPane.showMessageDialog(
                                    null,
                                    "El nodo fue eliminado correctamente",
                                    "Eliminar nodo",
                                    JOptionPane.INFORMATION_MESSAGE
                                );

                            } else {

                                JOptionPane.showMessageDialog(
                                    null,
                                    "El nodo no fue encontrado",
                                    "Eliminar nodo",
                                    JOptionPane.INFORMATION_MESSAGE
                                );
                            }

                        } else {

                            JOptionPane.showMessageDialog(
                                null,
                                "EL ARBOL ESTA VACIO",
                                "CUIDADO",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        break;

                    case 4:

                        if (!arbolito.estaVacio()) {

                            opcionRecorrido = Integer.parseInt(
                                JOptionPane.showInputDialog(
                                    null,
                                    "1. Preorden\n"
                                    + "2. Inorden\n"
                                    + "3. Postorden\n\n"
                                    + "Elige un recorrido",
                                    "Mostrar nodos",
                                    JOptionPane.QUESTION_MESSAGE
                                )
                            );

                            switch (opcionRecorrido) {

                                case 1:

                                    System.out.println("\nRecorrido Preorden:");
                                    arbolito.preOrden(arbolito.raiz);

                                    break;

                                case 2:

                                    System.out.println("\nRecorrido Inorden:");
                                    arbolito.inOrden(arbolito.raiz);

                                    break;

                                case 3:

                                    System.out.println("\nRecorrido Postorden:");
                                    arbolito.postOrden(arbolito.raiz);

                                    break;

                                default:

                                    JOptionPane.showMessageDialog(
                                        null,
                                        "Opcion de recorrido incorrecta",
                                        "CUIDADO",
                                        JOptionPane.INFORMATION_MESSAGE
                                    );

                                    break;
                            }

                        } else {

                            JOptionPane.showMessageDialog(
                                null,
                                "EL ARBOL ESTA VACIO",
                                "CUIDADO",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        break;

                    case 5:

                        if (!arbolito.estaVacio()) {

                            NodoArbol mayor = arbolito.mostrarMayor();

                            JOptionPane.showMessageDialog(
                                null,
                                "El dato mayor es:\n" + mayor,
                                "Dato mayor",
                                JOptionPane.INFORMATION_MESSAGE
                            );

                        } else {

                            JOptionPane.showMessageDialog(
                                null,
                                "EL ARBOL ESTA VACIO",
                                "CUIDADO",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        break;

                    case 6:

                        if (!arbolito.estaVacio()) {

                            NodoArbol menor = arbolito.mostrarMenor();

                            JOptionPane.showMessageDialog(
                                null,
                                "El dato menor es:\n" + menor,
                                "Dato menor",
                                JOptionPane.INFORMATION_MESSAGE
                            );

                        } else {

                            JOptionPane.showMessageDialog(
                                null,
                                "EL ARBOL ESTA VACIO",
                                "CUIDADO",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        break;

                    case 7:

                        if (!arbolito.estaVacio()) {

                            elemento = Integer.parseInt(
                                JOptionPane.showInputDialog(
                                    null,
                                    "Ingrese el dato que desea buscar",
                                    "Buscar nodo",
                                    JOptionPane.QUESTION_MESSAGE
                                )
                            );

                            NodoArbol encontrado =
                                arbolito.buscarNodo(elemento);

                            if (encontrado != null) {

                                JOptionPane.showMessageDialog(
                                    null,
                                    "Nodo encontrado:\n" + encontrado,
                                    "Buscar nodo",
                                    JOptionPane.INFORMATION_MESSAGE
                                );

                            } else {

                                JOptionPane.showMessageDialog(
                                    null,
                                    "El dato no fue encontrado",
                                    "Buscar nodo",
                                    JOptionPane.INFORMATION_MESSAGE
                                );
                            }

                        } else {

                            JOptionPane.showMessageDialog(
                                null,
                                "EL ARBOL ESTA VACIO",
                                "CUIDADO",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        break;

                    case 8:

                        JOptionPane.showMessageDialog(
                            null,
                            "Aplicacion finalizada",
                            "Fin",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        break;

                    default:

                        JOptionPane.showMessageDialog(
                            null,
                            "Opcion incorrecta",
                            "CUIDADO",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        break;
                }

            } catch (NumberFormatException n) {

                JOptionPane.showMessageDialog(
                    null,
                    "Debe ingresar solamente valores numericos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

        } while (opcion != 8);
    }
}