# Proyecto MVC – Gestión de Películas, Series y Documentales

Este proyecto implementa un sistema básico de gestión de contenido multimedia utilizando el **patrón MVC (Modelo – Vista – Controlador)** en Java. El sistema carga información desde archivos CSV y permite visualizarla por consola.

---

## 📌 Características principales

- Arquitectura **MVC real**: separación limpia entre Modelo, Vista y Controlador.
- Carga de datos desde archivos CSV:
  - Películas
  - Series de TV
  - Documentales
- Uso de clases modelo (`Pelicula`, `SerieDeTV`, `Documental`).
- Repositorio central (`ContenidoRepository`) con implementación CSV.
- Controlador principal que coordina toda la aplicación.
- Clase `SystemData` para almacenar el estado global.
- Vista por consola (`ConsoleView`).
- Pruebas unitarias con **JUnit 5**:
  - `DataLoaderTest`
  - `ContenidoRepositoryTest`

---

## 📂 Estructura del proyecto

