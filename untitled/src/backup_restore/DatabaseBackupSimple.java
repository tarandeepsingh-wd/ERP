package backup_restore;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class DatabaseBackupSimple {

    public static void backupDatabase(String dbName, String user, String password,String file) {
        try {

            String dumpPath = "\"C:\\\\Program Files\\\\MySQL\\\\MySQL Server 8.0\\\\bin\\\\mysqldump.exe\"";
            String fileName = file;

            String command = String.format("%s -u%s -p%s %s -r %s",
                    dumpPath, user, password, dbName, fileName);

            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", command);
            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            int exitCode = process.waitFor();
            if (exitCode == 0) {
                JOptionPane.showMessageDialog(null, "Backup successful!\nFile saved as: " + fileName);
            } else {
                JOptionPane.showMessageDialog(null, "Backup failed.\nPlease check credentials or MySQL path.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error while backing up: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void restoreDatabase(String dbName, String user, String password,String file) {
        try {
            // Full path to mysql.exe (adjust if installed elsewhere)
            String mysqlPath = "\"C:\\\\Program Files\\\\MySQL\\\\MySQL Server 8.0\\\\bin\\\\mysql.exe\"";
            String fileName = file;

            // Use cmd.exe to handle input redirection (<)
            String command = String.format("%s -u%s -p%s %s < %s",
                    mysqlPath, user, password, dbName, fileName);

            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", command);
            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            int exitCode = process.waitFor();
            if (exitCode == 0) {
                JOptionPane.showMessageDialog(null, "Database restored successfully from: " + fileName);
            } else {
                JOptionPane.showMessageDialog(null, "Restore failed.\nPlease check file or MySQL path.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error while restoring: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
