/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.util.Collections;
import net.badlion.a.OP;
import net.badlion.a.aNB;
import org.lwjgl.opengl.GL20;

public class awr {
    private static OP Vx;

    private static String bkg() {
        return "#version " + aNB.VERSION + "\n\n" + aNB.cHc + "vec2 pos;\n\n" + aNB.cTl + "vec2 uv;\n\nvoid main() {\n\tgl_Position = vec4(pos.x, pos.y, 0.0, 1.0);\n\tuv = (pos + 1.0) / 2.0;\n}\n";
    }

    private static String bkh() {
        return "#version " + aNB.VERSION + "\n\nuniform sampler2D accumulationTexture;\nuniform sampler2D entityTexture;\nuniform float dim;\n\n" + (aNB.cTj ? "out vec4 fragColor;\n" : "") + aNB.cTk + "vec2 uv;\n\nvoid main() {\n\tvec4 accumulationColor = " + aNB.anw + "(accumulationTexture, uv);\n\tvec4 entityColor = " + aNB.anw + "(entityTexture, uv);\n\tif (entityColor.a > 0.0) {\n" + (aNB.cTj ? "fragColor" : "gl_FragColor") + " = vec4(entityColor.rgb, 1.0);\n\t} else {\n" + (aNB.cTj ? "fragColor" : "gl_FragColor") + " = vec4(accumulationColor.rgb, accumulationColor.a * dim);\n\t}\n}\n";
    }

    public static OP bki() {
        if (Vx == null) {
            OP oP2 = new OP(awr.bkg(), awr.bkh(), Collections.singletonList("pos"));
            oP2.dp("accumulationTexture");
            oP2.dp("entityTexture");
            oP2.dp("dim");
            oP2.enable();
            GL20.glUniform1i((int)oP2.dq("accumulationTexture"), (int)5);
            GL20.glUniform1i((int)oP2.dq("entityTexture"), (int)6);
            oP2.disable();
            Vx = oP2;
        }
        return Vx;
    }
}

