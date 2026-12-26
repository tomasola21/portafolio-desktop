package local.biblioteca;
import local.biblioteca.controller.BibliotecaController;
import local.biblioteca.repository.BibliotecaRepository;
import local.biblioteca.view.BibliotecaView;
import javax.swing.*;
public class Main { public static void main(String[] args) { SwingUtilities.invokeLater(() -> { BibliotecaRepository repo = new BibliotecaRepository(); new BibliotecaController(repo, new BibliotecaView()).mostrar(); }); } }
