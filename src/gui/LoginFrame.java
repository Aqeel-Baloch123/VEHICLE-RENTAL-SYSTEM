package gui;
import exceptions.*;
import services.*;
import javax.swing.*;
import java.awt.event.*;
public class LoginFrame extends BaseFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton loginButton;
    private JButton clearButton;
    private JButton exitButton;

    private RentalService rentalService;
    private AdminService adminService;
    private VehicleService vehicleService;
    private CustomerService customerService;

    public LoginFrame(AdminService adminService, VehicleService vehicleService, CustomerService customerService
            , RentalService rentalService) {
        super("Vehicle Rental System - Login", 420, 300);
        this.adminService = adminService;
        this.vehicleService = vehicleService;
        this.customerService = customerService;
        this.rentalService = rentalService;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        addLabel("Vehicle Rental Management System", 95, 20, 260, 25);
        addLabel("Admin Login", 165, 50, 100, 25);
        addLabel("Username:",50,95,80,25);
        txtUsername = addTextField(140,95,220,28);
        addLabel("Password:",50,140,80,25);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(140,140,220,28);
        add(txtPassword);
        loginButton = addButton("Login",50,200,100,32);
        clearButton = addButton("Clear",160,200,100,32);
        exitButton = addButton("Exit",270,200,90,32);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());
                try{
                    adminService.login(username,password);
                    new DashboardFrame(vehicleService,customerService,rentalService);
                    dispose();
                }
                catch (InvalidLoginException ex){
                    showMessage(ex.getMessage());
                }
            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtUsername.setText("");
                txtPassword.setText("");
            }
        });
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }
}