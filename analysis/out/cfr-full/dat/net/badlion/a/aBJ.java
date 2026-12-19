/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.XG;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBC;
import net.badlion.a.db;
import net.badlion.a.dh;
import net.badlion.a.fq;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class abj
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(abj.class);
    private static Thread aUG;
    public static boolean initialized;

    private static synchronized void aqP() {
        if (aUG != null) {
            return;
        }
        aUG = new aBC();
        aUG.start();
    }

    public abj() {
        super(LC.cW("Mumble Link"), LC.cW("Link Mumble 3D sound to Minecraft"), false, new Yv[0]);
        this.iconDimension = new aU(80, 80);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917040-Mumble-Link-Mod");
        abj.aqP();
        this.hasModOptions = false;
    }

    @Override
    public void init() {
        this.registerEvent(a.MOTION_UPDATE);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fq && initialized && this.isEnabled()) {
            try {
                Yc yc2 = db.minecraft.kA();
                UP uP2 = db.minecraft.UP();
                UI uI2 = db.minecraft.Vj();
                Vector3dc vector3dc = uP2.WJ();
                Vector3dc vector3dc2 = uP2.WK();
                Vector3dc vector3dc3 = uI2.WJ();
                Vector3dc vector3dc4 = uI2.WK();
                JsonArray jsonArray = new JsonArray();
                jsonArray.add((JsonElement)this.z(yc2.and()));
                jsonArray.add((JsonElement)this.z(yc2.ane()));
                jsonArray.add((JsonElement)this.z(yc2.anf()));
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("name", (JsonElement)new JsonPrimitive(uP2.getName()));
                jsonObject.add("worldSpawn", (JsonElement)jsonArray);
                jsonObject.add("dimension", (JsonElement)new JsonPrimitive((Number)uP2.getDimension()));
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.add("domain", (JsonElement)new JsonPrimitive("AllTalk"));
                dh dh2 = db.getInstance().getWrapper();
                int n2 = dh2.updateMumbleContext(jsonObject.toString(), jsonObject2.toString());
                int n3 = dh2.updateMumblePosition(Float.parseFloat(Double.toString(uP2.lO())), Float.parseFloat(Double.toString(uP2.lQ())), Float.parseFloat(Double.toString(uP2.lP())), Float.parseFloat(Double.toString(vector3dc.x())), Float.parseFloat(Double.toString(vector3dc.z())), Float.parseFloat(Double.toString(vector3dc.y())), Float.parseFloat(Double.toString(vector3dc2.x())), Float.parseFloat(Double.toString(vector3dc2.z())), Float.parseFloat(Double.toString(vector3dc2.y())), Float.parseFloat(Double.toString(uI2.lO())), Float.parseFloat(Double.toString(uI2.lQ())), Float.parseFloat(Double.toString(uI2.lP())), Float.parseFloat(Double.toString(vector3dc3.x())), Float.parseFloat(Double.toString(vector3dc3.z())), Float.parseFloat(Double.toString(vector3dc3.y())), Float.parseFloat(Double.toString(vector3dc4.x())), Float.parseFloat(Double.toString(vector3dc4.z())), Float.parseFloat(Double.toString(vector3dc4.y())));
                if (n2 != 0 || n3 != 0) {
                    throw new Exception("Invalid result : " + n2 + " | " + n3);
                }
            }
            catch (Throwable throwable) {
                LOGGER.error("Failed to update Mumble Link : " + throwable.getMessage());
            }
        }
        super.onEvent(event);
    }

    private JsonPrimitive z(double d2) {
        int n2 = XG.w(d2);
        if ((double)n2 == d2) {
            return new JsonPrimitive((Number)n2);
        }
        return new JsonPrimitive((Number)d2);
    }

    static {
        initialized = false;
    }
}

