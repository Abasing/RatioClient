/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Joiner;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.db;
import net.badlion.clientcommon.util.a;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AWTUtils {
    private static final Logger LOGGER = LogManager.getLogger(AWTUtils.class);

    private AWTUtils() {
    }

    @aBP
    public static void main(String[] stringArray) {
        switch (stringArray[0]) {
            case "error": {
                JOptionPane.showMessageDialog(null, stringArray[1], "Badlion Client", 0);
                break;
            }
            case "file": {
                String[] stringArray2 = stringArray[1].split("\\|");
                JFileChooser jFileChooser = new JFileChooser();
                jFileChooser.setFileFilter(new a(stringArray2, stringArray));
                if ("true".equals(stringArray[3])) {
                    jFileChooser.setMultiSelectionEnabled(true);
                }
                int n2 = jFileChooser.showOpenDialog(null);
                switch (n2) {
                    case 0: {
                        if ("true".equals(stringArray[3])) {
                            for (File file : jFileChooser.getSelectedFiles()) {
                                System.out.println(file.getAbsolutePath());
                            }
                        } else {
                            System.out.println(jFileChooser.getSelectedFile().getAbsolutePath());
                        }
                        return;
                    }
                    case 1: {
                        System.exit(1);
                        break;
                    }
                    case -1: {
                        System.exit(2);
                    }
                }
                break;
            }
        }
    }

    public static void lU(String string) {
        if (db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal()) {
            try {
                String string2 = AWTUtils.bzS();
                ProcessBuilder processBuilder = new ProcessBuilder(System.getProperty("java.home") + "/bin/java", "-cp", string2, AWTUtils.class.getName(), "error", string);
                LOGGER.warn("Showing popup with command : " + processBuilder.command());
                processBuilder.environment();
                processBuilder.redirectOutput(ProcessBuilder.Redirect.INHERIT);
                processBuilder.redirectError(ProcessBuilder.Redirect.INHERIT);
                Process process = processBuilder.start();
                int n2 = process.waitFor();
                if (n2 != 0) {
                    throw new Exception("Returned " + n2);
                }
            }
            catch (Exception exception) {
                LOGGER.error("Failed to show error popup : " + exception.getMessage(), (Throwable)exception);
            }
            return;
        }
        JOptionPane.showMessageDialog(null, string, "Badlion Client", 0);
    }

    public static File c(List<String> list, String string) {
        List<File> list2 = AWTUtils.b(list, string, false);
        return list2.isEmpty() ? null : list2.get(0);
    }

    public static List<File> d(List<String> list, String string) {
        return AWTUtils.b(list, string, true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List<File> b(List<String> list, String string, boolean bl2) {
        try {
            String string3 = AWTUtils.bzS();
            ProcessBuilder processBuilder = new ProcessBuilder(System.getProperty("java.home") + "/bin/java", "-cp", string3, AWTUtils.class.getName(), "file", Joiner.on((String)"|").join(list), string, String.valueOf(bl2));
            LOGGER.warn("Showing file chooser with command : " + processBuilder.command());
            processBuilder.environment();
            processBuilder.redirectError(ProcessBuilder.Redirect.INHERIT);
            Process process = processBuilder.start();
            int n2 = process.waitFor();
            if (n2 > 0) {
                return Collections.emptyList();
            }
            try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));){
                String string2;
                ArrayList<File> arrayList2 = new ArrayList<File>();
                while ((string2 = bufferedReader.readLine()) != null) {
                    arrayList2.add(new File(string2));
                }
                ArrayList<File> arrayList = arrayList2;
                return arrayList;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to show file chooser : " + exception.getMessage(), (Throwable)exception);
            return Collections.emptyList();
        }
    }

    private static String bzS() {
        URL uRL = AWTUtils.class.getProtectionDomain().getCodeSource().getLocation();
        String string = new URL(uRL.toExternalForm()).getPath();
        if (string.startsWith("file:/")) {
            string = string.substring(6);
        }
        String string2 = AWTUtils.class.getName().replace('.', '/') + ".class";
        int n2 = string.replace('\\', '/').lastIndexOf(string2);
        if (n2 != -1) {
            string = string.substring(0, n2);
        }
        if (string.endsWith(".jar!/")) {
            string = string.substring(0, string.length() - 2);
        }
        LOGGER.warn("Located the current jar at " + string + " (" + uRL + ")");
        return string;
    }
}

