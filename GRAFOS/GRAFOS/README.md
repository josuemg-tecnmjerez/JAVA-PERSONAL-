# TDA Grafos en Java

Implementacion de un grafo dirigido con dos representaciones:

- Matriz de adyacencia (`GrafoMatriz`).
- Listas de adyacencia (`GrafoAdcia`).

En cada representacion, el menu permite agregar vertices y arcos, consultar si
existe un arco, mostrar la estructura y recorrer el componente alcanzable desde
un vertice inicial mediante anchura (BFS) o profundidad (DFS). La capacidad
predeterminada es de 20 vertices.

## Compilar y ejecutar

Desde esta carpeta:

```sh
javac -d bin src/*.java
java -cp bin App
```

Los arcos son dirigidos: agregar `A -> B` no agrega automaticamente `B -> A`.
