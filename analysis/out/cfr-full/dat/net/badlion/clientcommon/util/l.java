/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.clientcommon.util;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.LC;
import net.badlion.a.XP;
import net.badlion.a.Yq;
import net.badlion.a.aGE;
import net.badlion.a.aGH;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import net.badlion.a.dh;
import org.apache.commons.lang3.StringUtils;

public abstract class l
implements Runnable {
    private static final AtomicInteger cCR = new AtomicInteger(0);
    protected String ip;
    protected int port;
    protected String cCS;
    protected int cCT;
    protected boolean error;
    protected boolean cCU;

    protected abstract void t(String var1);

    protected abstract void d(String var1, boolean var2);

    private String a(aGH aGH2) {
        String string;
        int n2 = aGH2.bxL();
        switch (n2) {
            case -1: {
                string = LC.b("There is a Badlion Client launcher update available. Restart the Badlion Client launcher.", new Object[0]);
                break;
            }
            case -2: {
                int n3 = this.port + 3001;
                string = LC.b("Cannot contact BAC servers. Contact the server owner and verify they have port {0} open.", n3);
                break;
            }
            case -9: {
                string = LC.b("[BAC] Please wait before reconnecting!", new Object[0]);
                break;
            }
            case -18: {
                string = LC.b("The Minecraft Client needs an update. Re-Launch your client.", new Object[0]);
                break;
            }
            case -19: {
                string = LC.b("BAC was unable to start. Try restarting Minecraft.", new Object[0]);
                break;
            }
            case -20: {
                string = LC.b("BAC wasn't ready due to an update. Please restart your computer.", new Object[0]);
                break;
            }
            case -21: {
                string = LC.b("BAC has encountered an error. Try restarting Minecraft.", new Object[0]);
                break;
            }
            case -22: {
                string = LC.b("BAC is not running, try again later.", new Object[0]);
                break;
            }
            case -23: {
                string = LC.b("You have been banned via BAC.", new Object[0]);
                if (aGH2.ban_data == null || !aGH2.ban_data.czD) break;
                string = string + "\n" + LC.b("You will be unbanned on {0}", SimpleDateFormat.getDateTimeInstance(1, 2, Locale.US).format(new Date(aGH2.ban_data.czE)));
                break;
            }
            case -24: {
                string = LC.b("Badlion Anticheat (BAC) could not contact the anticheat servers at the moment. Maybe they are offline? Please try again later.", new Object[0]);
                break;
            }
            case -25: {
                string = LC.b("Error connecting to Badlion Servers. Check your internet.", new Object[0]);
                break;
            }
            case -26: {
                string = LC.b("You cannot join BAC servers when the Badlion Client Launcher is no longer open", new Object[0]);
                break;
            }
            case -28: {
                string = LC.b("The Badlion Client has detected active macros on your machine. Please disable them completely before using BAC.", new Object[0]);
                break;
            }
            case -29: {
                string = LC.b("Cannot connect to BAC servers, check your internet connection.", new Object[0]);
                break;
            }
            case -30: {
                string = LC.b("This BAC Server is currently full.", new Object[0]);
                break;
            }
            case -31: {
                string = LC.b("No BAC license can be found. This means that the server does you are trying to join does not have BAC properly setup.", new Object[0]);
                break;
            }
            case -33: {
                string = LC.b("BAC is still shutting down from the previous session. Please try rejoining again in a couple of minutes.", new Object[0]);
                break;
            }
            case -34: {
                string = LC.b("Please unload or update the following device driver ({0}) and reboot your PC to play with BAC. You can update outdated drivers via the Windows Update functionality. Contact Badlion support if you require further assistance.", aGH2.bxO());
                break;
            }
            default: {
                string = LC.b("Badlion Client Error {0}", n2);
            }
        }
        return string;
    }

    private aGH D(String string, int n2) {
        aGH aGH2 = (aGH)db.iR.fromJson(db.getInstance().getWrapper().sendInitialHeartbeat(string, n2, db.minecraft.lT().adu()), aGH.class);
        if (aGH2.aoi() != null && !aGH2.aoi().isEmpty()) {
            db.getInstance().getModProfileManager().i(aGH2.aoi());
            ArrayList<String> arrayList = new ArrayList<String>();
            for (Map.Entry<String, aGE> entry : db.getInstance().getModProfileManager().aoi().entrySet()) {
                for (Yq yq2 : db.getInstance().getActiveModProfile().getAllMods()) {
                    if (!yq2.getName().equals(entry.getKey())) continue;
                    yq2.handleDisallowedMods(entry.getValue());
                    if (entry.getValue() == null || !entry.getValue().Tw()) continue;
                    arrayList.add(yq2.getDisplayName());
                }
            }
            if (arrayList.size() > 0) {
                try {
                    db.getInstance().fJ().a(new aHI().lM(LC.b("Disabled Mods", new Object[0])).lN(LC.b("The following mods are disabled on this server: {0}", StringUtils.join(arrayList, (String)", "))).a(aHH.a.INFO).byS());
                }
                catch (Exception exception) {}
            }
        } else {
            db.getInstance().getModProfileManager().i((Map<String, aGE>)null);
        }
        if (aGH2.bxM() != null) {
            this.ip = aGH2.bxM();
            this.port = aGH2.bxN();
            this.cCS = aGH2.bxM();
            this.cCT = aGH2.bxN();
        } else {
            this.ip = string;
            this.port = n2;
        }
        return aGH2;
    }

    @Override
    public void run() {
        Object object;
        Object object2;
        Thread.currentThread().setName("Connect Worker Thread" + cCR.incrementAndGet());
        while (this.ip == null) {
            try {
                Thread.sleep(10L);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
        }
        dh dh2 = db.getInstance().getWrapper();
        dh2.setPremium(false);
        dh2.setCurrentPremiumConnection(null);
        dh2.setCurrentIp(null);
        dh2.setConnectingHostname(this.ip);
        this.t("Contacting client");
        if (db.getInstance().fr().is1_17AndUp()) {
            object2 = db.minecraft.j(this.ip, this.port);
            if (object2 == null) {
                this.d("Unknown host", true);
                this.error = true;
                return;
            }
            this.ip = ((InetSocketAddress)object2).getHostName();
            this.port = ((InetSocketAddress)object2).getPort();
        }
        try {
            object = InetAddress.getByName(this.ip);
            object2 = ((InetAddress)object).getHostAddress();
        }
        catch (UnknownHostException unknownHostException) {
            this.d("Unknown host", true);
            this.error = true;
            return;
        }
        this.t("Checking server");
        object = XP.eQ(this.ip + ":" + this.port);
        if (((XP.a)object).isEnabled()) {
            dh2.setPremium(true);
            dh2.setCurrentPremiumConnection((String)object2 + ":" + this.port);
        } else {
            dh2.setPremium(false);
            dh2.setCurrentPremiumConnection(null);
        }
        if (dh2.isPremium()) {
            this.t("Enabling Badlion Anticheat (BAC)");
            if (object2 == null) {
                this.d("Error with BAC connection", false);
                this.error = true;
                dh2.setCurrentPremiumConnection(null);
                dh2.setPremium(false);
                return;
            }
            dh2.setCurrentIp((String)object2 + ":" + this.port);
            int n2 = 0;
            int n3 = 1337;
            aGH aGH2 = null;
            while (n3 == 1337) {
                aGH2 = this.D((String)(((XP.a)object).akj() ? this.ip : object2), this.port);
                n3 = aGH2 == null ? 1337 : aGH2.bxL();
                try {
                    Thread.sleep(100L);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                if (n2++ <= 100) continue;
            }
            if (n3 != 0) {
                String string = this.a(aGH2);
                this.d(string, true);
                this.error = true;
                dh2.setCurrentPremiumConnection(null);
                dh2.setPremium(false);
                return;
            }
        } else {
            dh2.setCurrentPremiumConnection(null);
            dh2.setPremium(false);
        }
        this.t(null);
        this.cCU = true;
    }

    public boolean isDone() {
        return this.cCU;
    }

    public String vf() {
        return this.ip;
    }

    public int getPort() {
        return this.port;
    }

    public String bAg() {
        return this.cCS;
    }

    public int bAh() {
        return this.cCT;
    }
}

