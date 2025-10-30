package crud_box;

import dao.DAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Colmeia;

public class AcademyEditController {

    @FXML private TextField txtNumero;
    @FXML private DatePicker dateInstalacao;
    @FXML private TextField txtLocalizacao;
    @FXML private ComboBox<String> comboSituacao;
    @FXML private ComboBox<String> comboTipo;
    @FXML private Spinner<Integer> spinnerNumeroQuadros;
    @FXML private TextArea txtObservacoes;
    
    private Colmeia colmeiaEditando;

    @FXML
    public void initialize() {
        comboSituacao.getItems().addAll("Ativa", "Inativa", "Licença", "Desativada");
        comboTipo.getItems().addAll("Familiar", "Anual", "Mensal", "Trimestral", "Fitness", "Outros");
        
        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 20, 10);
        spinnerNumeroQuadros.setValueFactory(valueFactory);
    }

    public void carregarColmeia(Colmeia colmeia) {
        this.colmeiaEditando = colmeia;
        
        txtNumero.setText(colmeia.getIdentificacao());
        dateInstalacao.setValue(colmeia.getDataInstalacao());
        txtLocalizacao.setText(colmeia.getLocalizacao());
        comboTipo.setValue(colmeia.getTipo());
        comboSituacao.setValue(colmeia.getStatus());
        spinnerNumeroQuadros.getValueFactory().setValue(colmeia.getNumeroQuadros());
        txtObservacoes.setText(colmeia.getObservacoes());
    }

    @FXML
    private void salvarEdicao() {
        try {
            colmeiaEditando.setIdentificacao(txtNumero.getText());
            colmeiaEditando.setLocalizacao(txtLocalizacao.getText());
            colmeiaEditando.setTipo(comboTipo.getValue());
            colmeiaEditando.setStatus(comboSituacao.getValue());
            colmeiaEditando.setDataInstalacao(dateInstalacao.getValue());
            colmeiaEditando.setNumeroQuadros(spinnerNumeroQuadros.getValue());
            colmeiaEditando.setObservacoes(txtObservacoes.getText());

            new DAO<>(Colmeia.class).atualizarTransacional(colmeiaEditando);

            new Alert(Alert.AlertType.INFORMATION, "Cadastro atualizado!").showAndWait();
            voltarParaLista();

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erro: " + e.getMessage()).showAndWait();
        }
    }

    @FXML
    private void cancelarEdicao() {
        voltarParaLista();
    }

    private void voltarParaLista() {
        try {
            javafx.scene.Node tela = javafx.fxml.FXMLLoader.load(getClass().getResource("/telas/view/TelaListaColmeia.fxml"));
            javafx.scene.layout.StackPane painel = (javafx.scene.layout.StackPane) txtNumero.getScene().lookup("#painelConteudo");
            painel.getChildren().setAll(tela);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}