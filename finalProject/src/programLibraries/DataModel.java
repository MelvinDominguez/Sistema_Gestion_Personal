package programLibraries;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class DataModel implements Serializable {
	private List<Client> client;
	private List<Annotation> annotation;
	
	/**
	 * Constructor de la Clase DataModel
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.2
	 * @date 02/05/24
	 * @since 01/05/24
	 */
	public DataModel() {
		this.client = new LinkedList<Client>();
		this.annotation = new LinkedList<Annotation>();
	}
	
	public static final long serialVersionUID = 1L;
	
	/**
	 * Permite la obtención del serialVersionUID
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.2
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return serialVersionUID
	 */
	public static long getSerialversionuid(){
		return serialVersionUID;
	}
	
	/**
	 * Permite obtener la lista de Clientes almacenados
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.2
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return client
	 */
	public List<Client> getClient() {
		return client;
	}

	/**
	 * Permite establecer una lista de Clientes
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.2
	 * @date 02/05/24
	 * @since 01/05/24
	 * @param List<Client> client
	 * @return void
	 */
	public void setClient(List<Client> client) {
		this.client = client;
	}
	
	/**
	 * Permite obtener la lista de Anotaciones almacenadas
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.2
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return annotation;
	 */
	public List<Annotation> getAnnotation() {
		return annotation;
	}

	/**
	 * Permite establecer una lista de Anotaciones 
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.2
	 * @date 02/05/24
	 * @since 01/05/24
	 * @param List<Annotation> annotation
	 * @return void
	 */
	public void setAnnotation(List<Annotation> annotation) {
		this.annotation = annotation;
	}
}