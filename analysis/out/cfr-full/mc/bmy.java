/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Maps
 *  com.google.common.io.Files
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.base.Charsets;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmy {
    private static final Logger a = LogManager.getLogger();
    private final Map<String, File> b = Maps.newHashMap();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public bmy(File file, String string) {
        if (string == null) {
            return;
        }
        File file2 = new File(file, "objects");
        cfr_renamed_1 = new File(file, "indexes/" + string + ".json");
        BufferedReader cfr_renamed_0 = null;
        try {
            cfr_renamed_0 = Files.newReader((File)cfr_renamed_1, (Charset)Charsets.UTF_8);
            JsonObject jsonObject = new JsonParser().parse((Reader)cfr_renamed_0).getAsJsonObject();
            cfr_renamed_1 = ni.a(jsonObject, "objects", null);
            if (cfr_renamed_1 != null) {
                for (Map.Entry entry : cfr_renamed_1.entrySet()) {
                    JsonObject jsonObject2 = (JsonObject)entry.getValue();
                    String cfr_renamed_2 = (String)entry.getKey();
                    String[] cfr_renamed_4 = cfr_renamed_2.split("/", 2);
                    String cfr_renamed_5 = cfr_renamed_4.length == 1 ? cfr_renamed_4[0] : cfr_renamed_4[0] + ":" + cfr_renamed_4[1];
                    String cfr_renamed_6 = ni.h(jsonObject2, "hash");
                    File cfr_renamed_7 = new File(file2, cfr_renamed_6.substring(0, 2) + "/" + cfr_renamed_6);
                    this.b.put(cfr_renamed_5, cfr_renamed_7);
                }
            }
        }
        catch (JsonParseException jsonParseException) {
            a.error("Unable to parse resource index file: " + cfr_renamed_1);
        }
        catch (FileNotFoundException fileNotFoundException) {
            a.error("Can't find the resource index file: " + cfr_renamed_1);
        }
        finally {
            IOUtils.closeQuietly((Reader)cfr_renamed_0);
        }
    }

    public Map<String, File> a() {
        return this.b;
    }
}

