/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.aBN;
import net.badlion.a.eq;
import net.badlion.a.ey;

@aBN
public class ex {
    public String name = "";
    public String primaryMesh = "";
    public float scale = 1.0f;
    public float scaleGui = 1.0f;
    public float scaleItems = 1.0f;
    public boolean renderHeldItems = true;
    public Map<String, ey> leftHands = new HashMap<String, ey>();
    public Map<String, ey> rightHands = new HashMap<String, ey>();
    public String head = "head";
    public Map<String, eq> meshes = new HashMap<String, eq>();

    public void a(ex ex2) {
        this.name = ex2.name;
        this.primaryMesh = ex2.primaryMesh;
        this.scale = ex2.scale;
        this.scaleGui = ex2.scaleGui;
        this.scaleItems = ex2.scaleItems;
        this.renderHeldItems = ex2.renderHeldItems;
        this.head = ex2.head;
        this.leftHands.clear();
        this.rightHands.clear();
        this.meshes.clear();
        for (Map.Entry<String, ey> entry : ex2.leftHands.entrySet()) {
            this.leftHands.put(entry.getKey(), entry.getValue().kd());
        }
        for (Map.Entry<String, ey> entry : ex2.rightHands.entrySet()) {
            this.rightHands.put(entry.getKey(), entry.getValue().kd());
        }
        for (Map.Entry<String, Object> entry : ex2.meshes.entrySet()) {
            this.meshes.put(entry.getKey(), ((eq)entry.getValue()).kc());
        }
    }
}

