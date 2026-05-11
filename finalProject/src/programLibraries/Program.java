package programLibraries;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JMenu;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;


public class Program extends JFrame {
 
	private static final long serialVersionUID = 1L;
	
	private JFrame frameAboutIt = new JFrame();
	private JFrame frameInstruction = new JFrame();
	
	private JPanel contentPaneClient;
	private JPanel contentPaneAnnotation;
	private JPanel contentPaneAboutIt;
	private JPanel contentPaneInstruction;
	
	private Text text = new Text();
	
	private JTextField textFieldName;
	private JTextField textFieldPhone;
	private JTextField textFieldEmail;
	
	private JTextArea textFieldObservation;
	private JTextArea textAreaAnnotation;
	
	private String name;
	private String phoneNumber;
	private String email;
	private String observation;
	private String annotation;
	private String date;
	private String fileName = "DATA.mndg";
	
	private DefaultTableModel defaultModelClient;
	private DefaultTableModel defaultModelAnnotation;
	
	private DefaultTableModel defaultModelClientSave;
	private DefaultTableModel defaultModelAnnotationSave;
	
	private JTable tableAnnotation;
	private JTable tableClient;
	
	private List<Client> listClient = new LinkedList<Client>();
	private List<Annotation> listAnnotation = new LinkedList<Annotation>();
	
	private DataModel model;
	
	private TableRowSorter<DefaultTableModel> filterClient;
	private TableRowSorter<DefaultTableModel> filterAnnotation;
	
	/**
	 * Lanza el programa
	 * @author melvin.dominguez@unah.hn
	 * @version 0.0.1
	 * @date 02/05/24
	 * @since 26/04/24
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
		public void run() {
				try { 
					Program frame = new Program();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Crea el frame y establece sus componentes
	 * @author melvin.dominguez@unah.hn
	 * @version 0.0.1
	 * @date 02/05/24
	 * @since 26/04/24
	 */
	public Program() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 663, 515);
		setResizable(false);
		
		model = deserializable();
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu menuFile = new JMenu("Archivo");
		menuBar.add(menuFile);
		JMenuItem menuItemLoadSerialized = new JMenuItem("Cargar Serializado");
		menuFile.add(menuItemLoadSerialized);
		menuItemLoadSerialized.addActionListener(new ActionListener() {
			/**
			 * Guarda el Serializado del Sistema
			 * @author melvin.dominguez@unah.hn
			 * @version 0.3.2
			 * @date 02/05/24
			 * @since 02/05/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				model = deserializable();
				listClient = model.getClient();
				listAnnotation = model.getAnnotation();
				for (int i = 0; i < listClient.size(); i++) {
					defaultModelClientSave.addRow(new String[] {listClient.get(i).getName(), listClient.get(i).getPhoneNumber(), listClient.get(i).getEmail(), listClient.get(i).getObservation()});
				}
				for (int i = 0; i < listClient.size(); i++) {
					defaultModelAnnotationSave.addRow(new String[] {listAnnotation.get(i).getDate(), listAnnotation.get(i).getAnnotation()});
				}
				tableClient.setModel(defaultModelClientSave);
				tableAnnotation.setModel(defaultModelAnnotationSave);
				filterClient.setModel(defaultModelClientSave);
				filterAnnotation.setModel(defaultModelAnnotationSave);
				tableClient.setRowSorter(filterClient);
				tableAnnotation.setRowSorter(filterAnnotation);
			}
		});
				
		JMenuItem menuItemDeleteSerialized = new JMenuItem("Borrar Serializado");
		menuFile.add(menuItemDeleteSerialized);
		menuItemDeleteSerialized.addActionListener(new ActionListener () {
			/**
			 * Permite Borrar el Serializado en DATA.mndg
			 * @author melvin.dominguez@unah.hn
			 * @version 0.3.1
			 * @date 02/05/24
			 * @since 02/05/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				File data = new File(fileName);
				data.delete();
			}
		});
		
		JMenuItem menuItemCloseProgram = new JMenuItem("Salir");
		menuFile.add(menuItemCloseProgram);
		//
		menuItemCloseProgram.addActionListener(new ActionListener() {
			/**
			 * Permite cerrar el programa
			 * @author melvin.dominguez@unah.hn
			 * @version 0.1.1
			 * @date 02/05/24
			 * @since 30/04/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		JMenu menuHelp = new JMenu("Ayuda");
		menuBar.add(menuHelp);
		JMenuItem menuItemInstructions = new JMenuItem("Instrucciones");
		menuHelp.add(menuItemInstructions);
		//
		menuItemInstructions.addActionListener(new ActionListener() {
			/**
			 * Permite abrir una ventana de "Instrucciones"
			 * @author melvin.dominguez@unah.hn
			 * @version 0.3.3
			 * @date 02/05/24
			 * @since 02/05/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				if (!frameInstruction.isVisible()) {
					frameInstruction.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
					frameInstruction.setBounds(250, 100, 600, 460);
					frameInstruction.setResizable(false);
					
					contentPaneInstruction = new JPanel();
					contentPaneInstruction.setLayout(new BoxLayout(contentPaneInstruction, BoxLayout.Y_AXIS));
					contentPaneInstruction.setBorder(new EmptyBorder(5,5,5,5));
					contentPaneInstruction.setBackground(new Color(215,219,221));
					
					JLabel contentTitle = new JLabel();
					contentTitle.setFont(new Font("Dialog", 1, 50));
					contentTitle.setText("<html><u> INSTRUCCIONES </u></html>");
					contentTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentInformationClient = new JLabel();
					contentInformationClient.setFont(new Font("Dialog",1,13));
					contentInformationClient.setText(String.format("<html><br>%s</br></html>", text.toStringInstructionClient()));
					contentInformationClient.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentInformationAnnotation = new JLabel();
					contentInformationAnnotation.setFont(new Font("Dialog",1,13));
					contentInformationAnnotation.setText(String.format("<html><br>%s</br></html>", text.toStringInstructionAnnotation()));
					contentInformationAnnotation.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentInformationMenu = new JLabel();
					contentInformationMenu.setFont(new Font("Dialog",1,13));
					contentInformationMenu.setText(String.format("<html><br>%s</br></html>", text.toStringInstructionMenu()));
					contentInformationMenu.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					contentPaneInstruction.add(contentTitle);
					contentPaneInstruction.add(contentInformationClient);
					contentPaneInstruction.add(contentInformationAnnotation);
					contentPaneInstruction.add(contentInformationMenu);
					
					frameInstruction.setContentPane(contentPaneInstruction);
					frameInstruction.setVisible(true);
					frameInstruction.setTitle("Instrucciones");
					
				}
			}
		});
		
		JMenuItem menuItemAboutIt = new JMenuItem("Acerca De");
		menuHelp.add(menuItemAboutIt);
		//
		menuItemAboutIt.addActionListener(new ActionListener() {
			/**
			 * Permite abrir una ventana de "Acerca De"
			 * @author melvin.dominguez@unah.hn
			 * @version 0.0.1
			 * @date 02/05/24
			 * @since 26/04/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				if (!frameAboutIt.isVisible()) {
					frameAboutIt.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
					frameAboutIt.setBounds(250, 100, 600, 510);
					frameAboutIt.setResizable(false);
					
					contentPaneAboutIt = new JPanel();
					contentPaneAboutIt.setLayout(new BoxLayout(contentPaneAboutIt, BoxLayout.Y_AXIS));
					contentPaneAboutIt.setBorder(new EmptyBorder(5,5,5,5));
					contentPaneAboutIt.setBackground(new Color(215,219,221));
					
					JLabel contentTextAboutIt = new JLabel();
					contentTextAboutIt.setFont(new Font("Dialog", 1, 45));
					contentTextAboutIt.setText("<html><u> P-II-Client Management™ </u></html>");
					contentTextAboutIt.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentAutor = new JLabel();
					contentAutor.setFont(new Font("Dialog", 3, 13));
					contentAutor.setText(String.format("<html><u> Por Melvin Noé Domínguez Godoy </u></html>"));
					contentTextAboutIt.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentInformation = new JLabel();
					contentInformation.setFont(new Font("Dialog", 1, 12));
					contentInformation.setForeground(new Color(11,83,70));
					contentInformation.setText(String.format("<html><br>%s</br></html>", text.toStringInformation()));
					contentInformation.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentAnalysis = new JLabel();
					contentAnalysis.setFont(new Font("Dialog", 1, 12));
					contentAnalysis.setForeground(new Color(11,83,70));
					contentAnalysis.setText(String.format("<html><br>%s</br></html>", text.toStringAnalysis()));
					contentAnalysis.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentEmail = new JLabel();
					contentEmail.setFont(new Font("Dialog", 3, 12));
					contentEmail.setText(String.format("<html><br> | Correo Institucional: melvin.dominguez@unah.hn </br></html>"));
					contentEmail.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentSubject = new JLabel();
					contentSubject.setFont(new Font("Dialog", 3, 12));
					contentSubject.setText(String.format("| Asignatura: IS-210 - Programación II"));
					contentSubject.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentDate = new JLabel();
					contentDate.setFont(new Font("Dialog", 3, 12));
					contentDate.setText(String.format("| Fecha de Creación: 02/05/2024"));
					contentDate.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentT = new JLabel();
					contentT.setFont(new Font("Dialog", 3, 12));
					contentT.setText(String.format("| Docente: Ing. José Manuel Inestroza Murillo"));
					contentT.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					JLabel contentAccountNumber = new JLabel();
					contentAccountNumber.setFont(new Font("Dialog", 3, 12));
					contentAccountNumber.setText(String.format("| No. de Cuenta: 20231003196"));
					contentAccountNumber.setAlignmentX(Component.LEFT_ALIGNMENT);
					
					contentPaneAboutIt.add(contentTextAboutIt);
					contentPaneAboutIt.add(contentAutor);
					contentPaneAboutIt.add(contentInformation);
					contentPaneAboutIt.add(contentAnalysis);
					contentPaneAboutIt.add(contentEmail);
					contentPaneAboutIt.add(contentSubject);
					contentPaneAboutIt.add(contentDate);
					contentPaneAboutIt.add(contentT);
					contentPaneAboutIt.add(contentAccountNumber);
					
					frameAboutIt.setContentPane(contentPaneAboutIt);
					frameAboutIt.setTitle("Acerca De");
					frameAboutIt.setVisible(true);
				}
			}
				
		});

		contentPaneClient = new JPanel();
		contentPaneClient.setBorder(new EmptyBorder(5,5,5,5));
		
		contentPaneAnnotation = new JPanel();
		contentPaneAnnotation.setBorder(new EmptyBorder(5,5,5,5));
		
		setTitle("Proyecto PII - Atención Al Cliente");
		getContentPane().setLayout(new BorderLayout(0,0));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		getContentPane().add(tabbedPane);
		
		tabbedPane.addTab("Cliente", contentPaneClient);
		contentPaneClient.setLayout(null);
		
		JLabel labelName = new JLabel("Nombre");
		labelName.setFont(new Font("FreeSans", Font.BOLD, 14));
		labelName.setBounds(12, 16, 70, 15);
		contentPaneClient.add(labelName);
		
		JLabel lblPhoneNumber = new JLabel("Teléfono");
		lblPhoneNumber.setFont(new Font("FreeSans", Font.BOLD, 14));
		lblPhoneNumber.setBounds(12, 48, 70, 15);
		contentPaneClient.add(lblPhoneNumber);
		
		JLabel lblEmail = new JLabel("Correo");
		lblEmail.setFont(new Font("FreeSans", Font.BOLD, 14));
		lblEmail.setBounds(12, 80, 70, 15);
		contentPaneClient.add(lblEmail);
		
		JLabel lblObservation = new JLabel("Observación");
		lblObservation.setFont(new Font("FreeSans", Font.BOLD | Font.ITALIC, 14));
		lblObservation.setBounds(12, 112, 92, 15);
		contentPaneClient.add(lblObservation);
		
		textFieldName = new JTextField();
		textFieldName.setBounds(132, 8, 500, 28);
		contentPaneClient.add(textFieldName);
		
		textFieldPhone = new JTextField();
		textFieldPhone.setBounds(132, 40, 500, 28);
		contentPaneClient.add(textFieldPhone);
		
		textFieldEmail = new JTextField();
		textFieldEmail.setBounds(132, 72, 500, 28);
		contentPaneClient.add(textFieldEmail);
		
		textFieldObservation = new JTextArea();
		textFieldObservation.setBounds(132, 104, 500, 30);
		textFieldObservation.setLineWrap(true);
		textFieldObservation.setWrapStyleWord(true);
		
		JScrollPane scrollPaneObservation = new JScrollPane(textFieldObservation);
		scrollPaneObservation.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPaneObservation.setBounds(132,104,500,42);
		contentPaneClient.add(scrollPaneObservation);

		defaultModelClient = new DefaultTableModel(Configuration.columnsDefinitionClient,0);
		
		tableClient = new JTable();
		tableClient.setBounds(12,182,620,233);
		tableClient.setModel(defaultModelClient);
		
		JScrollPane scrollPane = new JScrollPane(tableClient);
		scrollPane.setBounds(12,182,620,233);
		contentPaneClient.add(scrollPane);
		
		JButton btnCleanTextField1 = new JButton("Nuevo");
		btnCleanTextField1.setFont(new Font("Dialog", Font.BOLD, 13));
		btnCleanTextField1.setToolTipText("Limpiar las cajas de texto para agregar un nuevo elemento");
		btnCleanTextField1.setBounds(12, 139, 111, 36);
		contentPaneClient.add(btnCleanTextField1);
		btnCleanTextField1.addActionListener(new ActionListener() {
			/**
			 * Permite limpiar los cuadros de texto "Nombre, Teléfono, Correo Electrónico, Observaciones"
			 * @author melvin.dominguez@unah.hn
			 * @version 0.1.1
			 * @date 02/05/24
			 * @since 30/04/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				textFieldName.setText("");
				textFieldPhone.setText("");
				textFieldEmail.setText("");
				textFieldObservation.setText("");
			}
		});
		
		JButton btnSaveNew = new JButton("Guardar Nuevo");
		btnSaveNew.setFont(new Font("Dialog", Font.BOLD, 11));
		btnSaveNew.setToolTipText("Permite agregar un nuevo cliente con los parámetros anteriormente completados");
		btnSaveNew.setBounds(132, 152, 320, 23);
		contentPaneClient.add(btnSaveNew);
		btnSaveNew.addActionListener(new ActionListener(){
			/**
			 * Permite guardar clientes en la tabla con los datos anteriormente ingresados
			 * @author melvin.dominguez@unah.hn
			 * @version 0.2.1
			 * @date 02/05/24
			 * @since 01/05/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				name = textFieldName.getText();
				phoneNumber = textFieldPhone.getText();
				email = textFieldEmail.getText();
				observation = textFieldObservation.getText(); 

				Client client = new Client(name, phoneNumber, email, observation);
				
				if (Validator.isComplete(name, phoneNumber, email, observation)) {
					if (Validator.isAValidName(name)) {
						if (Validator.isAValidPhoneNumber(phoneNumber)) {
							if (Validator.isAValidEmail(email)) {
								defaultModelClient.addRow(new String[] {client.getName().strip(), client.getPhoneNumber().strip(), client.getEmail().strip(), client.getObservation().strip()});
								listClient.add(client);
							} else {
								JOptionPane.showMessageDialog(null, "Debe usar una dirección de correo correcta de la forma XXXX@.xx en \"Correo\"", "Advertencia", JOptionPane.WARNING_MESSAGE);
							}
						} else {
							JOptionPane.showMessageDialog(null, "Debe utilizar datos apropiados en \"Teléfono\"", "Advertencia", JOptionPane.WARNING_MESSAGE);
						}
					} else {
						JOptionPane.showMessageDialog(null, "Debe utilizar datos apropiados en \"Nombre\"", "Advertencia", JOptionPane.WARNING_MESSAGE);
					}
				} else {
					JOptionPane.showMessageDialog(null, "Debe llenar todos los campos", "Advertencia", JOptionPane.WARNING_MESSAGE);
				}
				
				serializable();
			}
		});
		
		JButton btnDelete= new JButton("Eliminar");
		btnDelete.setFont(new Font("Dialog", Font.BOLD, 11));
		btnDelete.setToolTipText("Permite eliminar el cliente seleccionado de la tabla");
		btnDelete.setBounds(460, 152, 171, 23);
		contentPaneClient.add(btnDelete);
		btnDelete.addActionListener(new ActionListener() {
			/**
			 * Permite eliminar un cliente de la tabla
			 * @author melvin.dominguez@unah.hn
			 * @version 0.2.1
			 * @date 02/05/24
			 * @since 01/05/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
					int i = tableClient.getSelectedRow();
					defaultModelClient.removeRow(i);
					listClient.remove(i);
					serializable();
				}
			});

		tableClient.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			/**
			 * Permite plasmar los datos de un cliente de la tabla en los cuadros de texto
			 * @author melvin.dominguez@unah.hn
			 * @version 0.3.1
			 * @date 02/05/24
			 * @since 02/05/24
			 * @param e
			 * @return void
			 */
			public void valueChanged(ListSelectionEvent e) {
				DefaultTableModel dtm = (DefaultTableModel) tableClient.getModel();
				if(!(e.getValueIsAdjusting())) {
					if(tableClient.getSelectedRow() != -1){
						btnDelete.setEnabled(true);
						btnSaveNew.setText("Modificar");
						int i = tableClient.getSelectedRow();
						textFieldName.setText(dtm.getValueAt(i, 0).toString());
						textFieldPhone.setText(dtm.getValueAt(i, 1).toString());
						textFieldEmail.setText(dtm.getValueAt(i, 2).toString());
						textFieldObservation.setText(dtm.getValueAt(i, 3).toString());
					} else {
						btnSaveNew.setText("Guardar Nuevo");
					}
				}
				serializable();
			}
		});
		
		listClient = model.getClient();
		for (int i = 0; i < listClient.size(); i++) {
			defaultModelClient.addRow(new String[] {listClient.get(i).getName(), listClient.get(i).getPhoneNumber(), listClient.get(i).getEmail(), listClient.get(i).getObservation()});
		}
		filterClient = new TableRowSorter<>(defaultModelClient);
		tableClient.setRowSorter(filterClient);
		
		tabbedPane.addTab("Descripciones del Cliente", contentPaneAnnotation);
		contentPaneAnnotation.setLayout(null);
		
		textAreaAnnotation = new JTextArea();
		textAreaAnnotation.setLineWrap(true);
		textAreaAnnotation.setWrapStyleWord(true);
		textAreaAnnotation.setBounds(198, 12, 433, 97);
		
		JScrollPane scrollPaneTextArea1 = new JScrollPane(textAreaAnnotation);
		scrollPaneTextArea1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPaneTextArea1.setBounds(198, 12, 433, 97);
		contentPaneAnnotation.add(scrollPaneTextArea1);
		
		defaultModelAnnotation = new DefaultTableModel(Configuration.columnsDefinitionAnnotation, 0);
		
		tableAnnotation = new JTable();
		tableAnnotation.setModel(defaultModelAnnotation);
		tableAnnotation.setBounds(12, 166, 619, 249);
		
		listAnnotation = model.getAnnotation();
		for (int i = 0; i < listAnnotation.size(); i++) {
			defaultModelAnnotation.addRow(new String[] {listAnnotation.get(i).getDate(), listAnnotation.get(i).getAnnotation()});
		}
		filterAnnotation = new TableRowSorter<>(defaultModelAnnotation);
		tableAnnotation.setRowSorter(filterAnnotation);
		
		JScrollPane scrollPaneTextArea = new JScrollPane(tableAnnotation);
		scrollPaneTextArea.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPaneTextArea.setBounds(12, 166, 619, 249);
		contentPaneAnnotation.add(scrollPaneTextArea);
		
		JLabel lblAnnotation = new JLabel("<html>Agregue una nueva nota escribiendo un texto y presionando el botón agregar</html>");
		lblAnnotation.setBounds(12, 38, 176, 71);
		contentPaneAnnotation.add(lblAnnotation);
		
		JButton btnCleanTextField2 = new JButton("Nuevo");
		btnCleanTextField2.setToolTipText("Limpia la caja de texto para agregar una nueva anotación");
		btnCleanTextField2.setBounds(12, 129, 111, 25);
		contentPaneAnnotation.add(btnCleanTextField2);
		btnCleanTextField2.addActionListener(new ActionListener() {
			/**
			 * Permite limpiar los cuadros de texto "Anotaciones"
			 * @author melvin.dominguez@unah.hn
			 * @version 0.1.1
			 * @date 02/05/24
			 * @since 30/04/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				textAreaAnnotation.setText("");
			}
		});
		
		JButton btnAddNewAnnotation = new JButton("Agregar Nueva Nota");
		btnAddNewAnnotation.setToolTipText("Permite agregar una nueva nota con el texto escrito en el cuadro de texto");
		btnAddNewAnnotation.setBounds(130, 129, 320, 25);
		contentPaneAnnotation.add(btnAddNewAnnotation);
		btnAddNewAnnotation.addActionListener(new ActionListener() {
			/**
			 * Permite agregar la nueva nota con los datos anteriormente ingresados
			 * @author melvin.dominguez@unah.hn
			 * @version 0.1.1
			 * @date 02/05/24
			 * @since 30/04/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				annotation = textAreaAnnotation.getText();
				Calendar x = Calendar.getInstance();
				date = (String.format("%td/%tm/%tY %tr",x,x,x,x));
				Annotation note = new Annotation(date, annotation);
				
				if (!(annotation.isEmpty())) {
					defaultModelAnnotation.addRow(new String[] {date, annotation});
					listAnnotation.add(note);
				} else {
					JOptionPane.showMessageDialog(null, "Debe llenar el cuadro de texto", "Advertencia", JOptionPane.PLAIN_MESSAGE);
				}
				
				serializable();
			}
		});
		
		JButton btnDeleteAnnotation = new JButton("Eliminar");
		btnAddNewAnnotation.setToolTipText("Permite eliminar la anotación seleccionada de la tabla");
		btnDeleteAnnotation.setBounds(459, 129, 172, 25);
		contentPaneAnnotation.add(btnDeleteAnnotation);
		btnDeleteAnnotation.addActionListener(new ActionListener() {
			/**
			 * Permite eliminar una anotación junto a su fecha de creación de la tabla correspondiente
			 * @author melvin.dominguez@unah.hn
			 * @version 0.1.1
			 * @date 02/05/24
			 * @since 30/04/24
			 * @param e
			 * @return void
			 */
			public void actionPerformed(ActionEvent e) {
				int a = tableAnnotation.getSelectedRow();
				defaultModelAnnotation.removeRow(a);
				listAnnotation.remove(a);
				serializable();
			}
		});
	
		
		tableAnnotation.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			/**
			 * Permite plasmar la anotacion de la tabla en el cuadro de texto correspondiente
			 * @author melvin.dominguez@unah.hn
			 * @version 0.3.1
			 * @date 02/05/24
			 * @since 02/05/24
			 * @param e
			 * @return void
			 */
			public void valueChanged(ListSelectionEvent e) {
				if(!(e.getValueIsAdjusting())) {
					if(tableAnnotation.getSelectedRow() != -1){
						btnAddNewAnnotation.setText("Modificar");
						int i = tableAnnotation.getSelectedRow();
						textAreaAnnotation.setText(defaultModelAnnotation.getValueAt(i, 1).toString());
					} else {
						btnAddNewAnnotation.setText("Guardar Nuevo");
					}
				}
				serializable();
			}
		});
	}
	/**
	 * Serializa los datos almacenados en la clase DataModel
	 * @author jose.inestroza@unah.edu.hn
	 * @version 0.2.2
	 * @date 02/05/24
	 * @since 01/05/24
	 * @return void
	 */
	private void serializable() {
		DataModel model = new DataModel();
		model.setClient(listClient);
		model.setAnnotation(listAnnotation);
		
		try {
			FileOutputStream fos = new FileOutputStream(fileName);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
			oos.writeObject(model);
			oos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Deserializa el flujo de datos en "DATA.mndg" al tipo de clase DataModel
	 * @author jose.inestroza@unah.edu.hn
	 * @version 0.3.1
	 * @date 02/05/24
	 * @since 02/05/24
	 * @param e
	 * @return void
	 */
	private DataModel deserializable() {
		try {
			FileInputStream fis = new FileInputStream(fileName);
			try(ObjectInputStream ois = new ObjectInputStream(fis)){
				DataModel newModel = (DataModel)ois.readObject();
				return newModel;		
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "No existe un archivo de serializado", "Información", JOptionPane.INFORMATION_MESSAGE);
		}
		return new DataModel();
	}
}