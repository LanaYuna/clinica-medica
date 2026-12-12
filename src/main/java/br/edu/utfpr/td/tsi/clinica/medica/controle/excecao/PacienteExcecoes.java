package br.edu.utfpr.td.tsi.clinica.medica.controle.excecao;

import org.springframework.core.annotation.Order;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import br.edu.utfpr.td.tsi.clinica.medica.controle.PacienteControle;
import br.edu.utfpr.td.tsi.clinica.medica.modelo.Paciente;
import br.edu.utfpr.td.tsi.clinica.medica.modelo.Endereco;

@Order(1)
@ControllerAdvice(assignableTypes = PacienteControle.class)
public class PacienteExcecoes {

    @ExceptionHandler(ValidacaoException.class)
    public String tratar(ValidacaoException ex, Model model) {
        
        Paciente paciente = ex.getDados() instanceof Paciente p ? p : new Paciente();

        model.addAttribute("pacienteEncontrado", paciente);  
        model.addAttribute("mensagemErro", ex.getMessage());

        return paciente.getId() == null
                ? "paciente/cadastroPaciente"
                : "paciente/edicaoPaciente";
    }
}