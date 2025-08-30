import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class ShutdowScheduler extends JFrame {

    private final JRadioButton byDateTimeRadio = new JRadioButton("Por horario (data/hora;");
    private final JRadioButton byCountdownRadio = new JRadioButton("Por contagem (minutos).");

    private final JSpinner dateTimeSpinner;
    private final JSpinner minutesSpinner;

    private JButton scheduleBtn = new JButton("Agendar");
    private JButton cancelBtn = new JButton("canelar");
    private JButton shutdownNowBtn = new JButton("Desligar agora");
    private JLabel statusLabel = new JLabel ("Status: pronto!");

    private final Timer uiTimer;
    private Long scheduledEpochMillis = null;


    //construtor: definiçao da tela
    public ShutdowScheduler() {
        super("Agendador de Desligamento");

        if(!isWindows()){
            JOptionPane.showMessageDialog(this,
                    "Este progama roda apenas no windows",
                    "seu sistema não e suportado", JOptionPane.WARNING_MESSAGE

                    );
        }

        //Spinner da data/hora
        Date initial = new Date(System.currentTimeMillis() + 10 * 60 * 1000L);
        SpinnerDateModel dateModel = new SpinnerDateModel(initial, null, null, Calendar.MINUTE);
        dateTimeSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateTimeSpinner, "dd/MM/yyyy HH:mm:ss");
        dateTimeSpinner.setEditor(dateEditor);

        //Spinner de contagem (minutos)
        SpinnerNumberModel minutesModel = new SpinnerNumberModel(15,1,5256000,1);
        minutesSpinner = new JSpinner(minutesModel);

        ButtonGroup group = new ButtonGroup();
        group.add(byDateTimeRadio);
        group.add(byCountdownRadio);
        //Painel de moto
        JPanel modelPanel = new JPanel(new GridLayout(0,  1,8,8));
        modelPanel.setBorder(new TitledBorder( "MOdo de agendamento"));
        modelPanel.add(byDateTimeRadio);
        modelPanel.add(byCountdownRadio);
        //painel de paramentros
        JPanel paramsPanel = new JPanel(new GridBagLayout());
        paramsPanel.setBorder(new TitledBorder("Parametros"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.gridx = 0;c.gridy = 0; c.anchor = GridBagConstraints.LINE_END;
        paramsPanel.add(dateTimeSpinner, c);

        //Timer
        uiTimer = new Timer(1000,e-> System.out.println("Teste"));
        uiTimer.start();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(560,240);
        setLocationRelativeTo(null);
    }
    private boolean isWindows(){
        String os = System.getProperty("Os nomes","").toLowerCase();
        return os.contains("win");
    }
    //Execução do programa: lançar a "janela"
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->{
            new ShutdowScheduler().setVisible(true);
        });
    }
}