package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame implements ActionListener {

    JButton flightDetails, customerDetails, bookFlight,
            journeyDetails, ticketCancellation, boardingPass;

    public HomePage() {
        setLayout(null);

        // Background Image
        ImageIcon i1 = new ImageIcon("/Users/nikhilattri/NetBeansProjects/AirlineManagementSystem/src/main/java/airlinemanagementsystem/icons/front.jpg");

        Image i2 = i1.getImage().getScaledInstance(
                Toolkit.getDefaultToolkit().getScreenSize().width,
                Toolkit.getDefaultToolkit().getScreenSize().height,
                Image.SCALE_SMOOTH
        );

        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(0, 0,
                Toolkit.getDefaultToolkit().getScreenSize().width,
                Toolkit.getDefaultToolkit().getScreenSize().height);

        add(image);

        // ✨ Heading with Glow Effect
       JLabel heading = new JLabel("WELCOME TO GO INDIA AIRLINE") {
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        FontMetrics fm = g2.getFontMetrics();
        int x = 0;
        int y = fm.getAscent(); // ✅ auto correct vertical position

        // Glow
        g2.setColor(new Color(255, 255, 255, 80));
        g2.setFont(getFont());
        g2.drawString(getText(), x + 4, y + 2);

        // Main text
        g2.setColor(Color.WHITE);
        g2.drawString(getText(), x, y);

        g2.dispose();
    }
};

heading.setBounds(280, 70, 1300, 70); // slightly taller
heading.setFont(new Font("PHOSPHATE", Font.BOLD, 70));
image.add(heading);

        // Layout (slightly bigger buttons)
        int width = 250;
        int height = 95;
        int gapX = 65;
        int gapY = 50;

        int startX = 310;
        int startY = 220;

        // Row 1
        flightDetails = createButton("Flight Details");
        flightDetails.setBounds(startX, startY, width, height);
        image.add(flightDetails);

        customerDetails = createButton("Add Customer");
        customerDetails.setBounds(startX + width + gapX, startY, width, height);
        image.add(customerDetails);

        bookFlight = createButton("Book Flight");
        bookFlight.setBounds(startX + 2 * (width + gapX), startY, width, height);
        image.add(bookFlight);

        // Row 2
        journeyDetails = createButton("Journey Details");
        journeyDetails.setBounds(startX, startY + height + gapY, width, height);
        image.add(journeyDetails);

        ticketCancellation = createButton("Cancel Ticket");
        ticketCancellation.setBounds(startX + width + gapX, startY + height + gapY, width, height);
        image.add(ticketCancellation);

        boardingPass = createButton("Boarding Pass");
        boardingPass.setBounds(startX + 2 * (width + gapX), startY + height + gapY, width, height);
        image.add(boardingPass);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    // 🤍 Glass Button
    private JButton createButton(String text) {

        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                // Shadow
                g2.setColor(new Color(0, 0, 0, 40));
                g2.fillRoundRect(4, 6, getWidth() - 8, getHeight() - 8, 35, 35);

                // Glass background
                if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 255, 255, 210));
                } else {
                    g2.setColor(new Color(255, 255, 255, 180));
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 35, 35);

                g2.dispose();
                super.paintComponent(g);
            }

            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(255, 255, 255, 230));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 35, 35);
                g2.dispose();
            }
        };

        btn.setFont(new Font("KATHEN", Font.BOLD, 20));
        btn.setForeground(new Color(30, 30, 30));

        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.repaint();
            }

            public void mouseExited(MouseEvent e) {
                btn.repaint();
            }
        });

        btn.addActionListener(this);

        return btn;
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == flightDetails) {
            new FlightInfo();

        } else if (ae.getSource() == customerDetails) {
            new CustomerDetails();

        } else if (ae.getSource() == bookFlight) {
            new FlightBooking();

        } else if (ae.getSource() == journeyDetails) {
            new JourneyDetails();

        } else if (ae.getSource() == ticketCancellation) {
            new TicketCancel();

        } else if (ae.getSource() == boardingPass) {
            new BoardingPass();
        }
    }

    public static void main(String[] args) {
        new HomePage();
    }
}