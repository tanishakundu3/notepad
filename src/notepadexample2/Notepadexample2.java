package notepadexample2;

import java.awt.*;
import javax.swing.*;
import java.awt.MenuBar;
import java.awt.event.KeyEvent;
import java.awt.event.*;
import java.awt.MenuShortcut;
import java.awt.event.TextListener.*;
import java.awt.event.TextEvent.*;
import java.awt.print.PrinterJob;
import java.util.Date;
import java.awt.print.*;
import javax.swing.JOptionPane;
import java.io.*;
import java.net.URI;
import javax.swing.JTextArea.*;
import java.awt.Frame;
import java.awt.TextArea;
import java.util.Locale;
import javax.swing.JColorChooser;
//----------------Font Dialog class--------------

class FontDialog extends JDialog implements ActionListener {

    Choice fontChoice, styleChoice, sizeChoice;
    JButton okBtn;
    JTextArea ta;

    public FontDialog(Frame parent, JTextArea ta) {
        super(parent, "Font", true);
        this.ta = ta;
        System.out.println(ta);
        setLayout(new GridLayout(4, 2));

        //Font name
        add(new Label("Font:"));
        fontChoice = new Choice();
        fontChoice.add("Arial");
        fontChoice.add("Times new Roman");
        fontChoice.add("Calbri");
        add(fontChoice);

        //Style
        add(new Label("Size:"));
        sizeChoice = new Choice();
        sizeChoice.add("12");
        sizeChoice.add("13");
        sizeChoice.add("15");
        sizeChoice.add("18");
        sizeChoice.add("20");
        sizeChoice.add("25");
        sizeChoice.add("30");
        sizeChoice.add("33");
        sizeChoice.add("35");
        sizeChoice.add("45");
        sizeChoice.add("50");
        sizeChoice.add("60");
        add(sizeChoice);

        //Size
        add(new Label("Style:"));
        styleChoice = new Choice();
        styleChoice.add("Plain");
        styleChoice.add("Bold");
        styleChoice.add("Italic");
        add(styleChoice);

        //Button
        okBtn = new JButton("OK");
        add(okBtn);
        okBtn.addActionListener(this);
        setSize(400, 300);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String fontName = fontChoice.getSelectedItem();
        String styleStr = styleChoice.getSelectedItem();
        int size = Integer.parseInt(sizeChoice.getSelectedItem());
        int style = Font.PLAIN;

        if (styleStr.equals("Bold")) {
            style = Font.BOLD;
        } else if (styleStr.equals("Italic")) {
            style = Font.ITALIC;
        }
        ta.setFont(new Font(fontName, style, size));
        dispose();
    }
}

public class Notepadexample2 extends JFrame implements ActionListener {

    String findText = "";
    int lastIndex = 0;
    boolean issaved = true;
    Button okBtn;
    MenuBar menubar = new MenuBar();
    Menu FileMenu = new Menu("File");
    MenuItem item1 = new MenuItem("New", new MenuShortcut(KeyEvent.VK_N));
    MenuItem item2 = new MenuItem("New Window", new MenuShortcut(KeyEvent.VK_N, true));
    MenuItem item3 = new MenuItem("Open", new MenuShortcut(KeyEvent.VK_O));
    MenuItem item4 = new MenuItem("Save", new MenuShortcut(KeyEvent.VK_S));
    MenuItem item5 = new MenuItem("Save as", new MenuShortcut(KeyEvent.VK_S, true));
    MenuItem item6 = new MenuItem("Page Setup");
    MenuItem item7 = new MenuItem("Print", new MenuShortcut(KeyEvent.VK_P));
    MenuItem item8 = new MenuItem("Exit");
    //Edit Menu items
    Menu EditMenu = new Menu("Edit");
    MenuItem undo = new MenuItem("Undo", new MenuShortcut(KeyEvent.VK_Z));
    MenuItem Cut = new MenuItem("Cut", new MenuShortcut(KeyEvent.VK_X));
    MenuItem Copy = new MenuItem("Copy", new MenuShortcut(KeyEvent.VK_C));
    MenuItem Paste = new MenuItem("Paste", new MenuShortcut(KeyEvent.VK_V));
    MenuItem Delete = new MenuItem("Delete", new MenuShortcut(KeyEvent.VK_DELETE));
    MenuItem Searchwithbing = new MenuItem("Search with Bing", new MenuShortcut(KeyEvent.VK_E));
    MenuItem Find = new MenuItem("Find", new MenuShortcut(KeyEvent.VK_F));
    MenuItem Findnext = new MenuItem("Find Next\tF3");
    MenuItem Findprevious = new MenuItem("Find previous\t Shift+F3");
    MenuItem Goto = new MenuItem("Go To", new MenuShortcut(KeyEvent.VK_G));
    MenuItem Replace = new MenuItem("Replace", new MenuShortcut(KeyEvent.VK_H));
    MenuItem Selectall = new MenuItem("Select All", new MenuShortcut(KeyEvent.VK_A));
    MenuItem Time = new MenuItem("Time/Date\tF3");
    //Format Menu
    Menu FormatMenu = new Menu("Format");
    MenuItem WordWrap = new MenuItem("Word Wrap");
    MenuItem Font = new MenuItem("Font");
    MenuItem color = new MenuItem("Font Color");
    MenuItem bgcolor = new MenuItem("BG color");
    //View Menu
    int defaultsize = 14;
    Menu ViewMenu = new Menu("View");
    Menu Zoom = new Menu("Zoom>");
    MenuItem Zoomin = new MenuItem("Zoom in", new MenuShortcut(KeyEvent.VK_PLUS));
    MenuItem Zoomout = new MenuItem("Zoom Out", new MenuShortcut(KeyEvent.VK_MINUS));
    MenuItem Restore = new MenuItem("Restore Default Zoom", new MenuShortcut(KeyEvent.VK_0));
    CheckboxMenuItem StatusbarItem = new CheckboxMenuItem("Status Bar");
    Label statusBar = new Label("Ln1,Col1");
    //Help Menu
    Menu HelpMenu = new Menu("Help");
    MenuItem Viewhelp = new MenuItem("View Help");
    MenuItem Sendfeedback = new MenuItem("Send Feedback");
    MenuItem About = new MenuItem("About Notepad");
    //Add Text Area 
    JTextArea ta = new JTextArea();
    JScrollPane sc = new JScrollPane(ta);

    Notepadexample2() {
        setLayout(new BorderLayout());
        TextArea ta = new TextArea("", 20, 50, TextArea.SCROLLBARS_BOTH);
        setMenuBar(menubar);
        add(ta);
        // menubar.add(EditMenu);
        //menubar.add(ViewMenu);
        //menubar.add(HelpMenu

        menubar.add(FileMenu);
        FileMenu.add(item1);
        FileMenu.add(item2);
        FileMenu.add(item3);
        FileMenu.add(item4);
        FileMenu.add(item5);
        FileMenu.addSeparator();
        FileMenu.add(item6);
        FileMenu.add(item7);
        FileMenu.addSeparator();
        FileMenu.add(item8);

        //Add Edit Menu
        menubar.add(EditMenu);
        EditMenu.add(undo);
        EditMenu.addSeparator();//work like horizontal ruler
        EditMenu.add(Cut);
        EditMenu.add(Copy);
        EditMenu.add(Paste);
        EditMenu.add(Delete);
        EditMenu.addSeparator();
        EditMenu.add(Searchwithbing);
        EditMenu.add(Find);
        EditMenu.add(Findnext);
        EditMenu.add(Findprevious);
        EditMenu.add(Replace);
        EditMenu.add(Goto);
        EditMenu.addSeparator();
        EditMenu.add(Selectall);
        EditMenu.add(Time);

        //Add Format Menu
        menubar.add(FormatMenu);
        FormatMenu.add(WordWrap);
        FormatMenu.add(Font);
        FormatMenu.add(color);
        FormatMenu.add(bgcolor);
        //Add View Menu
        menubar.add(ViewMenu);
        ViewMenu.add(Zoom);
        Zoom.add(Zoomin);
        Zoom.add(Zoomout);
        Zoom.add(Restore);
        ViewMenu.add(StatusbarItem);


        //Add Help Menu
        menubar.add(HelpMenu);
        HelpMenu.add(Viewhelp);
        HelpMenu.add(Sendfeedback);
        HelpMenu.addSeparator();
        HelpMenu.add(About);

        add(sc);
        //Add action listener
        item1.addActionListener(this);
        item2.addActionListener(this);
        item3.addActionListener(this);
        item4.addActionListener(this);
        item5.addActionListener(this);
        item6.addActionListener(this);
        item7.addActionListener(this);
        item8.addActionListener(this);
        Cut.addActionListener(this);
        Copy.addActionListener(this);
        Paste.addActionListener(this);
        Delete.addActionListener(this);
        Selectall.addActionListener(this);
        Time.addActionListener(this);
        Searchwithbing.addActionListener(this);
        Find.addActionListener(this);
        Findprevious.addActionListener(this);
        Findnext.addActionListener(this);
        Replace.addActionListener(this);
        Goto.addActionListener(this);
        Font.addActionListener(this);
        Zoomin.addActionListener(this);
        Zoomout.addActionListener(this);
        color.addActionListener(this);
        bgcolor.addActionListener(this);
        Restore.addActionListener(this);
        Viewhelp.addActionListener(this);
        Sendfeedback.addActionListener(this);
        About.addActionListener(this);
        //StatusbarItem.addActionListener(this);
        add(statusBar, BorderLayout.SOUTH);
        statusBar.setVisible(false);

        // ta.setBounds(0, 0, 1920, 1080);
        //  add(ta);
        //Add textListener for unsaved
        ta.addTextListener(new TextListener() {

            @Override
            public void textValueChanged(TextEvent e) {
                // throw new UnsupportedOperationException("Not supported yet.");
                issaved = false;
            }
        });
    }

    public static void main(String[] args) {
        Notepadexample2 frame = new Notepadexample2();
        frame.setSize(500, 400);
        frame.setVisible(true);
        frame.setTitle("*Untitled-Notepad");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == item1 || e.getSource() == item2 || e.getSource() == item4) {
            if (!issaved) {
                int option = JOptionPane.showConfirmDialog(this, "Do you to save Change?", "Notepad",
                        JOptionPane.YES_NO_CANCEL_OPTION);
                if (option == JOptionPane.YES_OPTION) {

                    JFileChooser fc = new JFileChooser();
                    int save = fc.showSaveDialog(null);
                    if (save == JFileChooser.APPROVE_OPTION) {
                        File file = fc.getSelectedFile();
                        try {
                            FileWriter fw = new FileWriter(file);
                            fw.write(ta.getText());
                            fw.close();
                        } catch (Exception ex) {
                            System.out.println(e);
                        }
                    }
                } else if (option == JOptionPane.NO_OPTION) {
                    ta.setText("");//new file
                } else {
                    return;
                }
            }
        }
        if (e.getSource() == item1) {
            if (!issaved) {
                JOptionPane.showConfirmDialog(this, "Save your file");
            } else {
                ta.setText("");
            }

        }
        if (e.getSource() == item2) {

            Notepadexample2 n = new Notepadexample2();
            n.setVisible(true);
            n.setSize(500, 400);
            n.setTitle("*Untitled-Notepad");

        }
        if (e.getSource() == item3) {
            JFileChooser fc = new JFileChooser();
            int open = fc.showOpenDialog(ta);
            if (open == JFileChooser.APPROVE_OPTION) {
                File file = fc.getSelectedFile();
                try {
                    BufferedReader br = new BufferedReader(new FileReader(file));
                    ta.read(br, null);
                    br.close();
                } catch (Exception z) {
                    System.out.println(z);
                }
            }
        }
        if (e.getSource() == item4) {
            JFileChooser fc = new JFileChooser();
            int save = fc.showSaveDialog(null);
            if (save == JFileChooser.APPROVE_OPTION) {
                File file = fc.getSelectedFile();
                try {
                    FileWriter fw = new FileWriter(file);
                    fw.write(ta.getText());
                    fw.close();
                } catch (Exception ex) {

                    System.out.println(e);
                }
            }
        }
        if (e.getSource() == item5) {
            FileDialog fd = new FileDialog(this, "Save as", FileDialog.SAVE);
            fd.setVisible(true);

            String path = fd.getDirectory() + fd.getFile();
            try {
                FileWriter fw = new FileWriter(path);
                fw.write(ta.getText());
                fw.close();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
        if (e.getSource() == item6)//page set up
        {
            PrinterJob job = PrinterJob.getPrinterJob();
            job.pageDialog(job.defaultPage());
        }
        if (e.getSource() == item7) {
            try {
                ta.print();
            } catch (Exception ep) {
                System.out.println(ep);
            }
        }
        if (e.getSource() == item8) {
            System.exit(0);
        }
        if (e.getSource() == Cut) {
            ta.cut();
        }
        if (e.getSource() == Copy) {
            ta.copy();
        }
        if (e.getSource() == Paste) {
            ta.paste();
        }
        if (e.getSource() == Delete) {
            ta.replaceRange("",
                    ta.getSelectionStart(),
                    ta.getSelectionEnd());
        }

        if (e.getSource() == Selectall) {
            ta.selectAll();
        }
        if (e.getSource() == Time) {
            Date d = new Date();
            ta.insert(d.toString(),
                    ta.getCaretPosition());
        }
        if (e.getSource() == Searchwithbing) {
            String selectedtext = ta.getSelectedText();
            if (selectedtext != null && !selectedtext.equals("")) {
                try {
                    selectedtext = selectedtext.replace("", "%20");
                    String url = "https:www.bing.com/search?=" + selectedtext;
                    Desktop.getDesktop().browse(new URI(url));
                } catch (Exception ex) {
                    System.out.println(ex);
                }

            } else {
                JOptionPane.showMessageDialog(this, "Please select text first");
            }
        }
        if (e.getSource() == Find) {
            findText = JOptionPane.showInputDialog("Find what:");

            if (findText != null && !findText.equals("")) {
                String text = ta.getText();
                int index = text.indexOf(findText);
                if (index >= 0) {
                    ta.select(index, index + findText.length());
                    lastIndex = index + findText.length();
                } else {
                    JOptionPane.showMessageDialog(this, "Text not found");
                }
            }
        }
        if (e.getSource() == Findprevious) {
            String text = ta.getText();
            int index = text.lastIndexOf(findText, lastIndex - 1);
            if (index >= 0) {
                ta.select(index, index + findText.length());
                lastIndex = index;
            } else {
                JOptionPane.showMessageDialog(this, "No more matches");
            }
        }
        if (e.getSource() == Findnext) {

            String text = ta.getText();
            int index = text.indexOf(findText, lastIndex);
            if (index >= 0) {
                ta.select(index, index + findText.length());
                lastIndex = index + findText.length();
            } else {
                JOptionPane.showMessageDialog(this, "No more matches");

            }

        }
        if (e.getSource() == Replace) {
            String find = JOptionPane.showInputDialog("Find:");
            String replace = JOptionPane.showInputDialog("Replace with:");
            String text = ta.getText();
            text = text.replace(find, replace);
            ta.setText(text);
        }
        if (e.getSource() == Goto) {
            String input = JOptionPane.showInputDialog(this, "Enter line number:");
            if (input != null) {
                int line = Integer.parseInt(input);
                String text = ta.getText();
                text = text.replace("\\n", "\n");
                ta.setText(text);
                int pos = 0;
                int currentLine = 1;

                for (int i = 0; i < text.length(); i++) {
                    if (currentLine == line) {
                        ta.setCaretPosition(pos);
                        break;
                    }
                    if (text.charAt(i) == '\n') {
                        currentLine++;
                        pos = i + 1;
                    }
                }
            }
        }
        if (e.getSource() == Font) 
        {
            if(ta.getSelectedText()!=null)
            {
            new FontDialog(this, ta);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Select the Text Area");
            }
        }
        if (e.getSource() == Zoomin) {
            Font f = ta.getFont();
            int size = f.getSize();
            ta.setFont(new Font(f.getName(), f.getStyle(), size + 5));
        }
        if (e.getSource() == Zoomout) {
            Font f = ta.getFont();
            int size = f.getSize();

            ta.setFont(new Font(f.getName(), f.getStyle(), size - 5));
        }
        if (e.getSource() == Restore) {
            Font f = ta.getFont();
            int size = f.getSize();
            ta.setFont(new Font(f.getName(), f.getStyle(), defaultsize));
        }
        if (e.getSource() == color) {
            if(ta.getSelectedText()!=null){
            Color c = JColorChooser.showDialog(this, "Choose Color", Color.black);
             ta.setForeground(c);
            }
            else
            {
                JOptionPane.showMessageDialog(this, "First selct the text");
            }
           /* if (c != null) {
                ta.setForeground(c);
            }*/
        }
        if (e.getSource() == bgcolor) {
            Color c = JColorChooser.showDialog(this, "Choose Background Color", Color.WHITE);

            if (c != null) {
                ta.setBackground(c);
            }
        }
        if(e.getSource()==StatusbarItem)
        {
        if(StatusbarItem.getState())
        {
        statusBar.setVisible(true);
        }
        else
        {
        statusBar.setVisible(false);
        }
        }
        if (e.getSource() == Viewhelp) {
            JOptionPane.showMessageDialog(this, "This is simple Notepad.\nYou can"
                    + "create,edit and save files.", "View Help",
                    JOptionPane.INFORMATION_MESSAGE);
        }
        if (e.getSource() == Sendfeedback) {
            JOptionPane.showMessageDialog((this), "Feedback clicked");
        }
        if (e.getSource() == About) {
            JOptionPane.showMessageDialog(this, "About clicked");
        }
    }
}