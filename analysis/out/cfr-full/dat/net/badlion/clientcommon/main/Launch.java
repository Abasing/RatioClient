/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.net.HostAndPort
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.main;

import com.google.common.net.HostAndPort;
import java.io.File;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.LD;
import net.badlion.a.YB;
import net.badlion.a.Yn;
import net.badlion.a.ZA;
import net.badlion.a.ZF;
import net.badlion.a.ZG;
import net.badlion.a.ZN;
import net.badlion.a.ZQ;
import net.badlion.a.Zv;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.db;
import net.badlion.a.gv;
import net.badlion.clientcommon.hooks.EncryptionHooks;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sun.misc.Unsafe;

@aBP
public class Launch {
    private static final Logger LOGGER = LogManager.getLogger(Launch.class);
    public static String OPTIFINE_VERSION = "";
    public static String TOKEN = "null";
    public static UUID BADLION_UUID = null;
    public static String BADLION_USERNAME = null;
    public static String BADLION_PATH = null;
    public static int BADLION_PORT = 0;
    public static boolean OPTIFINE_LOADED = false;
    public static String quickLaunchWorld = null;
    public static String quickLaunchServerIp = null;
    public static String FULL_ADDRESS = null;
    public static int quickLaunchServerPort = 0;
    public static boolean showQuicklaunchLoadingScreen = false;
    private static Class<?> MODULE_CLASS;
    private static Class<?> MODULE_LAYER_CLASS;
    private static Class<?> MODULE_DESCRIPTOR;

    @aBP
    public static void main(String[] stringArray) {
        Class.forName(EncryptionHooks.class.getName());
        ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(stringArray));
        if (arrayList.contains("--generate-profile")) {
            try {
                int n2 = arrayList.indexOf("--generate-profile");
                String string = (String)arrayList.get(n2 + 1);
                db.minecraft = new ZG();
                db.jd = new ZA();
                db.jI = new ZF();
                Zv zv2 = new Zv(aBS.v1_8);
                zv2.kE = new gv();
                zv2.a(new LD());
                ((ZG)db.minecraft).aSE = new File("");
                ZN zN2 = new ZN(new Yn());
                ((ZQ)zv2.getWrapper()).aSI = zN2;
                zN2.createMods();
                YB yB2 = new YB();
                yB2.setName("V12");
                yB2.k(12);
                yB2.l(12);
                yB2.a(db.getInstance().fr());
                yB2.eW("4.4.4");
                yB2.fc("Normal");
                zv2.getModProfileManager().a(new File(string), db.iQ.toJson((Object)yB2), db.iQ.toJson((Object)zN2));
                System.exit(0);
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
                System.exit(1);
            }
            return;
        }
        try {
            Class<?> clazz = Class.forName("net.minecraft.client.main.Main");
            Method method = clazz.getMethod("main", String[].class);
            method.invoke(null, new Object[]{stringArray});
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static String[] init(String[] stringArray) {
        ArrayList<String> arrayList;
        block24: {
            int n2;
            arrayList = new ArrayList<String>(Arrays.asList(stringArray));
            Launch.optimizeJOML();
            Launch.configureLWJGL();
            LOGGER.debug("Badlion Launch Loader: Options");
            if (arrayList.contains("--badlionToken")) {
                n2 = arrayList.indexOf("--badlionToken");
                try {
                    TOKEN = (String)arrayList.get(n2 + 1);
                    Launch.removeBadlionArgs(arrayList, n2);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (arrayList.contains("--badlionuuid")) {
                n2 = arrayList.indexOf("--badlionuuid");
                try {
                    BADLION_UUID = UUID.fromString((String)arrayList.get(n2 + 1));
                    Launch.removeBadlionArgs(arrayList, n2);
                }
                catch (Exception exception) {
                    LOGGER.error("Launch failed to parse UUID", (Throwable)exception);
                }
            } else {
                LOGGER.error("Launch failed to set UUID");
            }
            if (arrayList.contains("--badlionusername")) {
                n2 = arrayList.indexOf("--badlionusername");
                try {
                    BADLION_USERNAME = (String)arrayList.get(n2 + 1);
                    Launch.removeBadlionArgs(arrayList, n2);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (arrayList.contains("--badlionPath")) {
                n2 = arrayList.indexOf("--badlionPath");
                try {
                    BADLION_PATH = (String)arrayList.get(n2 + 1);
                    Launch.removeBadlionArgs(arrayList, n2);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (arrayList.contains("--badlionPort")) {
                n2 = arrayList.indexOf("--badlionPort");
                try {
                    BADLION_PORT = Integer.parseInt((String)arrayList.get(n2 + 1));
                    Launch.removeBadlionArgs(arrayList, n2);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if ((n2 = arrayList.indexOf("--badlionQuickLaunch")) != -1) {
                try {
                    String string = (String)arrayList.get(n2 + 1);
                    if (string.startsWith("singleplayer:")) {
                        String string2 = string.substring(13);
                        if (string2.isEmpty() || ".".equals(string2) || "..".equals(string2) || string2.contains("/") || string2.contains("\\")) {
                            LOGGER.warn("Invalid quicklaunch world: '" + string2 + "'");
                        } else {
                            quickLaunchWorld = string2;
                            showQuicklaunchLoadingScreen = true;
                        }
                        break block24;
                    }
                    if (!string.startsWith("multiplayer:")) break block24;
                    FULL_ADDRESS = string.substring(12);
                    HostAndPort hostAndPort = HostAndPort.fromString((String)FULL_ADDRESS);
                    try {
                        quickLaunchServerIp = hostAndPort.getHostText();
                    }
                    catch (NoSuchMethodError noSuchMethodError) {
                        Method method = HostAndPort.class.getDeclaredMethod("getHost", new Class[0]);
                        quickLaunchServerIp = (String)method.invoke((Object)hostAndPort, new Object[0]);
                    }
                    quickLaunchServerPort = hostAndPort.hasPort() ? hostAndPort.getPort() : 25565;
                    showQuicklaunchLoadingScreen = true;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        Launch.checkOptifineLoaded();
        return arrayList.toArray(new String[0]);
    }

    private static void optimizeJOML() {
        System.setProperty("joml.sinLookup", "true");
        System.setProperty("joml.sinLookup.bits", "11");
    }

    private static void configureLWJGL() {
        System.setProperty("org.lwjgl.glfw.checkThread0", "false");
        System.setProperty("org.lwjgl.util.NoChecks", "true");
        System.setProperty("org.lwjgl.util.DebugAllocator", "false");
    }

    private static void removeBadlionArgs(List<String> list, int n2) {
        if (n2 != -1) {
            list.remove(n2);
            list.remove(n2);
        }
    }

    private static void checkOptifineLoaded() {
        block4: {
            try {
                ClassLoader classLoader = Launch.class.getClassLoader();
                try {
                    Class.forName("Config", false, classLoader);
                }
                catch (ClassNotFoundException classNotFoundException) {
                    Class.forName("net.optifine.Config", false, classLoader);
                }
                OPTIFINE_LOADED = true;
                LOGGER.info("OF LOADED: {}", (Object)true);
            }
            catch (Throwable throwable) {
                LOGGER.info("Optifine not loaded");
                if (throwable instanceof ClassNotFoundException || throwable instanceof ClassFormatError) break block4;
                throwable.printStackTrace();
            }
        }
    }

    public static void recordOptifineVersion() {
        block5: {
            if (OPTIFINE_LOADED) {
                try {
                    Class<?> clazz;
                    ClassLoader classLoader = Launch.class.getClassLoader();
                    try {
                        clazz = Class.forName("Config", false, classLoader);
                    }
                    catch (ClassNotFoundException classNotFoundException) {
                        clazz = Class.forName("net.optifine.Config", false, classLoader);
                    }
                    Field field = clazz.getField("OF_RELEASE");
                    String string = (String)field.get(clazz);
                    LOGGER.info("OF VERSION: {}", (Object)string);
                    OPTIFINE_VERSION = string;
                }
                catch (Throwable throwable) {
                    if (throwable instanceof ClassNotFoundException || throwable instanceof ClassFormatError) break block5;
                    throwable.printStackTrace();
                }
            }
        }
    }

    private static void mutateModules() {
        try {
            Set set;
            Object object;
            Object t2;
            Optional optional;
            String string;
            Field field = Unsafe.class.getDeclaredField("theUnsafe");
            field.setAccessible(true);
            Unsafe unsafe = (Unsafe)field.get(null);
            Field field2 = MethodHandles.Lookup.class.getDeclaredField("IMPL_LOOKUP");
            MethodHandles.Lookup lookup = (MethodHandles.Lookup)unsafe.getObject(unsafe.staticFieldBase(field2), unsafe.staticFieldOffset(field2));
            MethodHandle methodHandle = lookup.findVirtual(MODULE_CLASS, "implAddOpensToAllUnnamed", MethodType.methodType(Void.TYPE, String.class));
            MethodHandle methodHandle2 = lookup.findVirtual(MODULE_CLASS, "implAddExportsToAllUnnamed", MethodType.methodType(Void.TYPE, String.class));
            MethodHandle methodHandle3 = lookup.findStatic(MODULE_LAYER_CLASS, "boot", MethodType.methodType(MODULE_LAYER_CLASS));
            MethodHandle methodHandle4 = lookup.findVirtual(MODULE_LAYER_CLASS, "findModule", MethodType.methodType(Optional.class, String.class));
            MethodHandle methodHandle5 = lookup.findVirtual(MODULE_CLASS, "getDescriptor", MethodType.methodType(MODULE_DESCRIPTOR));
            MethodHandle methodHandle6 = lookup.findVirtual(MODULE_DESCRIPTOR, "packages", MethodType.methodType(Set.class));
            Object object2 = methodHandle3.invoke();
            HashMap<String, List<String>> hashMap = new HashMap<String, List<String>>();
            hashMap.put("java.desktop", Arrays.asList("sun.awt", "sun.lwawt", "sun.lwawt.macosx", "java.awt", "java.awt.event"));
            HashMap<String, List<String>> hashMap2 = new HashMap<String, List<String>>();
            hashMap2.put("java.base", Collections.singletonList("java.lang"));
            hashMap2.put("java.desktop", Arrays.asList("sun.awt", "sun.java2d"));
            for (Map.Entry entry : hashMap.entrySet()) {
                string = (String)entry.getKey();
                optional = methodHandle4.invoke(object2, string);
                if (!optional.isPresent()) continue;
                t2 = optional.get();
                for (String string2 : (List)entry.getValue()) {
                    object = methodHandle5.invoke(t2);
                    set = methodHandle6.invoke(object);
                    if (!set.contains(string2)) {
                        LOGGER.info("Opens Didnt find package with name {}", (Object)string2);
                        continue;
                    }
                    methodHandle.invoke(t2, string2);
                    LOGGER.info("Opens Added {}", (Object)string2);
                }
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                string = (String)entry.getKey();
                optional = methodHandle4.invoke(object2, string);
                if (!optional.isPresent()) continue;
                t2 = optional.get();
                for (String string2 : (List)entry.getValue()) {
                    object = methodHandle5.invoke(t2);
                    set = methodHandle6.invoke(object);
                    if (!set.contains(string2)) {
                        LOGGER.info("Exports - Didnt find package with name {}", (Object)string2);
                        continue;
                    }
                    methodHandle2.invoke(t2, string2);
                    LOGGER.info("Exports - Added {}", (Object)string2);
                }
            }
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    static {
        LOGGER.info("Bypassing module restrictions");
        try {
            MODULE_CLASS = Class.forName("java.lang.Module");
            MODULE_LAYER_CLASS = Class.forName("java.lang.ModuleLayer");
            MODULE_DESCRIPTOR = Class.forName("java.lang.module.ModuleDescriptor");
            Launch.mutateModules();
        }
        catch (Throwable throwable) {
            LOGGER.info("Java does not have modules probably legacy jre", throwable);
        }
    }
}

