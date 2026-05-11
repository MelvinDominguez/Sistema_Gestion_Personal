package programLibraries;

import java.io.Serializable;

public class Client implements Serializable {
	private static final long serialVersionUID = 1L;
	private String name;
	private String phoneNumber;
	private String email;
	private String observation;
	
	/**
	 * Constructor de la Clase Client
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 */
	public Client(String name, String phoneNumber, String email, String observation) {
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.email = email;
		this.observation = observation;
	}
	
	/**
	 * Permite la obtención del nombre del objeto Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Permite establecer un nombre al objeto Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @param String name
	 * @return void
	 */
	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * Permite la obtención del teléfono del objeto Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return phoneNumber
	 */
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	/**
	 * Permite establecer un número telefónico al objeto Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @param String phoneNumber
	 * @return void
	 */
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	/**
	 * Permite la obtención del correo electrónico del objeto Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return email
	 */
	public String getEmail() {
		return email;
	}
	
	/**
	 * Permite establecer un correo electrónico al objeto Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @param String email
	 * @return void
	 */
	public void setEmail(String email) {
		this.email = email;
	}
	
	/**
	 * Permite obtener la observación del objeto Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return observation
	 */
	public String getObservation() {
		return observation;
	}
	
	/**
	 * Permite establecer una observación al objeto Cliente
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @param String observation
	 * @return void
	 */
	public void setObservation(String observation) {
		this.observation = observation;
	}
}
