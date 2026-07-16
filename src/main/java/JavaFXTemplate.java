import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.control.MenuBar;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.Parent;
import javafx.util.Duration;
import javafx.scene.layout.StackPane;

// Application Entry Class: JavaFXTemplate
// The JavaFX Application subclass that boots the server GUI: builds the
// server start screen and the state-monitoring scene, sets up the
// options menu bar, and exposes the shared scenes so other view
// controllers can switch between them
public class JavaFXTemplate extends Application {

	// JavaFXTemplate's Variables: Stage, Shared Scenes, and Game Objects
	// ____________________________________
	private Stage primaryStage;
	private static Scene server;
	private static Scene state;
	private static StateGui stateController;
	private Player playerOne;
	private Player playerTwo;
	private Dealer theDealer;
	private String currentTheme = "default";
	// ____________________________________


	// JavaFXTemplate's Methods: Main(), Start(), SetupMenuBar(),
	// ShowExitConfirmation(), ResetGame(), ToggleTheme(),
	// FadeTransitionBetweenScenes(), GetStateScene(), GetServerScreen()
	// ________________________________________________________________________

	// Main() - JVM entry point; hands off to JavaFX's launch()
	public static void main(String[] args) {
		launch(args);
	}

	// Start() - JavaFX lifecycle method: builds the Player/Dealer
	// objects, loads the ServerGUI (start) and ServerState (monitoring)
	// FXML scenes, wires up the menu bar, then shows the server start
	// screen with a fade-in animation
	@Override
	public void start(Stage primaryStage) throws Exception {
		// Setting the 
		this.primaryStage = primaryStage;
		primaryStage.setTitle("3 Card Poker");

		// Initialize game objects
		playerOne = new Player();
		playerTwo = new Player();
		theDealer = new Dealer();

		// Load welcome scene
		FXMLLoader serverLoader = new FXMLLoader(getClass().getResource("/views/ServerGUI.fxml"));
		Parent serverRoot = serverLoader.load();
		server = new Scene(serverRoot, 800, 600);
		server.getStylesheets().add(getClass().getResource("/styles/default-theme.css").toExternalForm());

		// Load game scene
		FXMLLoader serverState = new FXMLLoader(getClass().getResource("/views/ServerState.fxml"));
		Parent stateRoot = serverState.load();
		stateController = serverState.getController();
		state = new Scene(stateRoot, 800, 600);
		state.getStylesheets().add(getClass().getResource("/styles/default-theme.css").toExternalForm());

		// Setup menu bar
		setupMenuBar((BorderPane) stateRoot);

		// Show welcome scene first
		primaryStage.setScene(server);
		primaryStage.show();

		// Add welcome scene fade-in animation
		FadeTransition welcomeFade = new FadeTransition(Duration.seconds(1), serverRoot);
		welcomeFade.setFromValue(0.0);
		welcomeFade.setToValue(1.0);
		welcomeFade.play();
	}

	// SetupMenuBar() - Builds the "Options" menu (Exit, Fresh Start, New
	// Look) and attaches it to the top of the given scene root
	private void setupMenuBar(BorderPane root) {
		MenuBar menuBar = new MenuBar();
		Menu optionsMenu = new Menu("Options");

		MenuItem exitItem = new MenuItem("Exit");
		exitItem.setOnAction(e -> showExitConfirmation());

		MenuItem freshStartItem = new MenuItem("Fresh Start");
		freshStartItem.setOnAction(e -> resetGame());

		MenuItem newLookItem = new MenuItem("New Look");
		newLookItem.setOnAction(e -> toggleTheme());

		optionsMenu.getItems().addAll(exitItem, freshStartItem, newLookItem);
		menuBar.getMenus().add(optionsMenu);

		root.setTop(menuBar);
	}

	// ShowExitConfirmation() - Opens a separate dialog stage asking the
	// user to confirm before exiting
	private void showExitConfirmation() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ExitConfirmation.fxml"));
			Parent exitDialog = loader.load();
			Scene exitScene = new Scene(exitDialog, 400, 200);
			exitScene.getStylesheets().add(getClass().getResource("/styles/" + currentTheme + "-theme.css").toExternalForm());

			Stage dialogStage = new Stage();
			dialogStage.setTitle("Exit Confirmation");
			dialogStage.setScene(exitScene);
			dialogStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ResetGame() - Creates brand-new Player/Dealer objects and
	// fades/reloads the state scene's root with a fresh GameView
	private void resetGame() {
		playerOne = new Player();
		playerTwo = new Player();
		theDealer = new Dealer();
		// Add animation for resetting
		fadeTransitionBetweenScenes(state.getRoot(), () -> {
			// Reload game scene
			try {
				FXMLLoader gameLoader = new FXMLLoader(getClass().getResource("/views/GameView.fxml"));
				Parent gameRoot = gameLoader.load();
				state.setRoot(gameRoot);
				setupMenuBar((BorderPane) gameRoot);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	// ToggleTheme() - Swaps between the "default" and "alternate"
	// stylesheets on the state scene, with a quick fade pulse animation
	private void toggleTheme() {
		currentTheme = currentTheme.equals("default") ? "alternate" : "default";
		String newTheme = "/styles/" + currentTheme + "-theme.css";

		state.getStylesheets().clear();
		state.getStylesheets().add(getClass().getResource(newTheme).toExternalForm());

		// Add animation for theme change
		FadeTransition themeFade = new FadeTransition(Duration.millis(500), state.getRoot());
		themeFade.setFromValue(1.0);
		themeFade.setToValue(0.7);
		themeFade.setCycleCount(2);
		themeFade.setAutoReverse(true);
		themeFade.play();
	}

	// FadeTransitionBetweenScenes() - Fades the given root out, runs the
	// onFinished callback (typically to swap in new content), then fades back in
	private void fadeTransitionBetweenScenes(Parent root, Runnable onFinished) {
		FadeTransition fadeOut = new FadeTransition(Duration.millis(500), root);
		fadeOut.setFromValue(1.0);
		fadeOut.setToValue(0.0);

		FadeTransition fadeIn = new FadeTransition(Duration.millis(500), root);
		fadeIn.setFromValue(0.0);
		fadeIn.setToValue(1.0);

		SequentialTransition seqTransition = new SequentialTransition(
				fadeOut,
				new PauseTransition(Duration.millis(100)),
				fadeIn
		);

		fadeOut.setOnFinished(e -> onFinished.run());
		seqTransition.play();
	}

	// GetStateScene() - Retrieve the shared server-state Scene so other
	// controllers (e.g. WelcomeView, ServerGui) can switch the stage to it
	public static Scene getStateScene() {
		return state;
	}

	// GetServerScreen() - Retrieve the shared server start-screen Scene
	public static Scene getServerScreen() {
		return server;
	}

	// GetStateController() - Retrieve the state controller
	public static StateGui getStateController() {
		return stateController;
	}

	// ________________________________________________________________________
}
