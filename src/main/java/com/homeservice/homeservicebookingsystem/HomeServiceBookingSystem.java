
package com.homeservice.homeservicebookingsystem;

import com.homeservice.homeservicebookingsystem.view.HomeFrame;
import javax.swing.SwingUtilities;

public class HomeServiceBookingSystem {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new HomeFrame();
        });

    }

}
