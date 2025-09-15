import javax.swing.JFrame;

public class Main
{

  public static void main(String[] args)
  {
    JFrame frame = new JFrame("Change Colors");
    frame.setDefaultCloseOperation(3);
    frame.getContentPane().add(new TwoButtonsPanel(700,700));
    frame.pack();
    frame.setVisible(true);

  }

}
