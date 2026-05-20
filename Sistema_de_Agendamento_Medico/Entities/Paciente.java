package Sistema_de_Agendamento_Medico.Entities;

public class Paciente {
    public String [] cpfPaciente = {"12345678901", "10987654321"};
    public String [] nomePaciente = {"Ricardo", "Michel"};
    int cpfAtual;

    public boolean verificarCadastro (String entradaUsuarioCPF,String entradaUsuarioNOME) {
        boolean situacao = false;
        for (int i = 0;i < cpfPaciente.length; i++){
            if (entradaUsuarioCPF.equals(cpfPaciente[i]) && entradaUsuarioNOME.equals(nomePaciente[i])) {
                cpfAtual = i;
                situacao = true;
                break;
            }
        }
        return situacao;
    }
}
