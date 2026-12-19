/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.OP;
import net.badlion.a.VQ;
import net.badlion.a.aNB;
import net.badlion.a.db;
import net.badlion.a.em;
import net.badlion.a.eq;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.SystemUtils;
import org.lwjgl.opengl.GL20;

public class er {
    private final OP dS;

    public er() {
        boolean bl2 = !SystemUtils.IS_OS_MAC_OSX || db.getInstance().fr().is1_17AndUp();
        boolean bl3 = db.iW.aeC() && bl2;
        this.dS = new OP(this.C(bl3), this.D(bl3), false, false);
        int n2 = this.dS.getProgram();
        GL20.glBindAttribLocation((int)n2, (int)0, (CharSequence)"position");
        GL20.glBindAttribLocation((int)n2, (int)1, (CharSequence)"normal");
        GL20.glBindAttribLocation((int)n2, (int)2, (CharSequence)"texCoord");
        GL20.glBindAttribLocation((int)n2, (int)3, (CharSequence)"jointIndices");
        GL20.glBindAttribLocation((int)n2, (int)4, (CharSequence)"jointWeights");
        this.dS.RE();
        this.dS.dp("projectionMatrix");
        this.dS.dp("modelViewMatrix");
        this.dS.dp("jointMatrix");
        this.dS.dp("FogStart");
        this.dS.dp("FogEnd");
        this.dS.dp("FogColor");
        this.dS.dp("lightDirection0");
        this.dS.dp("lightDirection1");
        this.dS.dp("lightMapCoords");
        this.dS.dp("enchantOverlay");
        this.dS.dp("enchantOffsets");
        this.dS.dp("ArmorColor");
        this.dS.dp("HasOverlay");
        this.dS.dp("textureSampler");
        this.dS.dp("lightSampler");
        this.dS.dp("OverlayTexture");
        this.dS.enable();
        GL20.glUniform1i((int)this.dS.dq("textureSampler"), (int)0);
        GL20.glUniform1i((int)this.dS.dq("lightSampler"), (int)1);
        GL20.glUniform1i((int)this.dS.dq("OverlayTexture"), (int)4);
        this.dS.disable();
    }

    public void a(eq eq2, em em2) {
        int n2;
        em2.pg.clear();
        for (n2 = 0; n2 < em2.pc.pH.length; ++n2) {
            em2.pc.pH[n2].get(n2 * 16, em2.pg);
        }
        aF.matrixToBuffer(5889);
        db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, aF.getMatrixBuffer(5889));
        aF.matrixToBuffer(5888);
        db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, aF.getMatrixBuffer(5888));
        db.jh.glUniformMatrix4(this.dS.dq("jointMatrix"), false, em2.pg);
        GL20.glUniform1f((int)this.dS.dq("FogStart"), (float)(VQ.adC() ? db.iW.aee() : 20000.0f));
        GL20.glUniform1f((int)this.dS.dq("FogEnd"), (float)db.iW.aef());
        GL20.glUniform4f((int)this.dS.dq("FogColor"), (float)VQ.adD(), (float)VQ.adE(), (float)VQ.adF(), (float)VQ.adG());
        GL20.glUniform3f((int)this.dS.dq("lightDirection0"), (float)aF.cFZ.x, (float)aF.cFZ.y, (float)aF.cFZ.z);
        GL20.glUniform3f((int)this.dS.dq("lightDirection1"), (float)aF.cGa.x, (float)aF.cGa.y, (float)aF.cGa.z);
        GL20.glUniform2i((int)this.dS.dq("lightMapCoords"), (int)aF.cGd.x, (int)aF.cGd.y);
        GL20.glUniform1i((int)this.dS.dq("HasOverlay"), (int)(eq2 != null && eq2.po == null ? 0 : 1));
        if (eq2 != null) {
            n2 = eq2.color;
            float f2 = (float)(n2 >> 16 & 0xFF) / 255.0f;
            float f3 = (float)(n2 >> 8 & 0xFF) / 255.0f;
            float f4 = (float)(n2 & 0xFF) / 255.0f;
            GL20.glUniform4f((int)this.dS.dq("ArmorColor"), (float)f2, (float)f3, (float)f4, (float)eq2.alpha);
            GL20.glUniform1i((int)this.dS.dq("enchantOverlay"), (int)(eq2.pq ? 1 : 0));
            GL20.glUniform2f((int)this.dS.dq("enchantOffsets"), (float)eq2.cH, (float)eq2.cI);
        } else {
            GL20.glUniform1i((int)this.dS.dq("enchantOverlay"), (int)0);
            GL20.glUniform2f((int)this.dS.dq("enchantOffsets"), (float)0.0f, (float)0.0f);
        }
    }

    public OP getShaderProgram() {
        return this.dS;
    }

    private String C(boolean bl2) {
        return (bl2 ? "#version 150\n" : "#version 120\n") + "const int MAX_JOINTS = 20;\nconst int MAX_WEIGHTS = 4;\n\n" + (bl2 ? "in" : "attribute") + " vec4 position;\n" + (bl2 ? "in" : "attribute") + " vec3 normal;\n" + (bl2 ? "in" : "attribute") + " vec2 texCoord;\n" + (bl2 ? "in" : "attribute") + " vec4 jointIndices;\n" + (bl2 ? "in" : "attribute") + " vec4 jointWeights;\n\n" + (bl2 ? "out" : "varying") + " vec3 outNormal;\n" + (bl2 ? "out" : "varying") + " vec2 outTexCoord;\n" + (bl2 ? "out" : "varying") + " float vertexDistance;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform mat4 jointMatrix[MAX_JOINTS];\n\n" + (!bl2 ? aNB.bHh() : "") + "\n\nvoid main()\n{\n\n    vec4 resultVertex = vec4(0.0);\n    vec3 resultNormal = vec3(0.0);\n\n    int count = 0;\n\n    for (int w = 0; w < MAX_WEIGHTS; w++)\n    {\n        float weight = jointWeights[w];\n\n        if (weight > 0)\n        {\n            int index = int(jointIndices[w]);\n            mat4 matrix = jointMatrix[index];\n            resultVertex += matrix * vec4(position.xyz, 1.0) * weight;\n\n            resultNormal += mat3(matrix) * normal * weight;\n            count++;\n        }\n    }\n\n    if (count == 0) {\n        resultVertex = vec4(position.xyz, 1.0);\n        resultNormal = normal;\n    }\n\n    outNormal = transpose(inverse(mat3(modelViewMatrix))) * resultNormal;\n    outTexCoord = texCoord;\n    vertexDistance = length((modelViewMatrix * position).xyz);\n\n    gl_Position = projectionMatrix * modelViewMatrix * resultVertex;\n}";
    }

    private String D(boolean bl2) {
        return (bl2 ? "#version 150\n" : "#version 120\n") + "\n#define MINECRAFT_LIGHT_POWER   (0.6)\n#define MINECRAFT_AMBIENT_LIGHT (0.4)\n\n" + (bl2 ? "in" : "varying") + " vec3 outNormal;\n" + (bl2 ? "in" : "varying") + " vec2 outTexCoord;\n" + (bl2 ? "in" : "varying") + " float vertexDistance;\n\n" + (bl2 ? "out vec4 fragColor;\n" : "\n") + "\nuniform sampler2D textureSampler;\nuniform sampler2D lightSampler;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform ivec2 lightMapCoords;\nuniform bool enchantOverlay;\nuniform vec2 enchantOffsets;\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\nuniform vec4 ArmorColor;\nuniform sampler2D OverlayTexture;\nuniform bool HasOverlay;\n\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\n\nvec4 minecraft_sample_lightmap(sampler2D lightMap, ivec2 uv) {\n    return " + (bl2 ? "texture" : "texture2D") + "(lightMap, clamp(uv / 256.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));\n}\n\nvec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {\n    lightDir0 = normalize(lightDir0);\n    lightDir1 = normalize(lightDir1);\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);\n    return vec4(color.rgb * lightAccum, color.a);\n}\n\nvoid main()\n{\n    if (enchantOverlay) {\n        vec4 color = " + (bl2 ? "texture" : "texture2D") + "(textureSampler, (outTexCoord + enchantOffsets) / 5.0).rgba;\n        if (color.a == 0.0) {\n            discard;\n        }\n\n        if (HasOverlay) {\n            vec4 overlayTexture = " + (bl2 ? "texture" : "texture2D") + "(OverlayTexture, outTexCoord);\n            color = mix(color, overlayTexture, overlayTexture.a);\n        }\n\n" + (bl2 ? "fragColor" : "gl_FragColor") + " = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n    } else {\n        vec4 color = " + (bl2 ? "texture" : "texture2D") + "(textureSampler, outTexCoord).rgba * ArmorColor;\n        if (color.a == 0.0) {\n            discard;\n        }\n\n        if (HasOverlay) {\n            vec4 overlayTexture = " + (bl2 ? "texture" : "texture2D") + "(OverlayTexture, outTexCoord);\n            color = mix(color, overlayTexture, overlayTexture.a);\n        }\n\n        vec4 lightMapColor = minecraft_sample_lightmap(lightSampler, lightMapCoords);\n        color = lightMapColor * minecraft_mix_light(lightDirection0, lightDirection1, normalize(outNormal), color);\n" + (bl2 ? "fragColor" : "gl_FragColor") + " = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n    }\n}";
    }
}

