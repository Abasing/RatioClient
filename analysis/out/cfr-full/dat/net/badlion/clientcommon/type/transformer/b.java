/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.Handle
 *  org.objectweb.asm.Label
 *  org.objectweb.asm.MethodVisitor
 */
package net.badlion.clientcommon.type.transformer;

import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

public class b
extends MethodVisitor {
    protected boolean arJ = false;

    public b(int n2, MethodVisitor methodVisitor) {
        super(n2, methodVisitor);
    }

    public void visitFrame(int n2, int n3, Object[] objectArray, int n4, Object[] objectArray2) {
        if (!this.arJ) {
            super.visitFrame(n2, n3, objectArray, n4, objectArray2);
        }
    }

    public void visitInsn(int n2) {
        if (!this.arJ) {
            super.visitInsn(n2);
        }
    }

    public void visitIntInsn(int n2, int n3) {
        if (!this.arJ) {
            super.visitIntInsn(n2, n3);
        }
    }

    public void visitVarInsn(int n2, int n3) {
        if (!this.arJ) {
            super.visitVarInsn(n2, n3);
        }
    }

    public void visitTypeInsn(int n2, String string) {
        if (!this.arJ) {
            super.visitTypeInsn(n2, string);
        }
    }

    public void visitTryCatchBlock(Label label, Label label2, Label label3, String string) {
        if (!this.arJ) {
            super.visitTryCatchBlock(label, label2, label3, string);
        }
    }

    public void visitFieldInsn(int n2, String string, String string2, String string3) {
        if (!this.arJ) {
            super.visitFieldInsn(n2, string, string2, string3);
        }
    }

    public void visitMethodInsn(int n2, String string, String string2, String string3) {
        if (!this.arJ) {
            super.visitMethodInsn(n2, string, string2, string3);
        }
    }

    public void visitMethodInsn(int n2, String string, String string2, String string3, boolean bl2) {
        if (!this.arJ) {
            super.visitMethodInsn(n2, string, string2, string3, bl2);
        }
    }

    public void visitInvokeDynamicInsn(String string, String string2, Handle handle, Object ... objectArray) {
        if (!this.arJ) {
            super.visitInvokeDynamicInsn(string, string2, handle, objectArray);
        }
    }

    public void visitJumpInsn(int n2, Label label) {
        if (!this.arJ) {
            super.visitJumpInsn(n2, label);
        }
    }

    public void visitLabel(Label label) {
        if (!this.arJ) {
            super.visitLabel(label);
        }
    }

    public void visitLdcInsn(Object object) {
        if (!this.arJ) {
            super.visitLdcInsn(object);
        }
    }

    public void visitLocalVariable(String string, String string2, String string3, Label label, Label label2, int n2) {
        if (!this.arJ) {
            super.visitLocalVariable(string, string2, string3, label, label2, n2);
        }
    }

    public void visitLineNumber(int n2, Label label) {
        if (!this.arJ) {
            super.visitLineNumber(n2, label);
        }
    }

    public void visitIincInsn(int n2, int n3) {
        if (!this.arJ) {
            super.visitIincInsn(n2, n3);
        }
    }

    public void visitMaxs(int n2, int n3) {
        if (!this.arJ) {
            super.visitMaxs(n2, n3);
        }
    }

    public void visitEnd() {
        if (!this.arJ) {
            super.visitEnd();
        }
    }
}

