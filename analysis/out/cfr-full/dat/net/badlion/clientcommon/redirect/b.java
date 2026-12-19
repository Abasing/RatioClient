/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.FieldNode
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.LabelNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TypeInsnNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package net.badlion.clientcommon.redirect;

import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.ProtectionDomain;
import net.badlion.clientcommon.redirect.GLTweaker;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public class b {
    private static final Logger LOGGER = LogManager.getLogger(b.class);
    private static b cpO;
    private static Method cpP;
    private final ClassLoader cpQ;
    public static boolean lF;
    private Method cpR;
    private Method cpS;
    private ClassLoader loader;

    /*
     * WARNING - void declaration
     */
    public static void a(a a2) {
        Field[] fieldArray;
        if ("true".equals(System.getenv("BLC_4_JAR_MULTICORE"))) {
            lF = true;
            return;
        }
        boolean bl2 = false;
        if (!bl2) {
            return;
        }
        try {
            fieldArray = Class.forName("jdk.internal.loader.BuiltinClassLoader");
            cpP = Class.class.getDeclaredMethod("getDeclaredFields0", Boolean.TYPE);
            cpP.setAccessible(true);
        }
        catch (ClassNotFoundException classNotFoundException) {
            LOGGER.info("Can't not find super class for shim class loader");
            return;
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
        lF = true;
        cpO = new b(ClassLoader.getSystemClassLoader().getParent(), ClassLoader.getSystemClassLoader(), a2);
        try {
            void object3;
            fieldArray = (Field[])cpP.invoke(Field.class, false);
            Field field = null;
            Object object = fieldArray;
            int n2 = ((Field[])object).length;
            boolean bl3 = false;
            while (object3 < n2) {
                Field field2 = object[object3];
                if ("modifiers".equals(field2.getName())) {
                    field = field2;
                    break;
                }
                ++object3;
            }
            field.setAccessible(true);
            fieldArray = (Field[])cpP.invoke(Class.class, false);
            object = null;
            for (Field field3 : fieldArray) {
                if (!"classLoader".equals(field3.getName())) continue;
                object = field3;
                break;
            }
            ((Field)object).setAccessible(true);
            field.set(object, ((Field)object).getModifiers() & 0xFFFFFFEF);
            ((Field)object).set(b.cpO.loader.getClass(), b.cpO.cpQ);
            fieldArray = (Field[])cpP.invoke(ClassLoader.class, false);
            Object object2 = null;
            for (Field field4 : fieldArray) {
                if (!"parent".equals(field4.getName())) continue;
                object2 = field4;
                break;
            }
            Class<?> clazz = Class.forName("jdk.internal.loader.BuiltinClassLoader");
            fieldArray = (Field[])cpP.invoke(clazz, false);
            Field field5 = null;
            for (Field field6 : fieldArray) {
                if (!"parent".equals(field6.getName())) continue;
                field5 = field6;
            }
            field5.setAccessible(true);
            field.set(field5, field5.getModifiers() & 0xFFFFFFEF);
            field5.set(ClassLoader.getSystemClassLoader(), b.cpO.loader);
            ((Field)object2).setAccessible(true);
            field.set(object2, ((Field)object2).getModifiers() & 0xFFFFFFEF);
            ((Field)object2).set(ClassLoader.getSystemClassLoader(), b.cpO.loader);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public b(ClassLoader classLoader, ClassLoader classLoader2, a a2) {
        this.cpQ = classLoader2;
        try {
            this.cpR = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE);
            this.cpR.setAccessible(true);
            this.cpS = ClassLoader.class.getDeclaredMethod("defineClass0", ClassLoader.class, Class.class, String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class, Boolean.TYPE, Integer.TYPE, Object.class);
            this.cpS.setAccessible(true);
            Class.forName(GLTweaker.class.getName());
            Class<?> clazz = this.boS();
            Constructor<?> constructor = clazz.getConstructors()[0];
            this.loader = (ClassLoader)constructor.newInstance(classLoader);
            Field field = this.loader.getClass().getDeclaredField("callback");
            field.set(this.loader, a2.a(this));
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public Class<?> findClass(String string) {
        if (string.startsWith("net.badlion") || string.startsWith("com.mojang") || string.startsWith("net.minecraft") || string.startsWith("net.optifine")) {
            if (string.equals("net.badlion.client.redirect.RenderThread")) {
                return null;
            }
            String string2 = "/" + string.replace(".", "/") + ".class";
            InputStream inputStream = GLTweaker.class.getResourceAsStream(string2);
            byte[] byArray = GLTweaker.hookClass(null, inputStream);
            if (byArray != null) {
                try {
                    return (Class)this.cpR.invoke((Object)this.cpQ, string, byArray, 0, byArray.length);
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
        }
        return null;
    }

    private Class<?> boS() {
        ClassNode classNode = new ClassNode();
        classNode.version = 52;
        classNode.name = "jdk/internal/loader/ClassBridge";
        classNode.access = 1;
        classNode.superName = "jdk/internal/loader/BuiltinClassLoader";
        classNode.fields.add(new FieldNode(1, "callback", "Ljava/util/function/Function;", "Ljava/util/function/Function<Ljava/lang/String;Ljava/lang/Class<*>;>;", null));
        MethodNode methodNode = new MethodNode(1, "<init>", "(Ljdk/internal/loader/BuiltinClassLoader;)V", null, null);
        methodNode.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        methodNode.instructions.add((AbstractInsnNode)new InsnNode(1));
        methodNode.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        methodNode.instructions.add((AbstractInsnNode)new InsnNode(1));
        methodNode.instructions.add((AbstractInsnNode)new MethodInsnNode(183, "jdk/internal/loader/BuiltinClassLoader", "<init>", "(Ljava/lang/String;Ljdk/internal/loader/BuiltinClassLoader;Ljdk/internal/loader/URLClassPath;)V", false));
        methodNode.instructions.add((AbstractInsnNode)new InsnNode(177));
        methodNode.maxLocals = 2;
        methodNode.maxStack = 4;
        MethodNode methodNode2 = new MethodNode(4, "loadClassOrNull", "(Ljava/lang/String;Z)Ljava/lang/Class;", "(Ljava/lang/String;Z)Ljava/lang/Class<*>;", null);
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        methodNode2.instructions.add((AbstractInsnNode)new FieldInsnNode(180, classNode.name, "callback", "Ljava/util/function/Function;"));
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        methodNode2.instructions.add((AbstractInsnNode)new MethodInsnNode(185, "java/util/function/Function", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true));
        methodNode2.instructions.add((AbstractInsnNode)new TypeInsnNode(192, "java/lang/Class"));
        LabelNode labelNode = new LabelNode();
        methodNode2.instructions.add((AbstractInsnNode)new InsnNode(89));
        methodNode2.instructions.add((AbstractInsnNode)new JumpInsnNode(198, labelNode));
        methodNode2.instructions.add((AbstractInsnNode)new InsnNode(176));
        methodNode2.instructions.add((AbstractInsnNode)labelNode);
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        methodNode2.instructions.add((AbstractInsnNode)new VarInsnNode(21, 2));
        methodNode2.instructions.add((AbstractInsnNode)new MethodInsnNode(183, "jdk/internal/loader/BuiltinClassLoader", "loadClassOrNull", "(Ljava/lang/String;Z)Ljava/lang/Class;", false));
        methodNode2.instructions.add((AbstractInsnNode)new InsnNode(176));
        methodNode2.maxLocals = 3;
        methodNode2.maxStack = 3;
        classNode.methods.add(methodNode);
        classNode.methods.add(methodNode2);
        ClassWriter classWriter = new ClassWriter(0);
        classNode.accept((ClassVisitor)classWriter);
        byte[] byArray = classWriter.toByteArray();
        try {
            return (Class)this.cpS.invoke(null, null, ClassLoader.getSystemClassLoader().getClass(), classNode.name.replace("/", "."), byArray, 0, byArray.length, null, true, 4, null);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    static {
        lF = false;
    }

    public static interface a {
        public Object a(b var1);
    }
}

