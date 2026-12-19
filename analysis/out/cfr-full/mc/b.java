/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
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
        this.d.a("Minecraft Version", new Callable<String>(){

            public String a() {
                return "1.8.9";
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        this.d.a("Operating System", new Callable<String>(){

            public String a() {
                return System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version");
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        this.d.a("Java Version", new Callable<String>(){

            public String a() {
                return System.getProperty("java.version") + ", " + System.getProperty("java.vendor");
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        this.d.a("Java VM Version", new Callable<String>(){

            public String a() {
                return System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor");
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        this.d.a("Memory", new Callable<String>(){

            public String a() {
                Runtime runtime = Runtime.getRuntime();
                long cfr_renamed_0 = runtime.maxMemory();
                long cfr_renamed_2 = runtime.totalMemory();
                long cfr_renamed_4 = runtime.freeMemory();
                long cfr_renamed_5 = cfr_renamed_0 / 1024L / 1024L;
                long cfr_renamed_6 = cfr_renamed_2 / 1024L / 1024L;
                long cfr_renamed_7 = cfr_renamed_4 / 1024L / 1024L;
                return cfr_renamed_4 + " bytes (" + cfr_renamed_7 + " MB) / " + cfr_renamed_2 + " bytes (" + cfr_renamed_6 + " MB) up to " + cfr_renamed_0 + " bytes (" + cfr_renamed_5 + " MB)";
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        this.d.a("JVM Flags", new Callable<String>(){

            public String a() {
                RuntimeMXBean runtimeMXBean = ManagementFactory.getRuntimeMXBean();
                List<String> cfr_renamed_0 = runtimeMXBean.getInputArguments();
                int cfr_renamed_2 = 0;
                StringBuilder cfr_renamed_4 = new StringBuilder();
                for (String string : cfr_renamed_0) {
                    if (!string.startsWith("-X")) continue;
                    if (cfr_renamed_2++ > 0) {
                        cfr_renamed_4.append(" ");
                    }
                    cfr_renamed_4.append(string);
                }
                return String.format("%d total; %s", cfr_renamed_2, cfr_renamed_4.toString());
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        this.d.a("IntCache", new Callable<String>(){

            public String a() throws Exception {
                return asc.b();
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
    }

    public String a() {
        return this.b;
    }

    public Throwable b() {
        return this.c;
    }

    public void a(StringBuilder stringBuilder2) {
        StringBuilder stringBuilder2;
        if ((this.h == null || this.h.length <= 0) && this.e.size() > 0) {
            this.h = (StackTraceElement[])ArrayUtils.subarray((Object[])this.e.get(0).a(), (int)0, (int)1);
        }
        if (this.h != null && this.h.length > 0) {
            stringBuilder2.append("-- Head --\n");
            stringBuilder2.append("Stacktrace:\n");
            for (StackTraceElement stackTraceElement : this.h) {
                stringBuilder2.append("\t").append("at ").append(stackTraceElement.toString());
                stringBuilder2.append("\n");
            }
            stringBuilder2.append("\n");
        }
        for (c c2 : this.e) {
            c2.a(stringBuilder2);
            stringBuilder2.append("\n\n");
        }
        this.d.a(stringBuilder2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String d() {
        StringWriter stringWriter = null;
        PrintWriter cfr_renamed_0 = null;
        Throwable cfr_renamed_2 = this.c;
        if (cfr_renamed_2.getMessage() == null) {
            if (cfr_renamed_2 instanceof NullPointerException) {
                cfr_renamed_2 = new NullPointerException(this.b);
            } else if (cfr_renamed_2 instanceof StackOverflowError) {
                cfr_renamed_2 = new StackOverflowError(this.b);
            } else if (cfr_renamed_2 instanceof OutOfMemoryError) {
                cfr_renamed_2 = new OutOfMemoryError(this.b);
            }
            cfr_renamed_2.setStackTrace(this.c.getStackTrace());
        }
        String cfr_renamed_4 = cfr_renamed_2.toString();
        try {
            stringWriter = new StringWriter();
            cfr_renamed_0 = new PrintWriter(stringWriter);
            cfr_renamed_2.printStackTrace(cfr_renamed_0);
            cfr_renamed_4 = stringWriter.toString();
        }
        catch (Throwable throwable) {
            IOUtils.closeQuietly((Writer)stringWriter);
            IOUtils.closeQuietly(cfr_renamed_0);
            throw throwable;
        }
        IOUtils.closeQuietly((Writer)stringWriter);
        IOUtils.closeQuietly((Writer)cfr_renamed_0);
        return cfr_renamed_4;
    }

    public String e() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("---- Minecraft Crash Report ----\n");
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
            StackTraceElement[] cfr_renamed_0 = this.c.getStackTrace();
            StackTraceElement cfr_renamed_2 = null;
            StackTraceElement cfr_renamed_4 = null;
            cfr_renamed_1 = cfr_renamed_0.length - n3;
            if (cfr_renamed_1 < 0) {
                System.out.println("Negative index in crash report handler (" + cfr_renamed_0.length + "/" + n3 + ")");
            }
            if (cfr_renamed_0 != null && 0 <= cfr_renamed_1 && cfr_renamed_1 < cfr_renamed_0.length) {
                cfr_renamed_2 = cfr_renamed_0[cfr_renamed_1];
                if (cfr_renamed_0.length + 1 - n3 < cfr_renamed_0.length) {
                    cfr_renamed_4 = cfr_renamed_0[cfr_renamed_0.length + 1 - n3];
                }
            }
            this.g = c2.a(cfr_renamed_2, cfr_renamed_4);
            if (n3 > 0 && !this.e.isEmpty()) {
                c c3 = this.e.get(this.e.size() - 1);
                c3.b(n3);
            } else if (cfr_renamed_0 != null && cfr_renamed_0.length >= n3 && 0 <= cfr_renamed_1 && cfr_renamed_1 < cfr_renamed_0.length) {
                this.h = new StackTraceElement[cfr_renamed_1];
                System.arraycopy(cfr_renamed_0, 0, this.h, 0, this.h.length);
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
        catch (Throwable cfr_renamed_0) {
            return "Witty comment unavailable :(";
        }
    }

    public static b a(Throwable throwable, String string) {
        b b2 = throwable instanceof e ? ((e)throwable).a() : new b(string, throwable);
        return b2;
    }
}

