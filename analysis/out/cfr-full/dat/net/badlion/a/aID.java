/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.Nd;
import net.badlion.a.WF;
import net.badlion.a.aKr;
import net.badlion.a.aic;
import net.badlion.a.db;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class aid {
    private static final Logger LOGGER = LogManager.getLogger(aid.class);
    public static final String bgw = "C:\\ffmpeg\\bin\\ffmpeg.exe";
    private String bgx;
    private Process bgy;
    private WritableByteChannel bgz;
    private ByteBuffer buffer;
    private boolean bgA;
    private int width;
    private int height;
    private int alz;
    private int alA;
    private Nd lC;
    private int bgB = -1;
    private boolean bgC;
    private aKr bgD;
    private boolean bgE;
    private boolean bgF = true;

    public boolean isRecording() {
        return this.bgA;
    }

    public int aBW() {
        return this.alz;
    }

    public int aBX() {
        return this.alA;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public String aBY() {
        if (this.bgx != null) {
            return this.bgx;
        }
        this.bgx = this.aBZ();
        return this.bgx;
    }

    public String aBZ() {
        String[] stringArray;
        Object object;
        String string;
        String string2 = db.getInstance().getWrapper().getBadlionPath();
        String string3 = string = SystemUtils.IS_OS_WINDOWS ? "ffmpeg.exe" : "ffmpeg";
        if (string2 != null && ((File)(object = new File(string2, string))).exists()) {
            LOGGER.info("Found ffmpeg in --badlionPath!");
            return ((File)object).getAbsolutePath();
        }
        object = System.getProperty("java.library.path");
        for (String string4 : stringArray = ((String)object).split(";")) {
            File file = new File(string4).getParentFile();
            if (file == null || !(file = new File(file, string)).exists()) continue;
            LOGGER.info("Found ffmpeg in one of the library path directories!");
            return file.getAbsolutePath();
        }
        LOGGER.info("ffmpeg was not found!");
        return null;
    }

    public File aCa() {
        return new File(db.getInstance().getWrapper().getActiveModProfile().getReplay().azG());
    }

    public String gm(String string) {
        Files.createDirectories(this.aCa().toPath(), new FileAttribute[0]);
        Collection collection = FileUtils.listFiles((File)this.aCa(), (String[])new String[]{"mp4", "mkv", "mov"}, (boolean)false);
        int n2 = 0;
        boolean bl2 = false;
        for (File file : collection) {
            String[] stringArray = file.getName().split("\\.");
            String string2 = stringArray[stringArray.length - 1];
            String string3 = string + "." + string2;
            if (!file.getName().equals(string3)) continue;
            bl2 = true;
            while (file.exists()) {
                file = new File(this.aCa(), string + "_" + ++n2 + "." + string2);
            }
            break block0;
        }
        if (!bl2) {
            return string;
        }
        return string + "_" + n2;
    }

    public void b(aic aic2) {
        if (this.bgA) {
            return;
        }
        this.bgE = WF.aic();
        if (this.bgE && db.iV.isPresent()) {
            db.iV.get().VZ();
        }
        this.bgC = !db.minecraft.Vv().isEnabled() || WF.aie();
        this.bgD = new aKr();
        try {
            this.width = aic2.width;
            this.height = aic2.height;
            this.alz = db.minecraft.UH();
            this.alA = db.minecraft.UI();
            db.getInstance().fC().ayn();
            LOGGER.info("Started recording " + aic2.bgv + "!");
            ArrayList<String> arrayList = new ArrayList<String>();
            String[] stringArray = aic2.getArgs();
            arrayList.add(this.aBY());
            if (aic2.customCommand.length() == 0) {
                arrayList.addAll(Arrays.asList(stringArray));
            } else {
                arrayList.addAll(Arrays.asList(aic2.customCommand.split(" ")));
            }
            ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
            File file = this.aCa();
            file.mkdirs();
            processBuilder.directory(file);
            processBuilder.redirectErrorStream(true);
            processBuilder.redirectOutput(new File(file, aic2.bgv + ".log"));
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : arrayList) {
                stringBuilder.append(string).append(" ");
            }
            LOGGER.info("Video recording command line: " + stringBuilder);
            this.bgy = processBuilder.start();
            this.bgz = Channels.newChannel(this.bgy.getOutputStream());
            this.buffer = BufferUtils.createByteBuffer((int)(this.width * this.height * 3));
            this.bgA = true;
            if (this.width != this.alz || this.height != this.alA) {
                db.minecraft.frameResize(this.width, this.height);
            }
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
    }

    public void stopRecording() {
        if (!this.bgA) {
            return;
        }
        try {
            if (this.bgz.isOpen()) {
                this.bgz.close();
            }
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        try {
            this.bgy.waitFor();
            this.bgy.destroy();
            this.bgy = null;
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        this.bgD = null;
        this.buffer = null;
        this.bgA = false;
        db.jm.c(this.lC);
        if (this.bgB != -1) {
            db.iW.df(this.bgB);
        }
        this.lC = null;
        this.bgB = -1;
        db.minecraft.frameReset();
        if (this.bgE && db.iV.isPresent()) {
            db.iV.get().VZ();
        }
    }

    public boolean aCb() {
        if (!this.bgA) {
            return false;
        }
        this.bgD.X(0, 0, 0, 1);
        this.bgD.iN(1);
        if (this.bgC) {
            return this.aCc();
        }
        db.iW.cw(db.minecraft.Vv().adO());
        GL11.glGetTexImage((int)3553, (int)0, (int)32992, (int)5121, (ByteBuffer)this.buffer);
        this.buffer.rewind();
        db.iW.cw(0);
        if (this.bgF) {
            if (this.lC == null) {
                this.lC = db.jm.aw(this.width, this.height);
            }
            if (this.lC == null) {
                return false;
            }
            GL30.glBindFramebuffer((int)36008, (int)db.minecraft.Vv().getId());
            GL30.glBindFramebuffer((int)36009, (int)this.lC.getId());
            GL30.glBlitFramebuffer((int)0, (int)0, (int)this.width, (int)this.height, (int)0, (int)0, (int)this.width, (int)this.height, (int)16384, (int)9728);
            GL30.glBindFramebuffer((int)36160, (int)db.minecraft.VY());
            this.bgB = this.lC.cd(0).getId();
        }
        this.bgD.bDV();
        this.bgD.bDW();
        try {
            this.bgz.write(this.buffer);
            this.buffer.clear();
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        return true;
    }

    private boolean aCc() {
        GL11.glReadPixels((int)0, (int)0, (int)this.width, (int)this.height, (int)32992, (int)5121, (ByteBuffer)this.buffer);
        if (this.bgF) {
            this.bgB = GL11.glGenTextures();
            db.iW.cw(this.bgB);
            GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
            GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
            GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
            GL11.glTexImage2D((int)3553, (int)0, (int)32849, (int)this.width, (int)this.height, (int)0, (int)32992, (int)5121, (ByteBuffer)this.buffer);
            db.iW.cw(0);
        }
        this.bgD.bDV();
        this.bgD.bDW();
        try {
            this.bgz.write(this.buffer);
            this.buffer.clear();
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        return true;
    }

    public int aCd() {
        return this.bgB;
    }

    public void clean() {
        if (this.bgC && this.bgB != -1) {
            GL11.glDeleteTextures((int)this.bgB);
            this.bgB = -1;
        }
    }

    public void fb(boolean bl2) {
        this.bgF = bl2;
    }
}

