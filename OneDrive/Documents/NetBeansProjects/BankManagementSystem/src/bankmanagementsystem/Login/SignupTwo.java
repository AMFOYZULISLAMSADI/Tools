package bankmanagementsystem.login;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener{
    JLabel additionalDetails, religionLabel, catagoryLabel, incomeLabel, educationLabel, qualificationLabel, occupationLabel, pan;
    JLabel aadharnumber, seniorcitizen, existigAccountLabel;
    JTextField panTextField, aadharTextField;
    JRadioButton syes, sno, eyes, eno;
    JButton next;
    JComboBox religion, category, income, education, occupation;
    ButtonGroup seniorgroup, existingAcountGroup;
    String formno;
    
    SignupTwo(String formno){
        this.formno = formno;
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        
        
        additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Railway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);
        
        religionLabel = new JLabel("Religion:");
        religionLabel.setFont(new Font("Railway", Font.BOLD, 20));
        religionLabel.setBounds(100, 140, 100, 30);
        add(religionLabel);
        
        String valReligion[] = {"Islam", "Hindu", "Christian", "Buddha", "Other"};
        religion = new JComboBox(valReligion);
        religion.setBounds(300, 140, 400,30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
        catagoryLabel = new JLabel("Category");
        catagoryLabel.setFont(new Font("Railway", Font.BOLD, 20));
        catagoryLabel.setBounds(100, 190, 200, 30);
        add(catagoryLabel);
        
        String valcatagory[] = {"General", "OBC", "SC", "ST", ""};
        category = new JComboBox(valcatagory);
        category.setBounds(300, 190, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);
        
        incomeLabel = new JLabel("Income");
        incomeLabel.setFont(new Font("Railway", Font.BOLD, 20));
        incomeLabel.setBounds(100, 240, 200, 30);
        add(incomeLabel);
        
        String incomecategory[] = {"Null", "< 1,50,000", "< 2,50,000", "< 5,00,000", "Upto 10,00,000"};
        income = new JComboBox(incomecategory);
        income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);
        
        
        educationLabel = new JLabel("Educational:");
        educationLabel.setFont(new Font("Railway", Font.BOLD, 20));
        educationLabel.setBounds(100, 290, 200, 30);
        add(educationLabel);       
        
        qualificationLabel = new JLabel("Qualification:");
        qualificationLabel.setFont(new Font("Railway", Font.BOLD, 20));
        qualificationLabel.setBounds(100, 315, 200, 30);
        add(qualificationLabel);
        
        String educationvalues[] = {"Non-Graduate", "Graduate", "Post Graduation", "Doctrate", "Others"};
        education = new JComboBox(educationvalues);
        education.setBounds(300, 315, 400, 30);
        education.setBackground(Color.WHITE);
        add(education);
        
        
        occupationLabel = new JLabel("Occupation:");
        occupationLabel.setFont(new Font("Railway", Font.BOLD, 20));
        occupationLabel.setBounds(100, 390, 200, 30);
        add(occupationLabel);
        
        String occupationvalues[] = {"Salaried", "Self-Employed", "Businessman", "Student", "Retired", "Others"};
        occupation = new JComboBox(occupationvalues);
        occupation.setBounds(300, 390, 400, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);
        
        
        pan = new JLabel("NID Number:");
        pan.setFont(new Font("Railway", Font.BOLD, 20));
        pan.setBounds(100, 440, 200, 30);
        add(pan);
        
        panTextField = new JTextField();
        panTextField.setFont(new Font("Railway", Font.BOLD, 14));
        panTextField.setBounds(300, 440, 400,30);
        add(panTextField);
        
        aadharnumber = new JLabel("Holding Number:");//Aadhar
        aadharnumber.setFont(new Font("Railway", Font.BOLD, 20));
        aadharnumber.setBounds(100, 490, 200, 30);
        add(aadharnumber);
                
        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Railway", Font.BOLD, 14));
        aadharTextField.setBounds(300, 490, 400,30);
        add(aadharTextField);
        
        seniorcitizen = new JLabel("Senior Citizen:");
        seniorcitizen.setFont(new Font("Railway", Font.BOLD, 20));
        seniorcitizen.setBounds(100, 540, 200, 30);
        add(seniorcitizen);
        
        
        syes = new JRadioButton("Yes");
        syes.setBounds(300, 540, 100, 30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setBounds(450, 540, 100, 30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        seniorgroup = new ButtonGroup();
        seniorgroup.add(syes);
        seniorgroup.add(sno);
        
                       
        //stateTextField = new JTextField();
        //stateTextField.setFont(new Font("Railway", Font.BOLD, 14));
        //stateTextField.setBounds(300, 540, 400,30);
        //add(stateTextField);
        
        existigAccountLabel = new JLabel("Existing Account:");
        existigAccountLabel.setFont(new Font("Railway", Font.BOLD, 20));
        existigAccountLabel.setBounds(100, 590, 200, 30);
        add(existigAccountLabel);
        
        
        eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 590, 100, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setBounds(450, 590, 100, 30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        existingAcountGroup = new ButtonGroup();
        existingAcountGroup.add(eyes);
        existingAcountGroup.add(eno);
        
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Railway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);
                
        getContentPane().setBackground(Color.white);
        
        setSize(850, 800);
        setLocation(350, 10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        String sreligion = (String)religion.getSelectedItem();
        String scategory = (String)category.getSelectedItem();
        String sincome = (String)income.getSelectedItem();
        String seducation = (String)education.getSelectedItem();
        String soccupation = (String)occupation.getSelectedItem();
        String seniorcitizen = null;
        if(syes.isSelected()){
            seniorcitizen = "Yes";
        }
        else if(sno.isSelected()){
            seniorcitizen = "No";
        }
        
        String existingaccount = null;
        
        if(eyes.isSelected()){
            existingaccount = "Yes";
        }
        else if(eno.isSelected()){
            existingaccount = "No";
        }
        
        String span = panTextField.getText();
        String saadhar = aadharTextField.getText();
        
        try{
               Conn c = new Conn();
               String query = "insert into signuptwo values('"+formno+"', '"+sreligion+"', '"+scategory+"', '"+sincome+"', '"+seducation+"', '"+soccupation+"', '"+span+"', '"+saadhar+"', '"+seniorcitizen+"', '"+existingaccount+"')";
               c.s.executeUpdate(query);
               
               setVisible(false);
               new SignupThree(formno).setVisible(true);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public static void main(String[] args){
        new SignupTwo("");
    }
}



