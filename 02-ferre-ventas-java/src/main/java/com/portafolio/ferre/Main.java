package com.portafolio.ferre;

import com.portafolio.ferre.controller.VentaController;
import com.portafolio.ferre.repository.Database;
import com.portafolio.ferre.view.VentaView;
import javax.swing.SwingUtilities;

public final class Main {
    private Main() { }
    public static void main(String[] args) throws Exception {
        Database database = new Database("ferre-ventas.sqlite3");
        database.init();
        SwingUtilities.invokeLater(() -> new VentaView(new VentaController(database)).setVisible(true));
    }
}
