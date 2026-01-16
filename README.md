# BUSQUEDAS_GRUPAL

Análisis de Grafos en Java
Este proyecto es una herramienta pedagógica diseñada para cargar, visualizar y analizar estructuras de datos de tipo Grafo utilizando matrices de adyacencia. Permite realizar recorridos fundamentales y detección de propiedades topológicas.

🚀 Características Principales
El sistema utiliza algoritmos clásicos de teoría de grafos para proporcionar:

Recorridos Exhaustivos: Implementación de BFS (Anchura) y DFS (Profundidad).

Cálculo de Distancias: Determina la distancia mínima desde un nodo origen.

Análisis de Conectividad: Identificación de componentes conexas o conjuntos alcanzables.

Detección de Ciclos: Algoritmos específicos para grafos dirigidos y no dirigidos.

Interfaz Amigable: Salida en consola formateada con tablas y caracteres especiales para facilitar la lectura.

🛠️ Requisitos e Instalación
Java SDK 8 o superior.

Estructura de archivos: Asegúrate de tener una carpeta llamada BUSQUEDAS_GRUPAL/Archivos/ en la raíz de tu proyecto con los archivos .txt correspondientes.

📁 Formato de los Archivos de Entrada
Los archivos deben contener una matriz de adyacencia. Por ejemplo, para un grafo de 3 nodos:

Plaintext

0 1 0
1 0 1
0 1 0
0: Indica que no hay conexión.

1: Indica que existe una arista entre los nodos.
# Funcionamiento del Código
El análisis se divide en secciones clave que se muestran en consola de la siguiente manera:

Algoritmos Incluidos:
BFS (Breadth-First Search):

Ideal para encontrar el camino más corto en grafos sin pesos.

Genera un "árbol de expansión" que registra los padres de cada nodo.

DFS (Depth-First Search):

Útil para explorar la estructura profunda del grafo y detectar ciclos.

Detección de Ciclos:

No Dirigidos: Utiliza la relación de padres en el recorrido.

Dirigidos: Utiliza el estado de los nodos (en proceso/visitados) para hallar aristas de retroceso.
