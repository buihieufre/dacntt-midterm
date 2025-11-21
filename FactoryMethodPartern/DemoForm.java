import javax.swing.*;
import java.awt.*;

public class DemoForm extends JFrame {
    private JPanel panel1;
    private JTextField name;
    private JTextField price;
    private JTextField address;
    private JButton registerButton;
    private JButton enterAgainButton;

    public DemoForm() {
        super("Đăng ký sản phẩm");
//        initComponents();
        registerButton.addActionListener(e -> handleRegister());
        enterAgainButton.addActionListener(e -> clearFields());
        setContentPane(panel1);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // private void initComponents() {
    //     panel1 = new JPanel(new GridBagLayout());
    //     GridBagConstraints gbc = new GridBagConstraints();
    //     gbc.insets = new Insets(5, 5, 5, 5);
    //     gbc.fill = GridBagConstraints.HORIZONTAL;

    //     name = new JTextField(20);
    //     price = new JTextField(20);
    //     address = new JTextField(20);
    //     registerButton = new JButton("Đăng ký");
    //     enterAgainButton = new JButton("Nhập lại");

    //     addRow(panel1, gbc, 0, "Tên sản phẩm:", name);
    //     addRow(panel1, gbc, 1, "Giá:", price);
    //     addRow(panel1, gbc, 2, "Địa chỉ:", address);

    //     JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    //     buttonPanel.add(enterAgainButton);
    //     buttonPanel.add(registerButton);

    //     gbc.gridx = 0;
    //     gbc.gridy = 3;
    //     gbc.gridwidth = 2;
    //     panel1.add(buttonPanel, gbc);

    //     registerButton.addActionListener(e -> handleRegister());
    //     enterAgainButton.addActionListener(e -> clearFields());
    // }


    private void handleRegister() {
        String productName = name.getText().trim();
        String productPrice = price.getText().trim();
        String productAddress = address.getText().trim();

        if (productName.isEmpty() || productPrice.isEmpty() || productAddress.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin.", "Thiếu dữ liệu", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String message = String.format(
                "Tên sản phẩm: %s%nGiá: %s%nĐịa chỉ: %s",
                productName, productPrice, productAddress
        );
        JOptionPane.showMessageDialog(this, message, "Thông tin đã nhập", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearFields() {
        name.setText("");
        price.setText("");
        address.setText("");
        name.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DemoForm::new);
    }
}
