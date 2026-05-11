package programLibraries;

public class Validator {
	
	/**
	 * Retorna el valor booleano del ingreso de información a los cuadros de texto en Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return true (retorna cuando los valores de los cuadros de texto en Cliente son distintos a espacios en blanco), false (retorna cuando los valores de los cuadros de texto en Cliente son iguales a espacios en blanco)
	 */
	public static boolean isComplete(String name, String phone, String email, String observation) {
		if (!(name.isBlank()|| phone.isBlank() || email.isBlank() || observation.isBlank())) {
			return true;			
		}
		return false;
	}
	
	/**
	 * Retorna el valor booleano de si, es un Nombre válido
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return true (retorna cuando todos los caracteres son letras o espacios en blanco entre las letras), false (retorna cuando al menos un caracter es distinto a una letra o un espacio en blanco)
	 */
	public static boolean isAValidName(String name) { 
		for(int i = 0; i < name.length(); i++) {
			if(!(Character.isLetter(name.charAt(i)) || name.charAt(i) == ' ')) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Retorna el valor booleano de, si es un Teléfono válido
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return true (retorna cuando todos los caracteres son números), false (retorna cuando al menos un caracter es distinto a un número)
	 */
	public static boolean isAValidPhoneNumber(String phone) {
		for (int i = 0; i < phone.length(); i++) {
			if (!(Character.isDigit(phone.charAt(i)))) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Retorna el valor booleano de, si es un Correo Electrónico válido
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return true (retorna cuando la cadena incluye un "@" y un ".", false (retorna cuando no se cumplan los anteriores enunciados)
	 */
	public static boolean isAValidEmail (String email) {
		int at = 0;
		int indexAt = email.indexOf('@');
		int pointNextToAt = email.indexOf('.', indexAt);
		
		for(int i = 0; i < email.length(); i++) {
			if (email.charAt(i) == '@') {
				at++;
				if (at != 1) {
					return false;
				}
			}
		}
		
		if (indexAt == 0 || indexAt == email.length()-1) {
			return false;
		}
		
		if (pointNextToAt == -1 || pointNextToAt == email.length()-1) {
			return false;
		}
		return true;
	}
	
}