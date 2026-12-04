/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.io.File;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author sassy
 */
public class customFunctions {

    public static boolean exec(Path wd, String cmd) {
        String[] command = cmd.split(" ");
        try {
            File workingDir = new File(wd.toString());
            ProcessBuilder pb = new ProcessBuilder(new String[]{"/usr/bin/bash","-c",cmd});
            pb.directory(workingDir);
            Process process = pb.start();
            int exitCode = process.waitFor();
//            System.out.println("Process exited with code: " + exitCode);
            if (exitCode == 0) {
                return true;
            }
            throw new Exception();

        } catch (Exception e) {
            return false;
        }
    }

    public static void openWindow(javax.swing.JFrame newWindow) {
        newWindow.setVisible(true);
    }

    public static void replaceWindow(javax.swing.JFrame oldWindow, javax.swing.JFrame newWindow) {
        oldWindow.dispose();
        newWindow.setVisible(true);
    }

    public static void Alert(String title, String message) {
        JOptionPane.showMessageDialog(
                null,
                message,// message
                title, // title
                JOptionPane.INFORMATION_MESSAGE // icon type
        );
    }

    public static boolean yesOrNo(String title, String message) {
        return JOptionPane.showConfirmDialog(
                null,
                message,
                title,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.OK_OPTION;
    }

    public static File getDir() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = chooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDir = chooser.getSelectedFile();
            return selectedDir;
//            System.out.println("Selected directory: " + selectedDir.getAbsolutePath());
        }
        return null;
//        else {

    

////            System.out.println("No directory selected.");
//        }
    }
}
