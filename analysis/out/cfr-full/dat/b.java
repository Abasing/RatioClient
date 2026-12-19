/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  asc
 *  c
 *  com.google.common.collect.Lists
 *  e
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class b {
    private static final Logger a = LogManager.getLogger();
    private final String b;
    private final Throwable c;
    private final c d = new c(this, "System Details");
    private final List<c> e = Lists.newArrayList();
    private File f;
    private boolean g = true;
    private StackTraceElement[] h = new StackTraceElement[0];

    public b(String string, Throwable throwable) {
        this.b = string;
        this.c = throwable;
        this.h();
    }

    private void h() {
        this.d.a("Minecraft Version", (Callable)new Callable<String>(){

            public String a() {
                return "Badlion Client 1.8.9 " + Wrapper.getVersion();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        this.d.a("Operating System", (Callable)new Callable<String>(){

            public String a() {
                return System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version");
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        this.d.a("Java Version", (Callable)new Callable<String>(){

            public String a() {
                return System.getProperty("java.version") + ", " + System.getProperty("java.vendor");
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        this.d.a("Java VM Version", (Callable)new Callable<String>(){

            public String a() {
                return System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor");
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        this.d.a("Memory", (Callable)new Callable<String>(){

            public String a() {
                Runtime runtime = Runtime.getRuntime();
                long l2 = runtime.maxMemory();
                long l3 = runtime.totalMemory();
                long l4 = runtime.freeMemory();
                long l5 = l2 / 1024L / 1024L;
                long l6 = l3 / 1024L / 1024L;
                long l7 = l4 / 1024L / 1024L;
                return l4 + " bytes (" + l7 + " MB) / " + l3 + " bytes (" + l6 + " MB) up to " + l2 + " bytes (" + l5 + " MB)";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        this.d.a("JVM Flags", (Callable)new Callable<String>(){

            public String a() {
                RuntimeMXBean runtimeMXBean = ManagementFactory.getRuntimeMXBean();
                List<String> list = runtimeMXBean.getInputArguments();
                int n2 = 0;
                StringBuilder stringBuilder = new StringBuilder();
                for (String string : list) {
                    if (!string.startsWith("-X")) continue;
                    if (n2++ > 0) {
                        stringBuilder.append(" ");
                    }
                    stringBuilder.append(string);
                }
                return String.format("%d total; %s", n2, stringBuilder.toString());
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        this.d.a("IntCache", (Callable)new Callable<String>(){

            public String a() {
                return asc.b();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        this.d.a("BLC DEBUG:", (Callable)new Callable<String>(){

            @Override
            public String call() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("BLC Version: ").append(Wrapper.getVersion()).append("\n");
                stringBuilder.append("OF: ").append(Launch.OPTIFINE_LOADED).append("\n");
                stringBuilder.append("OF VER: ").append(Launch.OPTIFINE_VERSION).append("\n");
                stringBuilder.append("Width: ").append(db.minecraft.UF()).append("\n");
                stringBuilder.append("Height: ").append(db.minecraft.UG()).append("\n");
                stringBuilder.append("Buffer Width: ").append(db.minecraft.UH()).append("\n");
                stringBuilder.append("Buffer Height: ").append(db.minecraft.UI()).append("\n");
                stringBuilder.append("FullScreen: ").append(ave.A().K()).append("\n");
                stringBuilder.append("Last Server: ").append("\n");
                if (awz.lastServer != null) {
                    stringBuilder.append("   IP: ").append(awz.lastServer.b).append("\n");
                    stringBuilder.append("   Name: ").append(awz.lastServer.a).append("\n");
                    stringBuilder.append("   MOTD: ").append(awz.lastServer.d).append("\n");
                }
                stringBuilder.append("\n-----------------\n");
                return stringBuilder.toString();
            }
        });
        this.d.a("Active Mod Profile", (Callable)new Callable<String>(){

            @Override
            public String call() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Name: " + Wrapper.getInstance().getActiveModProfile().getModProfileInfo().getName());
                stringBuilder.append("\n-----------------\n");
                stringBuilder.append(db.iR.toJson((Object)Wrapper.getInstance().getActiveModProfile()));
                stringBuilder.append("\n--------------\n");
                return stringBuilder.toString();
            }
        });
    }

    public String a() {
        return this.b;
    }

    public Throwable b() {
        return this.c;
    }

    public void a(StringBuilder stringBuilder) {
        if ((this.h == null || this.h.length <= 0) && this.e.size() > 0) {
            this.h = (StackTraceElement[])ArrayUtils.subarray((Object[])this.e.get(0).a(), (int)0, (int)1);
        }
        if (this.h != null && this.h.length > 0) {
            stringBuilder.append("-- Head --\n");
            stringBuilder.append("Stacktrace:\n");
            for (StackTraceElement stackTraceElement : this.h) {
                stringBuilder.append("\t").append("at ").append(stackTraceElement.toString());
                stringBuilder.append("\n");
            }
            stringBuilder.append("\n");
        }
        for (c c2 : this.e) {
            c2.a(stringBuilder);
            stringBuilder.append("\n\n");
        }
        this.d.a(stringBuilder);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String d() {
        StringWriter stringWriter = null;
        PrintWriter printWriter = null;
        Throwable throwable = this.c;
        if (throwable.getMessage() == null) {
            if (throwable instanceof NullPointerException) {
                throwable = new NullPointerException(this.b);
            } else if (throwable instanceof StackOverflowError) {
                throwable = new StackOverflowError(this.b);
            } else if (throwable instanceof OutOfMemoryError) {
                throwable = new OutOfMemoryError(this.b);
            }
            throwable.setStackTrace(this.c.getStackTrace());
        }
        String string = throwable.toString();
        try {
            stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            throwable.printStackTrace(printWriter);
            string = stringWriter.toString();
        }
        catch (Throwable throwable2) {
            IOUtils.closeQuietly((Writer)stringWriter);
            IOUtils.closeQuietly(printWriter);
            throw throwable2;
        }
        IOUtils.closeQuietly((Writer)stringWriter);
        IOUtils.closeQuietly((Writer)printWriter);
        return string;
    }

    public String e() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("---- BLC Crash Report ----\n");
        stringBuilder.append("// ");
        stringBuilder.append(b.i());
        stringBuilder.append("\n\n");
        stringBuilder.append("Time: ");
        stringBuilder.append(new SimpleDateFormat().format(new Date()));
        stringBuilder.append("\n");
        stringBuilder.append("Description: ");
        stringBuilder.append(this.b);
        stringBuilder.append("\n\n");
        stringBuilder.append(this.d());
        stringBuilder.append("\n\nA detailed walkthrough of the error, its code path and all known details is as follows:\n");
        for (int i2 = 0; i2 < 87; ++i2) {
            stringBuilder.append("-");
        }
        stringBuilder.append("\n\n");
        this.a(stringBuilder);
        return stringBuilder.toString();
    }

    public File f() {
        return this.f;
    }

    public boolean a(File file) {
        if (this.f != null) {
            return false;
        }
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        try {
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(this.e());
            fileWriter.close();
            this.f = file;
            return true;
        }
        catch (Throwable throwable) {
            a.error("Could not save crash report to " + file, throwable);
            return false;
        }
    }

    public c g() {
        return this.d;
    }

    public c a(String string) {
        return this.a(string, 1);
    }

    public c a(String string, int n2) {
        c c2 = new c(this, string);
        if (this.g) {
            int n3 = c2.a(n2);
            StackTraceElement[] stackTraceElementArray = this.c.getStackTrace();
            StackTraceElement stackTraceElement = null;
            StackTraceElement stackTraceElement2 = null;
            int n4 = stackTraceElementArray.length - n3;
            if (n4 < 0) {
                System.out.println("Negative index in crash report handler (" + stackTraceElementArray.length + "/" + n3 + ")");
            }
            if (stackTraceElementArray != null && 0 <= n4 && n4 < stackTraceElementArray.length) {
                stackTraceElement = stackTraceElementArray[n4];
                if (stackTraceElementArray.length + 1 - n3 < stackTraceElementArray.length) {
                    stackTraceElement2 = stackTraceElementArray[stackTraceElementArray.length + 1 - n3];
                }
            }
            this.g = c2.a(stackTraceElement, stackTraceElement2);
            if (n3 > 0 && !this.e.isEmpty()) {
                c c3 = this.e.get(this.e.size() - 1);
                c3.b(n3);
            } else if (stackTraceElementArray != null && stackTraceElementArray.length >= n3 && 0 <= n4 && n4 < stackTraceElementArray.length) {
                this.h = new StackTraceElement[n4];
                System.arraycopy(stackTraceElementArray, 0, this.h, 0, this.h.length);
            } else {
                this.g = false;
            }
        }
        this.e.add(c2);
        return c2;
    }

    private static String i() {
        String[] stringArray = new String[]{"Who set us up the TNT?", "Everything's going to plan. No, really, that was supposed to happen.", "Uh... Did I do that?", "Oops.", "Why did you do that?", "I feel sad now :(", "My bad.", "I'm sorry, Dave.", "I let you down. Sorry :(", "On the bright side, I bought you a teddy bear!", "Daisy, daisy...", "Oh - I know what I did wrong!", "Hey, that tickles! Hehehe!", "I blame Dinnerbone.", "You should try our sister game, Minceraft!", "Don't be sad. I'll do better next time, I promise!", "Don't be sad, have a hug! <3", "I just don't know what went wrong :(", "Shall we play a game?", "Quite honestly, I wouldn't worry myself about that.", "I bet Cylons wouldn't have this problem.", "Sorry :(", "Surprise! Haha. Well, this is awkward.", "Would you like a cupcake?", "Hi. I'm Minecraft, and I'm a crashaholic.", "Ooh. Shiny.", "This doesn't make any sense!", "Why is it breaking :(", "Don't do that.", "Ouch. That hurt :(", "You're mean.", "This is a token for 1 free hug. Redeem at your nearest Mojangsta: [~~HUG~~]", "There are four lights!", "But it works on my machine."};
        try {
            return stringArray[(int)(System.nanoTime() % (long)stringArray.length)];
        }
        catch (Throwable throwable) {
            return "Witty comment unavailable :(";
        }
    }

    public static b a(Throwable throwable, String string) {
        b b2 = throwable instanceof e ? ((e)throwable).a() : new b(string, throwable);
        return b2;
    }
}

