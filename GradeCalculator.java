import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class GradeCalculator
{
public static void main(String args[])
{
JFrame f=new JFrame("Student Grade Calculator");
f.setSize(600,600);
JLabel l1=new JLabel("Sri Vivekanda High School");
l1.setForeground(Color.ORANGE);
l1.setFont(new Font("Algerian",Font.BOLD,30));
l1.setBounds(10,10,500,30);

JLabel l2=new JLabel("Telugu");
JLabel l3=new JLabel("Hindi");
JLabel l4=new JLabel("English");
JLabel l5=new JLabel("Maths");
JLabel l6=new JLabel("Science");
JLabel l7=new JLabel("Social");
JLabel l8=new JLabel("Total");
JLabel l9=new JLabel("Average %");
JLabel l10=new JLabel("Student ID");
JLabel l11=new JLabel("Student Name");
JLabel l12=new JLabel("Grade");
JButton b1=new JButton("Calculate");
JButton b2=new JButton("Clear");


JTextField t1=new JTextField();
JTextField t2=new JTextField();
JTextField t3=new JTextField();
JTextField t4=new JTextField();
JTextField t5=new JTextField();
JTextField t6=new JTextField();
JTextField t7=new JTextField();
JTextField t8=new JTextField();
JTextField t9=new JTextField();
JTextField t10=new JTextField();
JTextField t11=new JTextField();
JTextField t12=new JTextField();



l2.setBounds(30,90,100,30);
t1.setBounds(80,90,100,30);
l3.setBounds(240,90,100,30);
t2.setBounds(280,90,100,30);
l4.setBounds(30,140,100,30);
t3.setBounds(80,140,100,30);
l5.setBounds(240,140,100,30);
t4.setBounds(280,140,100,30);
l6.setBounds(30,200,100,30);
t5.setBounds(80,200,100,30);
l7.setBounds(240,200,100,30);
t6.setBounds(280,200,100,30);
l8.setBounds(30,250,100,30);
t7.setBounds(80,250,100,30);
l9.setBounds(210,250,100,30);
t8.setBounds(280,250,150,30);
l10.setBounds(20,50,100,30);
t9.setBounds(80,50,100,30);
l11.setBounds(190,50,100,30);
l12.setBounds(30,300,100,30);
t11.setBounds(80,300,100,30);
t10.setBounds(280,50,100,30);
t12.setBounds(100,430,200,80);
b1.setBounds(60,350,100,30);
b2.setBounds(290,350,100,30);


b1.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e)
{

int s_id = Integer.parseInt(t9.getText()); 
String name = t10.getText();  
double tel = Double.parseDouble(t1.getText()); 
double hin = Double.parseDouble(t2.getText()); 
double eng = Double.parseDouble(t3.getText()); 
double mat = Double.parseDouble(t4.getText()); 
double sci = Double.parseDouble(t5.getText());
double soc = Double.parseDouble(t6.getText());


double total = tel + hin + eng + mat + sci+ soc;
t7.setText("" + total); 
  

double per = (total / 600) * 100; 
t8.setText("" + per); 
String grade = null; 
  

if (per > 90) { 
    grade = "A+"; 
} else if ((per > 85) && (per < 90)) { 
    grade = "A"; 
} else if ((per > 80) && (per < 85)) { 
    grade = "B"; 
} else if ((per > 70) && (per < 80)) { 
    grade = "C"; 
} else if ((per > 60) && (per < 70)) { 
    grade = "D"; 
} else if ((per > 50) && (per < 60)) { 
    grade = "E"; 
} 
else if(per<50){
    grade="F";
}
t11.setText(""+grade);
t12.setText("Tot:" +total+  "   "+"Avg%" +per+  "   "+"Grade:" +grade);

}
});




b2.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent e)
{
           
t1.setText("");
t2.setText("");
t3.setText("");
t4.setText("");
t5.setText("");
t6.setText("");
t7.setText("");
t8.setText("");
t9.setText("");
t10.setText("");
t11.setText("");
t12.setText("");

}
     
});


  








f.add(l1);
f.add(l2);
f.add(l3);
f.add(l4);
f.add(l5);
f.add(l6);
f.add(l7);
f.add(l8);
f.add(l9);
f.add(l10);
f.add(l11);
f.add(l12);
f.add(t1);
f.add(t2);
f.add(t3);
f.add(t4);
f.add(t5);
f.add(t6);
f.add(t7);
f.add(t8);
f.add(t9);
f.add(t10);
f.add(t11);
f.add(t12);
f.add(b1);
f.add(b2);




f.setLayout(null);
f.setVisible(true);
}
}