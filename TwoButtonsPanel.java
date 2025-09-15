import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TwoButtonsPanel extends JPanel
{
  private int w,h;
  private JButton blue, red, green;
  private JLabel label;
  private JPanel buttonPanel;
  private Color color;

  public TwoButtonsPanel(int w, int h)
  {
    this.w = w;
    this.h = h;
    blue = new JButton("Blue");
    red = new JButton("Red");
    green=new JButton("Green");

    //we need to create an object for ButtonListener and add it to both JButtons

    ButtonListener BL = new ButtonListener();
    blue.addActionListener(BL);
    red.addActionListener(BL);
    green.addActionListener(BL);

    label = new JLabel("Push a button");
    buttonPanel = new JPanel();
    buttonPanel.setPreferredSize(new Dimension(200,65));
    buttonPanel.setBackground(Color.white);
    buttonPanel.add(blue);
    buttonPanel.add(red);
    buttonPanel.add(green);

    this.setPreferredSize(new Dimension(200,80));
    this.setBackground(Color.white);
    this.add(label);
    this.add(buttonPanel);
  }

  private class ButtonListener implements ActionListener
  {

    @Override
    public void actionPerformed(ActionEvent e)
    {
      if(e.getSource() == blue)
      {
        label.setText("Blue");
        buttonPanel.setBackground(Color.blue);
      }
      if(e.getSource()==red)
      {
        label.setText("Red");
        buttonPanel.setBackground(Color.red);
      }
      if(e.getSource()==green)
      {
        label.setText("Green");
        buttonPanel.setBackground(Color.green);
      }

    }

  }
}
