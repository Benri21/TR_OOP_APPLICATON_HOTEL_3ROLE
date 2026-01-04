package hotellagi;

import Controller.Koneksi;
import View.MainDashboardAdm;
import View.MainDashboardRcp;
import View.OnboardingScreen;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.SwingUtilities;

public class HotelLagi {
    public static void main(String[] args) {

        FlatLightLaf.setup();
        Koneksi kn = new Koneksi();
        kn.config();
        
        SwingUtilities.invokeLater(() -> {
            java.awt.EventQueue.invokeLater(() -> new OnboardingScreen().setVisible(true));
        });
    }
}