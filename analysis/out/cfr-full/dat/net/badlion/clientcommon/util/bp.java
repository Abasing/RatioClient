/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.clientcommon.util;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.OP;
import net.badlion.a.aCN;
import net.badlion.a.aKq;
import net.badlion.a.aKt;
import net.badlion.a.aNB;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aK;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class bp {
    private List<auh> aAw = new ArrayList<auh>();
    private List<auh> aqk = new ArrayList<auh>();
    private final int lG;
    private final int amN;
    private final OP dS = new OP(a.lK, a.anb, false, false);
    private final aK aqg;
    private boolean aql = false;

    public bp() {
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)0, (CharSequence)"position");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)1, (CharSequence)"texCoord");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)2, (CharSequence)"color");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)3, (CharSequence)"outlineColor");
        this.dS.RE();
        this.dS.dp("projectionMatrix");
        this.dS.dp("windowSize");
        this.dS.dp("outlineSize");
        this.dS.dp("rounded");
        this.dS.dp("roundFlags");
        this.aqg = new aK();
        this.aqg.flip();
        this.lG = aKt.bDY();
        aKt.iO(this.lG);
        this.amN = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBz(), (int)35048);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)52, (long)0L);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)52, (long)12L);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)4, (int)5126, (boolean)false, (int)52, (long)20L);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5126, (boolean)false, (int)52, (long)36L);
        aKt.iO(db.iW.aeI());
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
    }

    public void bCq() {
        Object object;
        if (this.aAw.isEmpty()) {
            return;
        }
        if (this.aql || !this.aqk.isEmpty()) {
            this.Qk();
            this.aql = false;
        }
        db.iW.aen();
        db.iW.adZ();
        this.dS.enable();
        this.updateUniforms();
        aKt.iO(this.lG);
        for (int i2 = 0; i2 < this.aAw.size(); ++i2) {
            object = this.aAw.get(i2);
            ((auh)object).aF(this.aAw);
            if (!((auh)object).bij() && !((auh)object).bik()) continue;
            GL20.glUniform1i((int)this.dS.dq("rounded"), (int)(((auh)object).bin() ? 1 : 0));
            GL20.glUniform2f((int)this.dS.dq("windowSize"), (float)((auh)object).getWidth(), (float)((auh)object).getHeight());
            GL20.glUniform1f((int)this.dS.dq("outlineSize"), (float)(((auh)object).bik() ? ((auh)object).bip() : 0.0f));
            GL20.glUniform1f((int)this.dS.dq("roundFlags"), (float)((auh)object).bio());
            GL11.glDrawArrays((int)4, (int)(i2 * 6), (int)6);
        }
        aKt.iO(db.iW.aeI());
        this.dS.disable();
        db.iW.aem();
        List<auh> list = this.aAw;
        object = this.aqk;
        this.aqk = list;
        object.clear();
        this.aAw = object;
    }

    public void a(auh auh2, float f2, float f3, float f4, float f5, aCN aCN2) {
        boolean bl2;
        this.aAw.add(auh2);
        boolean bl3 = auh2.b(f2, f3, f4, f5, aCN2);
        if (bl3) {
            this.aql = true;
        }
        if (!(bl2 = this.aqk.remove(auh2))) {
            this.aql = true;
        }
    }

    private void updateUniforms() {
        int n2 = Math.max(1, db.minecraft.UH());
        int n3 = Math.max(1, db.minecraft.UI());
        float f2 = db.getInstance().fD().isOpen() ? 3000.0f : 0.0f;
        aF.glPushMatrix(false);
        aF.identity(false);
        aF.glOrtho(0.0f, n2, 0.0f, n3, 1000.0f, db.getInstance().fr().is1_20AndUp() ? 25000.0f : 3500.0f + f2, false);
        aF.glTranslatef(0.0f, 0.0f, -1900.0f, false);
        aF.matrixToBuffer(aF.cFV);
        aF.glPopMatrix(false);
        db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, aF.getMatrixBuffer(aF.cFV));
    }

    private void Qk() {
        this.aqg.clear();
        for (auh auh2 : this.aAw) {
            this.aqg.d(auh2.PF());
        }
        this.aqg.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBz(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
    }

    private static class a {
        private static final String VERSION = aKq.bDU() ? "#version 120\n" : "#version 150\n";
        private static final String cHc = aKq.bDU() ? "attribute" : "in";
        private static final String cHd = aKq.bDU() ? "varying" : "out";
        private static final String cHe = aKq.bDU() ? "varying" : "in";
        public static String lK = VERSION + "\n" + cHc + " vec3 position;\n" + cHc + " vec2 texCoord;\n" + cHc + " vec4 color;\n" + cHc + " vec4 outlineColor;\n\n" + cHd + " vec4 vertexColor;\n" + cHd + " vec2 outTexCoord;\n" + cHd + " vec4 ooutlineColor;\n\nuniform mat4 projectionMatrix;\n\nvoid main() {\n    vertexColor = color;\n    outTexCoord = texCoord;\n    ooutlineColor = outlineColor;\n\n    vec4 glPos = projectionMatrix * vec4(position.x, position.y, position.z, 1.0);\n    glPos.y = -glPos.y; // Flipped y coordinates\n\n    gl_Position = glPos;\n}\n";
        public static String anb = VERSION + "\n" + cHe + " vec4 vertexColor;\n" + cHe + " vec2 outTexCoord;\n" + cHe + " vec4 ooutlineColor;\n\n" + (aKq.bDU() ? "" : "out vec4 fragColor;\n") + "\nuniform vec2 windowSize;\nuniform float outlineSize;\nuniform bool rounded;\nuniform float roundFlags;\n\nfloat roundedBox(in vec2 centerCoord, in vec2 halfSize, in float radius) {\n    return length(max(abs(centerCoord) - halfSize + radius, 0.0)) - radius;\n}\n\nvoid main() {\n\t float smallerEdge = min(windowSize.x, windowSize.y);\n    float radius = min(8.0, smallerEdge * 0.4);\n    vec2 coords = outTexCoord * windowSize;\n    vec2 halfSize = 0.5 * windowSize.xy;\n    vec2 center = coords - halfSize;\n    vec2 dirVector = normalize(center);\n    float angle = atan(dirVector.y, dirVector.x) + radians(180.0);\n    angle = floor(angle / radians(360.0) * 4.0);\n    vec4 c = vertexColor;\n\n    if (rounded && " + aNB.am("roundFlags", "angle") + " == 1.0) {\n        float box = roundedBox(center, halfSize - outlineSize, radius);\n        c = c * smoothstep(0.0, -1.0, box);\n\n        if (outlineSize > 0.0 && box > 0.0) {\n            vec4 col = mix(c, ooutlineColor, smoothstep(-1.0, 0.0, box));\n            box = roundedBox(center, halfSize, radius);\n            c = col * smoothstep(1.0, 0.0, box);\n        }\n    } else {\n        if (coords.x < outlineSize || coords.x > windowSize.x - outlineSize || coords.y < outlineSize || coords.y > windowSize.y - outlineSize) {\n            c = ooutlineColor;\n        } else {\n            c = vertexColor;\n        }\n    }\n\n    if (c.a == 0) discard;\n" + (aKq.bDU() ? "gl_FragColor = c;\n" : "fragColor = c;\n") + "}";

        private a() {
        }
    }
}

