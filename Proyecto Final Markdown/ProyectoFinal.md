# **Proyecto Final IS-210 Programación II** 
## Objetivo Principal
Demostrar el conocimiento adquirido y las habilidades desarrolladas por el estudiante a lo largo del periodo académico a través de la creación de un "Sistema de gestión de Clientes y Anotaciones", aplicando las nociones básicas del ***Paradigma Orientado a Objetos***.

## Requerimientos Esenciales
### **Anotaciones**
Dentro de la pantalla principal del sistema, se tendrá una pestaña de **"Anotaciones"** cuyo propósito será el de gestionar diferentes anotaciones o descripciones para cada cliente ingresado en el sistema. En dicha pestaña se mostrarán los siguientes elementos:
- ***Cuadro de Texto***: El usuario añadirá la descripción del cliente en formato texto.

- **Agregar Nueva Nota**: Botón que permite agregar una nueva nota con el contenido del *Cuadro de Texto* en la tabla.
- **Eliminar Nota**: Botón que permite eliminar una nota seleccionada de la tabla.
- **Nueva Nota**: Botón que permite eliminar todo el contenido del *Cuadro de Texto*.
- ***Fecha***: Consistirá en el encabezado de la primer columna de la tabla, en dicha columna se almacenará la fecha de creación de la nota.
- ***Contenido***: Consistirá en el encabezado de la segunda columna de la tabla, en dicha columna se almacenará el texto ingresado por el usuario desde el *Cuadro de Texto*.  

En función de lo planteado, cabe aclarar que cada fila de la tabla corresponderá a una nueva nota (definida por su fecha de creación y contenido). 

### **Clientes**
Se precisará de una pestaña de ***Clientes*** cuya funcionalidad radica en el manejo de información de los clientes. La información personal estará conformada por *Nombre del Cliente, Número Telefónico, Correo Electrónico Personal*. Dicha pestaña consistirá de los siguientes elementos:
- ***Nombre***: Cuadro de texto que recopilará el Nombre del Cliente.

- ***Teléfono***: Cuadro de texto que recopilará el Teléfono del Cliente.
- ***Correo***: Cuadro de texto que recopilará el Correo del Cliente.
- **Nuevo Cliente**: Botón que permite eliminar el contenido de los anteriores cuadros de texto.
- **Guardar Nuevo Cliente**: Botón que permite agregar un nuevo cliente en la tabla.
- **Eliminar Cliente**: Botón que permite eliminar el cliente seleccionado de la tabla.
- ***Nombre***: Consistirá en el encabezado de la primera columna de la tabla, en la cual se almacenará los nombres de los Clientes.
- ***Número de Teléfono***: Consistirá en el encabezado de la segunda columna de la tabla, en la cual se almacenará los números telefónicos de los Clientes.
- ***Correo Electrónico***: Consistirá en el encabezado de la tercera columna de la tabla, en la cual se almacenará los correos electrónicos de los Clientes.

Por consiguiente, cada fila de la tabla corresponderá a un nuevo cliente (definido por su Nombre, Teléfono y Correo Electrónico).

### **Menú**
Se dispondrá del uso de dos menús que realizarán funciones distintas pero necesarias para el correcto funcionamiento del programa y para mejorar la experiencia de usuario del mismo.
- **Archivo**: Este menú permitirá la selección de diferentes funciones relacionadas con el *Cargado, Guardado y Borrado del serializado*. Además de incluir la opción de *Salir*.

- **Ayuda**: En este menú encontraremos opciones que no involucran una modificación en el programa. Estas son:
    - ***Instrucciones***: Aparecerá una ventana de como usar el sistema.
    - ***Acerca de***: Permitirá la aparición de una ventana en la cual se contiene la información del autor (Nombre, Correo Institucional, Asignatura, Fecha, Docente y Número de Cuenta). Además de una breve introducción a la funcionalidad del programa.

## Análisis Orientado a Objetos
### Program
Es la *Clase* que corresponde al programa principal de nuestro 
sistema. En el mismo se encontrarán las variables de instancia necesarias para los componentes SWING (JButton, JTextField, JMenu, JMenuBar, JTabbedPane, JTable, JScrollPane, etc) que usaremos para la interfaz gráfica. También, se encontrarán las variables de instancia para la creación de listas, en las cuales se guardarán los contenidos de las pestañas **Cliente** y **Anotaciones**. Igualmente, se encontrarán construidas las ventanas que emergerán tras su selección en el menú, en este caso ***Acerca de*** y ***Instrucciones***. Por otro lado se encontrará presente la Serialización que permite el guardado de estado del sistema. 

### Validator
Es la *Clase* que que se encarga de las distintas validaciones en el sistema. Es mediante ella que se puede asegurar que los datos ingresados desde el TextField son correctos según el contexto en que se encuentre (si son String, Number o se encuentra un valor obligatorio dentro de ella "@").

### Configuration
Dicha *Clase* albergará los valores constantes tipo "Final" que no se modificarán durante la ejecución del programa, comos los títulos de las columnas de las tablas **Cliente** y **Anotaciones**

### Client
Es la *Clase* que albergará los datos de los clientes (Nombre, Número Telefónico, Correo Electrónico y Observación), mismos que fueron introducidos desde la interfaz gráfica. Su uso radica principalmente en la creación de una lista del mismo tipo que la clase para poder guardar el contenido de una forma más ordenada.

### Annotation
Es la *Clase* que albergará el contenido de las anotaciones (Texto), mismas que fueron introducidas desde la interfaz gráfica. Se usará para la creación de una lista del mismo tipo que la clase, para el almacenamiento de contenido de una forma más ordenada.

### DataModel
Dicha *Clase* contendrá las listas de **Cliente** y **Anotaciones**, para su posterior serializado y deserializado. Mediante ella, podemos obtener y establecer listas en nuestro código cuando sea necesario.

### Text
Es una *Clase* extra que nos ayudará a almacenar los textos que necesitaremos mostrar en la secciones de "Acerca De" e "Instrucciones". Pretendiendo un mayor orden en el trabajo y evitar la sobresaturación en el código principal.

## Diseño Orientado a Objetos
<img src="program.jpeg">
<img src="annotation.jpeg">
<img src="client.jpeg">
<img src="config.jpeg">
<img src="datamodel.jpeg">
<img src="text.jpeg">
<img src="validator.jpeg">

