package Game;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.io.File;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

// Importaciones necesarias para JavaFX
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

public class PokeUmisumi extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JFXPanel fxPanel; // El panel que sostendrá el video

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PokeUmisumi frame = new PokeUmisumi();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public PokeUmisumi() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 500); // Aumenté un poco el tamaño para ver mejor el video
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0)); // Usamos BorderLayout para que el video llene el panel
		setContentPane(contentPane);

		// 1. Inicializamos el JFXPanel
		fxPanel = new JFXPanel();
		contentPane.add(fxPanel, BorderLayout.CENTER);

		// 2. Ejecutamos la parte de video en el hilo de JavaFX
		Platform.runLater(() -> initVideo(fxPanel));
	}

	private void initVideo(JFXPanel panel) {
		try {
			// 3. Especifica la ruta de tu video aquí
			File file = new File("C:\\Users\\anton\\Videos\\Link Click\\Temp 3\\Link Click T3 Ep - 1.mp4"); 
			String source = file.toURI().toString();

			Media media = new Media(source);
			MediaPlayer mediaPlayer = new MediaPlayer(media);
			MediaView mediaView = new MediaView(mediaPlayer);

			// 4. Crear el contenedor de JavaFX
			StackPane root = new StackPane();
			Scene scene = new Scene(root);
			root.getChildren().add(mediaView);

			// 5. Hacer que el video sea responsivo
			mediaView.fitWidthProperty().bind(root.widthProperty());
			mediaView.fitHeightProperty().bind(root.heightProperty());
			mediaView.setPreserveRatio(true); // Mantiene la proporción del video

			panel.setScene(scene);

			mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Opcional: para que se repita
			mediaPlayer.play();
			
		} catch (Exception e) {
			System.err.println("Error al cargar el video: " + e.getMessage());
		}
	}
}