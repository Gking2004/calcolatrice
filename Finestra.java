import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.text.DecimalFormat;
public class Finestra extends JFrame implements WindowListener,ActionListener{
JPanel p=new JPanel();
JPanel pText=new JPanel();
JPanel pMain=new JPanel();
JTextField text=new JTextField(10);
JButton[] buttons= new JButton[10];
JButton add=new JButton("+");
JButton sub=new JButton("-");
JButton multi=new JButton("*");
JButton div=new JButton("/");
JButton equal=new JButton("=");
JButton dot=new JButton(".");
JButton canc=new JButton("c");
Double val1=0.00;
Double val2=0.00;
String op="";
String op2="";
Double result;
boolean insert=false;
  public Finestra(String s){
    super(s);
    pMain.setLayout(new GridLayout(2,1));
    p.setLayout(new GridLayout(4,4));
    text.setEditable(false);
    text.setBounds(10,10,270,30);
    pText.add(text);
    canc.addActionListener(this);
    pText.add(canc);
    dot.addActionListener(this);
    add.addActionListener(this);
    sub.addActionListener(this);
    multi.addActionListener(this);
    div.addActionListener(this);
    equal.addActionListener(this);
    buttons=addButtons();
    for(int i=1;i<10;i++){
    if(i==4){
      p.add(add); 
      p.add(buttons[i]);
    }else if(i==7){
     p.add(sub);
      p.add(buttons[i]);
}else{
    p.add(buttons[i]);
    }
    }
  p.add(multi);
  p.add(dot);
  p.add(buttons[0]);
      p.add(div);
    p.add(equal);
  pMain.add(pText);
  pMain.add(p);
  this.addWindowListener(this);
  this.add(pMain);
  }
  private JButton[] addButtons(){
    JButton[] button=new JButton[10];
    for(int i=0;i<10;i++){
      button[i]=new JButton(String.valueOf(i));
      button[i].addActionListener(this);
    }
  return button;
  }
   public void windowIconified(WindowEvent e){
    }
    public void windowDeiconified(WindowEvent e){}
    public void windowActivated(WindowEvent e){}
    public void windowDeactivated(WindowEvent e){}
    public void windowOpened(WindowEvent e){}
    public void windowClosed(WindowEvent e){
    }
    public void windowClosing(WindowEvent e){
        System.exit(0);
    }
public void actionPerformed(ActionEvent a){
    switch(a.getActionCommand()){
case "0":
       text.setText(text.getText()+"0");
        break;
      case "1":
         text.setText(text.getText()+"1");
        break;
      case "2":
         text.setText(text.getText()+"2");
        break;
      case "3":
         text.setText(text.getText()+"3");
        break;
      case "4":
        text.setText(text.getText()+"4");
        break;
      case "5":
          text.setText(text.getText()+"5");
        break;
      case "6":
          text.setText(text.getText()+"6");
        break;
      case "7":
          text.setText(text.getText()+"7");
        break;
      case "8":
          text.setText(text.getText()+"8");
        break;
      case "9":
        text.setText(text.getText()+"9");
        break;
      case "+":
        op="+";
        if(insert){
          val2=Double.parseDouble(text.getText());
        if(op2=="+"){
  result=val1+val2;
        }else if(op2=="-"){
          result=val1-val2;
        }else if(op2=="*"){
      result=val1*val2;
        }else{
  result=val1/val2;
        }
    text.setText("");
        text.setText(new DecimalFormat("##.##").format(result));
        val1=result;
          text.setText("");
           op2="+";
        }else{
        val1=Double.parseDouble(text.getText());
        text.setText("");
        insert=true; 
          op2="+";
          }
        break;
      case "-":
         op="-";
          if(insert){
          val2=Double.parseDouble(text.getText());
        if(op2=="+"){
  result=val1+val2;
        }else if(op2=="-"){
          result=val1-val2;
        }else if(op2=="*"){
      result=val1*val2;
        }else{
  result=val1/val2;
        }
    text.setText("");
        text.setText(new DecimalFormat("##.##").format(result));
        val1=result;
          text.setText(""); 
             op2="-";
        }else{
        val1=Double.parseDouble(text.getText());
       
        text.setText("");
          insert=true;
            op2="-";
          }
        break;
      case "*":
        op="*";
          if(insert){
          val2=Double.parseDouble(text.getText());
        if(op2=="+"){
  result=val1+val2;
        }else if(op2=="-"){
          result=val1-val2;
        }else if(op2=="*"){
      result=val1*val2;
        }else{
  result=val1/val2;
        }
    text.setText("");
        text.setText(new DecimalFormat("##.##").format(result));
        val1=result;
          text.setText("");
            op2="*";
        }else{
        val1=Double.parseDouble(text.getText());
       
        text.setText("");
          insert=true; 
            op2="*";
          }
        break;
      case "/":
         op="/";
          if(insert){
          val2=Double.parseDouble(text.getText());
        if(op2=="+"){
  result=val1+val2;
        }else if(op2=="-"){
          result=val1-val2;
        }else if(op2=="*"){
      result=val1*val2;
        }else{
  result=val1/val2;
        }
    text.setText("");
        text.setText(new DecimalFormat("##.##").format(result));
        val1=result;
          text.setText("");
             op2="/";
        }else{
        val1=Double.parseDouble(text.getText());
       
        text.setText("");
          insert=true; 
            op2="/";
          }
        break;
      case "=":

          
        if(text.getText().equals("")){
          val2=val1;
        }else{
        val2=Double.parseDouble(text.getText());
          }
        if(op=="+"){
  result=val1+val2;
        }else if(op=="-"){
          result=val1-val2;
        }else if(op=="*"){
      result=val1*val2;
        }else{
  result=val1/val2;
        }
    text.setText("");
        text.setText(new DecimalFormat("##.##").format(result));
        val1=result;
        insert=false;
  break;
      case ".":
        text.setText(text.getText()+".");
  break;
     case "c":
        text.setText("");
        val1=0.00;
        val2=0.00;
    }
}
}