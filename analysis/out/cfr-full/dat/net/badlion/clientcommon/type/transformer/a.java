/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.FieldVisitor
 *  org.objectweb.asm.MethodVisitor
 */
package net.badlion.clientcommon.type.transformer;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.aJp;
import net.badlion.clientcommon.type.transformer.c;
import net.badlion.clientcommon.type.transformer.d;
import net.badlion.clientcommon.type.transformer.e;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;

public class a
extends ClassVisitor {
    private Map<e, Class<? extends MethodVisitor>> cBM = new HashMap<e, Class<? extends MethodVisitor>>();
    private Map<c, Integer> cBN = new HashMap<c, Integer>();
    private Map<e, Integer> cBO = new HashMap<e, Integer>();
    private List<d> innerClasses = new ArrayList<d>();
    private List<e> cBP = new ArrayList<e>();
    private List<c> cBQ = new ArrayList<c>();
    private final Class cBR;
    private boolean cBS = false;

    public a(int n2, ClassWriter classWriter, Class clazz) {
        this(n2, classWriter, false, clazz);
    }

    public a(int n2, ClassWriter classWriter, boolean bl2, Class clazz) {
        super(n2, (ClassVisitor)classWriter);
        this.cBS = bl2;
        this.cBR = clazz;
    }

    public void a(String string, String string2, String string3, int n2) {
        this.innerClasses.add(new d(string, string2, string3, n2));
    }

    public void a(String string, String string2, Class<? extends MethodVisitor> clazz) {
        this.a(new e(string, string2), clazz);
    }

    public void a(e e2, Class<? extends MethodVisitor> clazz) {
        this.cBM.put(e2, clazz);
    }

    public void d(String string, String string2, int n2) {
        this.a(new e(string, string2), n2);
    }

    public void a(e e2, int n2) {
        this.cBO.put(e2, n2);
    }

    public void e(String string, String string2, int n2) {
        this.a(new c(string, string2), n2);
    }

    public void a(c c2, int n2) {
        this.cBN.put(c2, n2);
    }

    public void visitSource(String string, String string2) {
        super.visitSource(string, string2);
        for (d d2 : this.innerClasses) {
            this.visitInnerClass(d2.getName(), d2.bzL(), d2.bzM(), d2.getAccess());
        }
    }

    public FieldVisitor visitField(int n2, String string, String string2, String string3, Object object) {
        c c2 = new c(string, string2);
        if (this.cBN.containsKey(c2)) {
            this.cBQ.add(c2);
            n2 = this.cBN.get(c2);
        }
        return super.visitField(n2, string, string2, string3, object);
    }

    public MethodVisitor visitMethod(int n2, String string, String string2, String string3, String[] stringArray) {
        e e2 = new e(string, string2);
        if (this.cBO.containsKey(e2)) {
            this.cBP.add(e2);
            n2 = this.cBO.get(e2);
        }
        MethodVisitor methodVisitor = super.visitMethod(n2, string, string2, string3, stringArray);
        if (this.cBM.containsKey(e2)) {
            this.cBP.add(e2);
            Class<? extends MethodVisitor> clazz = this.cBM.get(e2);
            try {
                Constructor<? extends MethodVisitor> constructor = clazz.getConstructor(Integer.TYPE, MethodVisitor.class);
                constructor.setAccessible(true);
                MethodVisitor methodVisitor2 = constructor.newInstance(this.api, methodVisitor);
                if (methodVisitor2 instanceof aJp) {
                    ((aJp)methodVisitor2).a(e2, n2, this.cBR);
                }
                return methodVisitor2;
            }
            catch (Exception exception) {
                System.out.println("Error visiting method: " + string + " desc: " + string2 + " err: " + exception.getClass().getSimpleName() + " -> " + exception.getMessage());
            }
        }
        return methodVisitor;
    }

    public ClassWriter bzH() {
        return (ClassWriter)this.cv;
    }

    public boolean bzI() {
        return this.cBS;
    }

    public Map<e, Class<? extends MethodVisitor>> bzJ() {
        return this.cBM;
    }

    public Class bzK() {
        return this.cBR;
    }

    public void visitEnd() {
        super.visitEnd();
        for (c object : this.cBN.keySet()) {
            if (this.cBQ.contains(object)) continue;
            System.out.println("ERROR: " + this.cBR.getName() + " Failed to visit field: " + object.getName() + " type: " + object.getType());
        }
        for (e e2 : this.cBO.keySet()) {
            if (this.cBP.contains(e2)) continue;
            System.out.println("ERROR: " + this.cBR.getName() + " Failed to visit method: " + e2.getName() + " type: " + e2.getSignature());
        }
        for (e e3 : this.cBM.keySet()) {
            if (this.cBP.contains(e3)) continue;
            System.out.println("ERROR: " + this.cBR.getName() + " Failed to visit method: " + e3.getName() + " type: " + e3.getSignature());
        }
    }
}

