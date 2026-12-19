/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.commons.lang3.math.NumberUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.jetbrains.annotations.TestOnly
 */
package net.badlion.clientcommon.mods.importer;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import net.badlion.a.No;
import net.badlion.a.YB;
import net.badlion.a.YC;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.l;
import net.badlion.clientcommon.mods.importer.MappingFile;
import net.badlion.clientcommon.mods.importer.b;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.U;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.TestOnly;

public class a
extends b {
    private static final Logger LOGGER = LogManager.getLogger(a.class);
    private int aSJ;

    @TestOnly
    public a(YC yC2, String string, String string2, String string3) {
        super(yC2, Paths.get(string, new String[0]), string2, string3);
    }

    public a(YC yC2) {
        super(yC2, Paths.get(System.getProperty("user.home", "."), ".lunarclient/settings/game/"), "mods.json", "lmapping.json");
    }

    @Override
    public void aoY() {
        JsonObject jsonObject;
        if (db.getInstance().fu().gZ() > 1) {
            return;
        }
        MappingFile mappingFile = this.apa();
        if (mappingFile == null) {
            return;
        }
        List<Path> list = this.aoZ();
        if (list.isEmpty()) {
            LOGGER.debug("We didnt find any profiles to import");
            return;
        }
        int n2 = 0;
        YB yB2 = null;
        for (Path path : list) {
            Yl yl2 = this.aSN.aoc();
            if (yl2 == null) continue;
            yl2.registerMods();
            if (!this.a(yl2, path, mappingFile)) continue;
            yB2 = yl2.getModProfileInfo();
            ++n2;
        }
        this.aSN.anX();
        if (yB2 != null) {
            jsonObject = yB2;
            db.minecraft.q(() -> this.aSN.j((YB)jsonObject));
        }
        LOGGER.info("Successfully imported {}", (Object)n2);
        jsonObject = new JsonObject();
        jsonObject.addProperty("profiles_imported", (Number)n2);
        jsonObject.addProperty("profile_version", (Number)this.aSJ);
        db.getInstance().fn().a(No.PROFILES_IMPORTED, jsonObject);
    }

    private boolean a(Yl yl2, Path path, MappingFile mappingFile) {
        JsonObject jsonObject;
        Throwable throwable;
        BufferedReader bufferedReader;
        YB yB2 = yl2.getModProfileInfo();
        try {
            bufferedReader = Files.newBufferedReader(path);
            throwable = null;
            try {
                jsonObject = (JsonObject)db.iR.fromJson((Reader)bufferedReader, JsonObject.class);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                if (bufferedReader != null) {
                    if (throwable != null) {
                        try {
                            bufferedReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                    } else {
                        bufferedReader.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to deserialize their profile into JsonObject", (Throwable)iOException);
            return false;
        }
        if (this.a(mappingFile, jsonObject)) {
            return false;
        }
        bufferedReader = this.aSN.aoq().toJsonTree((Object)yl2).getAsJsonObject();
        throwable = bufferedReader.getAsJsonArray("boxes");
        Map<String, l> map = mappingFile.quadrantMap();
        MappingFile.BoxMapping boxMapping = mappingFile.boxMapping();
        String string = mappingFile.modEnabled();
        for (MappingFile.ModMapping modMapping : mappingFile.modMappings()) {
            String string2 = modMapping.modName().theirs;
            String string3 = modMapping.modName().ours;
            JsonElement jsonElement = jsonObject.get(string2);
            JsonElement jsonElement2 = bufferedReader.get(string3);
            if (jsonElement == null || jsonElement2 == null) continue;
            JsonObject jsonObject2 = jsonElement.getAsJsonObject();
            JsonObject jsonObject3 = jsonElement2.getAsJsonObject();
            JsonElement jsonElement3 = jsonObject2.get(string);
            if (jsonElement3 != null) {
                boolean bl2 = jsonElement3.getAsBoolean();
                jsonObject3.addProperty("enabled", Boolean.valueOf(bl2));
            }
            a.b(jsonObject2, jsonObject3);
            JsonElement jsonElement4 = jsonObject2.get(boxMapping.x());
            JsonElement jsonElement5 = jsonObject2.get(boxMapping.y());
            JsonElement jsonElement6 = jsonObject2.get(boxMapping.quadrant());
            if (jsonElement4 == null || jsonElement5 == null || jsonElement6 == null || modMapping.modName().actualName == null) continue;
            String string4 = jsonElement6.getAsString();
            l l2 = map.get(string4);
            if (l2 == null) {
                LOGGER.debug("box had an invalid quadrant type {}", (Object)string4);
            }
            double d2 = jsonElement4.getAsDouble();
            double d3 = jsonElement5.getAsDouble();
            Yq yq2 = yl2.getModFromName(modMapping.modName().actualName);
            this.a(yq2, l2, d2, d3, (JsonArray)throwable);
        }
        return this.a((JsonObject)bufferedReader, yB2);
    }

    private static void b(JsonObject jsonObject, JsonObject jsonObject2) {
        JsonElement jsonElement = jsonObject.get("options");
        JsonElement jsonElement2 = jsonObject2.get("graphicModeSettings");
        if (jsonElement != null && jsonElement2 != null) {
            JsonObject jsonObject3 = jsonElement.getAsJsonObject();
            JsonObject jsonObject4 = jsonElement2.getAsJsonObject();
            a.a(jsonObject3, jsonObject4, "textColor");
            a.a(jsonObject3, jsonObject4, "backgroundColor");
        }
    }

    private static void a(JsonObject jsonObject, JsonObject jsonObject2, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        JsonElement jsonElement2 = jsonObject2.get(string);
        if (jsonElement != null && jsonElement2 != null) {
            int n2 = jsonElement.getAsJsonObject().get("value").getAsInt();
            U u2 = new U(n2);
            JsonElement jsonElement3 = db.iR.toJsonTree((Object)u2);
            JsonObject jsonObject3 = jsonElement2.getAsJsonObject();
            jsonObject3.add("color", jsonElement3);
            jsonObject3.addProperty("set", Boolean.valueOf(true));
        }
    }

    private void a(Yq yq2, @Nullable l l2, double d2, double d3, JsonArray jsonArray) {
        f f2;
        if (yq2 instanceof bF) {
            f2 = ((bF)yq2).mz();
            if (l2 == null) {
                l2 = f2.getQuadrant();
            }
        } else {
            LOGGER.debug("Mod box not supported");
            return;
        }
        d2 = (d2 - (double)l2.getQuadrantX()) / (double)l2.getWidth();
        d3 = (d3 - (double)l2.getQuadrantY()) / (double)l2.getHeight();
        f2.setPosition(l2, (float)d2, (float)d3);
        JsonElement jsonElement = this.aSN.aoq().toJsonTree((Object)f2, f.class);
        jsonArray.add(jsonElement);
    }

    private boolean a(JsonObject jsonObject, YB yB2) {
        String string = this.aSN.aoq().toJson((JsonElement)jsonObject);
        try {
            this.aSN.a(new File(this.aSN.aoo(), FilenameUtils.getName((String)(yB2.getName() + ".zip"))), this.aSN.aoq().toJson((Object)yB2), string);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to save imported profile {}", (Object)yB2.getName(), (Object)exception);
            return false;
        }
        this.aSN.k(yB2);
        LOGGER.info("Imported profile {}", (Object)yB2.getName());
        return true;
    }

    private boolean a(MappingFile mappingFile, @NotNull JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("version");
        if (jsonElement == null) {
            LOGGER.warn("Failed to get version from profile");
            return true;
        }
        int n2 = jsonElement.getAsInt();
        if (n2 != NumberUtils.toInt((String)mappingFile.supportedVersion(), (int)-1)) {
            LOGGER.warn("Mod profile version does not match supported skipping {}", (Object)n2);
            return true;
        }
        this.aSJ = n2;
        return false;
    }
}

