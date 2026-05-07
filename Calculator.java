import  java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//JFrame class for GUI , Acction Listener is interface so we are using impliments
public class Calculator extends JFrame implements ActionListener{
  JTextField textField;
  JButton[] numberButtons = new JButton[10]; //10 number buttton ki array
  JButton[]functionButtons = new JButton[8]; //8 function button functionality ke liye

  //button variable add karo , yaha variable define ke rahe hai
  JButton addButton, subButton, mulButton, divButton;
  JButton decButton, eqButton, delButton, clrButton;

  JPanel panel; //panel, frame h jisme add karenge, grinnd view mai

  Font myFont = new Font("Arial", Font.BOLD, 30); // fontstyle, fontType(BOLD), number(Kitna bold karna hai)

  double num1 = 0, num2= 0, result = 0; //calculation wale variable intialize krdite h, double h kyuki divide use karne mai decimal aa sakta hai
  char operator; //+,-,/,* konse operation perform krna h yeh voh save karega

    //advanced constructor
    

  Calculator(){
    setTitle("Select-Calculator"); // jo frame open hoga uska title
    setSize(420,550); //frame ka size
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // defaul close, jo top right mai clsoe option dikhta hai uske liye hai
    setLayout(null); //automatic layout uthana nahi ahi library se

    textField = new JTextField();
    textField.setBounds(50,25,300,50); // setbounds btata h ki texxtfield dimension rectangle type rahegi
    textField.setFont(myFont); //upar jo font declare kiya tha vo use hoga textfield mai
    textField.setEditable(false); // edit ni hoga sirf use hoga
    add(textField); //frame mai add kro textfield ko

    addButton = new JButton("+");//buttton ko initializee kro with value
    subButton = new JButton("-"); // value character symbol hoga
    divButton = new JButton("/");
    mulButton = new JButton("*");

    decButton = new JButton(".");//decimal
    eqButton = new JButton("="); //is eqalu to
    delButton = new JButton("Del"); // jo bhi karna hai usko delete krne ke liye
    clrButton = new JButton("Clear"); //sub clear krne ke liye

    functionButtons[0] = addButton;
    functionButtons[1] = subButton;
    functionButtons[2] = mulButton;
    functionButtons[3] = divButton;
    functionButtons[4] = decButton;
    functionButtons[5] = eqButton;
    functionButtons[6] = delButton;
    functionButtons[7] = clrButton;

    //buttons add krne ke liye loop
    for(int i = 0; i < 8; i++){
        functionButtons[i].addActionListener(this);
        functionButtons[i].setFont(myFont);
        functionButtons[i].setFocusable(false);//normal webpage me jisw hover karte hai
    }
    
    //number button add karne ka for loop
    for(int i = 0; i < 10; i++){
      numberButtons[i] = new JButton(String.valueOf(i)); //0 to 9 h 
      numberButtons[i].addActionListener(this);
      numberButtons[i].setFont(myFont);
      numberButtons[i].setFocusable(false);


    }

    delButton.setBounds(50,430,145,50);
    clrButton.setBounds(205,430,145,50);

    add(delButton); //button ji diemsion set keke frame mai add karo
    add(clrButton);

    panel = new JPanel();
    panel.setBounds(50,100,300,300);//panel ko initialize jro
    panel.setLayout(new GridLayout(4,4,10,10)); // panel ka view hoga

    //panel mai button add kro

    panel.add(numberButtons[1]);
    panel.add(numberButtons[2]);
    panel.add(numberButtons[3]);
    panel.add(addButton);

    panel.add(numberButtons[4]);
    panel.add(numberButtons[5]);
    panel.add(numberButtons[6]);
    panel.add(subButton);

    panel.add(numberButtons[7]);
    panel.add(numberButtons[8]);
    panel.add(numberButtons[9]);
    panel.add(mulButton);

    panel.add(decButton);
    panel.add(numberButtons[0]);
    panel.add(eqButton);
     panel.add(divButton);

     add(panel); // poore panel ko frame mai add karo
     setVisible(true); // abh visibility true h ktuki sare button intitializes karidye hai

  }

  public static void main(String[] args) {
      new Calculator();
  }
  @Override
  public void actionPerformed(ActionEvent e){
    for(int i = 0; i < 10 ; i++){
      if(e.getSource() == numberButtons[i]){
        textField.setText(textField.getText().concat(String.valueOf(i)));
      }
    }

    if(e.getSource() == decButton){
      textField.setText(textField.getText().concat("."));
    }

    if(e.getSource() == addButton){
      num1 = Double.parseDouble(textField.getText());
      operator = '+';
      textField.setText("");
    }


    if(e.getSource() == subButton){
      num1 = Double.parseDouble(textField.getText());
      operator = '-';
      textField.setText("");
    }

    if(e.getSource() == mulButton){
      num1 = Double.parseDouble(textField.getText());
      operator = '*';
      textField.setText("");
    }

    if(e.getSource() == divButton){
      num1 = Double.parseDouble(textField.getText());
      operator = '/';
      textField.setText("");
    }

      if(e.getSource() == eqButton){
        num2 = Double.parseDouble(textField.getText());

        switch(operator){
          case '+' : result = num1 + num2; break;
          case '-' : result = num1 - num2; break;
          case '*' : result = num1 * num2; break;
          case '/' : result = num1 / num2; break;
        }

        textField.setText(String.valueOf(result));
        num1 = result;
      }

      if(e.getSource() == clrButton){
        textField.setText("");
      }

      if(e.getSource() == delButton){
        String st = textField.getText();
        textField.setText("");
        for(int i = 0; i < st.length()-1 ; i++){
          textField.setText(textField.getText()+st.charAt(i));
        }
      }
  }
}
