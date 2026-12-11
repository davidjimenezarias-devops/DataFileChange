/**
 *
 * @author David Jiménez
 */

package com.mycompany.datafilechange;

/*imports necesarios para ejecución del programa*/
import javax.swing.SwingUtilities;
import com.mycompany.datafilechange.entities.CambiadorFechas;

/*imports de la apariencia de dependencia maven flatlaf-intellij-themes*/
import com.formdev.flatlaf.intellijthemes.*;

/*imports de la apariencia de la dependencia maven flatlaf*/
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatLightLaf;

/*imports con la apariencia de windows que vienen por defecto*/
import javax.swing.UIManager;

/**
 *
 * @author David Jiménez
 */
public class Main {

    public static void main(String[] args) {

        try {
            /*Apariencia maven flatlaf*/
            //FlatLightLaf.setup();      // Claro
            //FlatDarkLaf.setup();       // Oscuro
            //FlatDarculaLaf.setup();    // Darcula (estilo IntelliJ)
            //FlatIntelliJLaf.setup();   // IntelliJ Claro

            /*Apariencia maven flatlaf-intellij-themes*/
            //FlatArcIJTheme.setup();
            //FlatDraculaIJTheme.setup();
            //FlatMonokaiProIJTheme.setup();
            //FlatNordIJTheme.setup();
            //FlatGruvboxDarkHardIJTheme.setup();

            /*Apariencia de windows, no hace falta imports*/
            //UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            //UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");

            /*Apariencia de maven jtattoo*/
            //UIManager.setLookAndFeel("com.jtattoo.plaf.aluminium.AluminiumLookAndFeel");
            //UIManager.setLookAndFeel("com.jtattoo.plaf.aero.AeroLookAndFeel");
            UIManager.setLookAndFeel("com.jtattoo.plaf.mcwin.McWinLookAndFeel");

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Ejecutar la interfaz gráfica en el hilo correcto
        SwingUtilities.invokeLater(() -> {
            new CambiadorFechas().setVisible(true);

         });
    }
}
