import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ProjetoRelogioDigital extends Application {

    final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("HH:mm:ss");
    
    @Override
    public void start(Stage palco) {
        Label rotuloTempo = new Label();
        rotuloTempo.setStyle("-fx-font-size: 24px; -fx-text-fill: yellow;");

        //Criação do KeyFrame
        KeyFrame keyFrameAtualizar = new KeyFrame(Duration.ZERO, e -> {
            rotuloTempo.setText(LocalTime.now().format(FORMATADOR));
        });
        //Criação de outro KeyFrame que define o intervalo de atualização
        KeyFrame keyFrameIntervalo = new KeyFrame(Duration.seconds(1));
        
        //Criação da Timeline e adição dos keyFrames
        Timeline relogio = new Timeline();
        relogio.getKeyFrames().addAll(keyFrameAtualizar, keyFrameIntervalo);

        //Definimos que a ação do atualizar o rótulo com a hora atual que vai acontecer a cada segundo e para sempre
        relogio.setCycleCount(Animation.INDEFINITE);
        relogio.play(); //Iniciamos a animação

        VBox vboxLayout = new VBox(rotuloTempo);
        vboxLayout.setAlignment(Pos.CENTER);
        vboxLayout.setStyle("-fx-background-color: black;");

        Scene cena = new Scene(vboxLayout, 210, 100);
        palco.setTitle("Relógio Digital");
        palco.setScene(cena);
        palco.show();
    }
        public static void main(String[] args) {
        launch(args);
    }
}