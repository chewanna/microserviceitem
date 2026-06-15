# Microservicio Item

Definicion de las principales funcionales del microservicio

## Atributos

- **id(long)**: es una llave primaria para la identificacion de cada usuario
- **name(String(50))**: representa el nombre del usuario que debe tener una lingitud maxima de 50
- **surname(String(100))**: representa el apellido del usuario con longitud maxima de 100
- **email(String(150))**: representa el correo electronico del usuario, longitud maxima 150
- **adress(String(200))**: representa la direccion del usuario, longitud maxima 200

## Requerimiento funcionales
- **Crear un item**: permite crear un item 
- **Buscar por nombre**: permite buscar un item por nombre
- **Actualizar un producto por id**: permite actualizar item por id
- **Mostrar todos los productos**: permite mostrar todos los item de la base de datos
- **Eliminar producto por id**: permite eliminar item por id