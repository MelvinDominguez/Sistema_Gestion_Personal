package programLibraries;

public class Text {
	/**
	 * Devuelve el texto de información de "Acerca De"
	 * @author melvin.dominguez@unah.hn
	 * @version 0.0.1
	 * @date 02/05/24
	 * @since 26/04/24
	 * @return toStringInformation
	 */
	public StringBuilder toStringInformation() {
		StringBuilder toStringInformation = new StringBuilder();
		toStringInformation.append("El presente programa tiene la funcionalidad de administrar clientes a través de recopilación de información personal (Nombre del Cliente, Número Telefónico, Correo Electrónico Observaciones del Cliente) además, la gestión de anotaciones o descripciones de los clientes ");
		toStringInformation.append("junto a su fecha de creación. Ambas pestañas contarán con funcionalidades como: Agregar, Nuevo, Eliminar, Modificar; mismas que permiten organizar los datos de forma sistemática. Finalmente el sistema contará con funciones tales como ");
		toStringInformation.append("Cargar Serializado para guardar el estado de nuestro sistema, Borrar Serializado para borrar los datos ingresados en el sistema y Salir para cerrar el programa.");
		
		return toStringInformation;
	}
	
	/**
	 * Devuelve el texto de análisis de "Acerca De"
	 * @author melvin.dominguez@unah.hn
	 * @version 0.0.1
	 * @date 02/05/24
	 * @since 26/04/24
	 * @return toStringAnalysis
	 */
	public StringBuilder toStringAnalysis() {
		StringBuilder toStringAnalysis = new StringBuilder();
		toStringAnalysis.append("El análisis realizado para la creación del sistema fue a través de una clase principal en la que se encontrarán las distintas ventanas y pestañas que permiten guardar los datos recopilados de los clientes y las anotaciones en formato de tablas. ");
		toStringAnalysis.append("De igual forma, se incluyen distintas clases secundarias que contribuirán en la correcta ejecución de distintas operaciones concretas para mejorar la manejabilidad, eficacia y rendimiento del programa. ");
		
		return toStringAnalysis;
	}
	
	/**
	 * Devuelve el texto instructivo 1 de "Instrucciones"
	 * @author melvin.dominguez@unah.hn
	 * @version 0.3.3
	 * @date 02/05/24
	 * @since 02/05/24
	 * @return toStringInstructionClient
	 */
	public StringBuilder toStringInstructionClient() {
		StringBuilder toStringInstructionClient = new StringBuilder();
		toStringInstructionClient.append("El programa principal constará de dos pestañas principales: Clientes y Descripciones de Clientes. Ambos mantendrán funciones distintas. En la pestaña Clientes, se tendrá 4 cuadros de texto, en los cuales se guardarán los datos como Nombre, Teléfono, Email, Observaciones del Cliente. Además, se constará de diferentes botones que cumplirán distintas funcionalidades como: Eliminar los datos en los cuadros de texto (Nuevo), Guardar los nuevos clintes (Guardar Nuevo), Eliminar el cliente seleccionado (Eliminar)");
		return toStringInstructionClient;
	}
	
	/**
	 * Devuelve el texto instructivo 2 de "Instrucciones"
	 * @author melvin.dominguez@unah.hn
	 * @version 0.3.3
	 * @date 02/05/24
	 * @since 02/05/24
	 * @return toStringInstructionAnnotation
	 */
	public StringBuilder toStringInstructionAnnotation() {
		StringBuilder toStringInstructionAnnotation = new StringBuilder();
		toStringInstructionAnnotation.append("En la pestaña de Descripciones del Cliente se constá de un cuadro de texto grande en el cual se podrá escribir diferentes anotaciones para el cliente en cuestión junto a su fecha de creación, siguiendo el orden de Cliente-Anotación para evitar confusiones. También, se tendrán botones que compartirán la misma funcionalidad que los mencionados anteriormente.");
		return toStringInstructionAnnotation;
	}
	
	/**
	 * Devuelve el texto instructivo 3 de "Instrucciones"
	 * @author melvin.dominguez@unah.hn
	 * @version 0.3.3
	 * @date 02/05/24
	 * @since 02/05/24
	 * @return toStringInstructionMenu
	 */
	public StringBuilder toStringInstructionMenu() {
		StringBuilder toStringInstructionMenu = new StringBuilder();
		toStringInstructionMenu.append("Todos los cuadros de texto mencionados anteriormente tendrán parámetros específicos a ingresar, para evitar el ingreso incorrecto de los mismos. Finalmente en el programa se encontrará un menú superior, en el cual se podrá Cargar Serializado, Borrar Serializado y una opción de Salir del Programa. Además de un menú donde se encontrará la informacion personal del creador del programa y la ventana presente");
		return toStringInstructionMenu;
	}
	
}