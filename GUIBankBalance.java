import javax.swing.JFrame; 
import javax.swing.JPanel; 
import javax.swing.JLabel; 
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GUIBankBalance extends JFrame implements ActionListener {

	private BankAccount account = new BankAccount(); 
	private JTextField balanceField; 
	private JTextField amountField; 
	private JLabel currentBalanceLabel; 
	private JButton setBalanceButton; 
	private JButton depositButton; 
	private JButton withdrawButton; 
	private JButton displayButton; 
	
	public GUIBankBalance() 
	{ 
		final int F_WIDTH = 400; 
		final int F_HEIGHT = 250; 
		
		setSize(F_WIDTH, F_HEIGHT); 
		
		setTitle("Bank App");
				
		JPanel mypanel = new JPanel(); 
		JLabel balanceLabel = new JLabel("Initial Balance:"); 
		balanceField = new JTextField(10); 
	    setBalanceButton = new JButton("Set Balance");
		
		JLabel amountLabel = new JLabel("Enter Amount to Deposit/Withdraw:");
		amountField = new JTextField(10);
		
		depositButton = new JButton("Deposit");
		withdrawButton = new JButton("Withdraw");
		displayButton = new JButton("Show Balance");
		
		currentBalanceLabel = new JLabel("Current Balance: $0.00");
		
		setBalanceButton.addActionListener(this);
		depositButton.addActionListener(this);
		withdrawButton.addActionListener(this);
		displayButton.addActionListener(this);
		
		mypanel.add(balanceLabel); 
		mypanel.add(balanceField); 
		mypanel.add(setBalanceButton);
		mypanel.add(amountLabel);
		mypanel.add(amountField);
		mypanel.add(depositButton);
		mypanel.add(withdrawButton);
		mypanel.add(displayButton);
		mypanel.add(currentBalanceLabel);
		
		
		add(mypanel);
	}
	
	@Override 
	
	public void actionPerformed(ActionEvent event) 
	{ 
		String userInput; 
		double amount; 
		
		if (event.getSource() == setBalanceButton) 
		{
		
			userInput = balanceField.getText(); 
			amount = Double.parseDouble(userInput); 
			account.setBalance(amount); 
		} 
		else if (event.getSource() == depositButton)
		{
			userInput = amountField.getText(); 
			amount = Double.parseDouble(userInput); 
			account.deposit(amount);
			
		} 
		else if (event.getSource() == withdrawButton)
		{ 
			userInput = amountField.getText(); 
			amount = Double.parseDouble(userInput); 
			account.withdrawal(amount);
		}
			
			
			currentBalanceLabel.setText("Current Balance: $" + account.getBalance());
	} 
	
	public static void main(String[] args) 
	{ 
		GUIBankBalance myframe = new GUIBankBalance();
		
		myframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		myframe.setVisible(true); 
	} 
}
