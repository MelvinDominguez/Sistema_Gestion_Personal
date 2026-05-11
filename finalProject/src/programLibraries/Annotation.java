package programLibraries;

import java.io.Serializable;

public class Annotation implements Serializable {
	private static final long serialVersionUID = 1L;
	private String annotation;
	private String date;
	
	/**
	 * Constructor de la Clase Annotation
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 */
	public Annotation(String date, String annotation) {
		this.date = date;
		this.annotation = annotation;
	}
	
	/**
	 * Permite la obtención de la anotación del objeto Annotation
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return annotation
	 */
	public String getAnnotation() {
		return annotation;
	}
	
	/**
	 * Permite establecer una anotación al objeto Annotation
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @param String annotation
	 * @return void
	 */
	public void setAnnotation(String annotation) {
		this.annotation = annotation;
	}
	
	/**
	 * Permite la obtención de la fecha del objeto Annotation
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return date
	 */
	public String getDate() {
		return date;
	}
	
	/**
	 * Permite establecer una fecha al objeto Annotation
	 * @author melvin.dominguez@unah.hn
	 * @version 0.2.1
	 * @date 02/05/24
	 * @since 01/05/24
	 * @param String date
	 * @return void
	 */
	public void setDate(String date) {
		this.date = date;
		
	}
}