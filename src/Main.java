import javax.swing.*;
import java.sql.PreparedStatement;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    JFrame tela = new JFrame("Adoção");
    tela.setSize(500, 1000);
    tela.setLayout(null);

    JLabel labelNome = new JLabel("Nome:");
    labelNome.setBounds(20, 50, 150, 40);
    tela.add(labelNome);

    JTextField nome = new JTextField();
    nome.setBounds(20,80,250,40);
    tela.add(nome);

    JLabel labelIdade = new JLabel("Idade:");
    labelIdade.setBounds(20, 120, 150, 40);
    tela.add(labelIdade);

    JTextField idade = new JTextField();
    idade.setBounds(20,150,250,40);
    tela.add(idade);

    JLabel labelTipo = new JLabel("Tipo:");
    labelTipo.setBounds(20, 190, 150, 40);
    tela.add(labelTipo);

    JTextField tipo = new JTextField();
    tipo.setBounds(20,220,250,40);
    tela.add(tipo);

    JLabel labelRaca = new JLabel("Raça:");
    labelRaca.setBounds(20, 260, 150, 40);
    tela.add(labelRaca);

    JTextField raca = new JTextField();
    raca.setBounds(20,290,250,40);
    tela.add(raca);

    JLabel labelEndereco = new JLabel("Endereco:");
    labelEndereco.setBounds(20, 330, 150, 40);
    tela.add(labelEndereco);

    JTextField endereco = new JTextField();
    endereco.setBounds(20,360,250,40);
    tela.add(endereco);

    JLabel labelTelefone = new JLabel("Telefone:");
    labelTelefone.setBounds(20, 400, 150, 40);
    tela.add(labelTelefone);

    JTextField telefone = new JTextField();
    telefone.setBounds(20,430,250,40);
    tela.add(telefone);

    JButton enviar = new JButton("Enviar");
    enviar.setBounds(70, 490, 150, 40);
    tela.add(enviar);

    enviar.addActionListener(e -> {
        String nomeCompleto = nome.getText();
        String idadeAnimal = idade.getText();
        String tipoAnimal = tipo.getText();
        String racaAnimal = raca.getText();
        String enderecoTutor = endereco.getText();
        String telefoneTutor = telefone.getText();
        String sql = "INSERT INTO animal (nome, idade, tipo, raca, endereco, telefone) VALUES (?,?,?,?,?,?)";

        try {

            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ps.setString(1, nomeCompleto);
            ps.setString(2, idadeAnimal);
            ps.setString(3, tipoAnimal);
            ps.setString(4, racaAnimal);
            ps.setString(5, enderecoTutor);
            ps.setString(6, telefoneTutor);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Adoção feita com sucesso!");
            ps.close();

        } catch (Exception ex) {
            throw new RuntimeException(ex);

        }
    });

    tela.setVisible(true);

}
