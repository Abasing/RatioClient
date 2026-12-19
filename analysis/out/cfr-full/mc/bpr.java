/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bpr
extends Thread {
    private static final AtomicInteger a = new AtomicInteger(0);
    private static final Logger b = LogManager.getLogger();
    private final String c;
    private final DatagramSocket d;
    private boolean e = true;
    private final String f;

    public bpr(String string, String string2) throws IOException {
        super("LanServerPinger #" + a.incrementAndGet());
        this.c = string;
        this.f = string2;
        this.setDaemon(true);
        this.d = new DatagramSocket();
    }

    @Override
    public void run() {
        String string = bpr.a(this.c, this.f);
        byte[] cfr_renamed_0 = string.getBytes();
        while (!this.isInterrupted() && this.e) {
            try {
                InetAddress inetAddress = InetAddress.getByName("224.0.2.60");
                DatagramPacket cfr_renamed_2 = new DatagramPacket(cfr_renamed_0, cfr_renamed_0.length, inetAddress, 4445);
                this.d.send(cfr_renamed_2);
            }
            catch (IOException iOException) {
                b.warn("LanServerPinger: " + iOException.getMessage());
                break;
            }
            try {
                bpr.sleep(1500L);
            }
            catch (InterruptedException interruptedException) {}
        }
    }

    @Override
    public void interrupt() {
        super.interrupt();
        this.e = false;
    }

    public static String a(String string, String string2) {
        return "[MOTD]" + string + "[/MOTD][AD]" + string2 + "[/AD]";
    }

    public static String a(String string) {
        int n2 = string.indexOf("[MOTD]");
        if (n2 < 0) {
            return "missing no";
        }
        cfr_renamed_1 = string.indexOf("[/MOTD]", n2 + "[MOTD]".length());
        if (cfr_renamed_1 < n2) {
            return "missing no";
        }
        return string.substring(n2 + "[MOTD]".length(), cfr_renamed_1);
    }

    public static String b(String string) {
        int n2 = string.indexOf("[/MOTD]");
        if (n2 < 0) {
            return null;
        }
        cfr_renamed_1 = string.indexOf("[/MOTD]", n2 + "[/MOTD]".length());
        if (cfr_renamed_1 >= 0) {
            return null;
        }
        cfr_renamed_1 = string.indexOf("[AD]", n2 + "[/MOTD]".length());
        if (cfr_renamed_1 < 0) {
            return null;
        }
        cfr_renamed_1 = string.indexOf("[/AD]", cfr_renamed_1 + "[AD]".length());
        if (cfr_renamed_1 < cfr_renamed_1) {
            return null;
        }
        return string.substring(cfr_renamed_1 + "[AD]".length(), cfr_renamed_1);
    }
}

