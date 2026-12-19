/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefFrame
 *  org.cef.browser.CefMessageRouter$CefMessageRouterConfig
 *  org.cef.callback.CefQueryCallback
 *  org.cef.handler.CefMessageRouterHandlerAdapter
 */
package net.badlion.clientcommon.cef;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.aBP;
import net.badlion.a.dB;
import net.badlion.a.db;
import net.badlion.clientcommon.cef.JSCallback;
import net.badlion.clientcommon.cef.Param;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.browser.CefMessageRouter;
import org.cef.callback.CefQueryCallback;
import org.cef.handler.CefMessageRouterHandlerAdapter;

public class a
extends CefMessageRouterHandlerAdapter {
    private static final Logger LOGGER = LogManager.getLogger(a.class);
    private static final a mR = new a();
    private final Map<Integer, Map<String, Pair<Object, a>>> mS = new HashMap<Integer, Map<String, Pair<Object, a>>>();
    private final JsonParser mT = new JsonParser();

    private a() {
    }

    public static CefMessageRouter.CefMessageRouterConfig gy() {
        return new CefMessageRouter.CefMessageRouterConfig("blcQuery", "blcCancel");
    }

    @aBP
    public boolean onQuery(CefBrowser cefBrowser, CefFrame cefFrame, long l2, String string, boolean bl2, CefQueryCallback cefQueryCallback) {
        String string2 = null;
        try {
            JsonObject jsonObject = this.mT.parse(string).getAsJsonObject();
            String string3 = jsonObject.get("functionName").getAsString();
            JsonElement jsonElement = jsonObject.get("args");
            JsonObject jsonObject2 = jsonElement.isJsonNull() ? null : jsonElement.getAsJsonObject();
            LOGGER.info("calling {}", (Object)string3);
            string2 = string3;
            Map<String, Pair<Object, a>> map = this.mS.get(cefBrowser.getIdentifier());
            Pair<Object, a> pair = map.get(string3);
            a a2 = pair.getB();
            Method method = a2.method;
            int n2 = method.getParameterCount();
            Object[] objectArray = new Object[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                Class<?> clazz = a2.parameterTypes[i2];
                Param param = a2.mU[i2];
                String string4 = param.value();
                JsonElement jsonElement2 = jsonObject2.get(string4);
                if (jsonElement2 == null) {
                    if (param.nullable()) continue;
                    cefQueryCallback.failure(-1, "Missing Parameter " + string4);
                    return true;
                }
                objectArray[i2] = db.iR.fromJson(jsonElement2, clazz);
            }
            if (db.minecraft.isMainThread()) {
                cefQueryCallback.success(db.iR.toJson(method.invoke(pair.getA(), objectArray)));
            } else {
                db.jp.b(() -> {
                    try {
                        cefQueryCallback.success(db.iR.toJson(method.invoke(pair.getA(), objectArray)));
                    }
                    catch (Throwable throwable) {
                        cefQueryCallback.failure(-1, "Method Errored");
                        LOGGER.error("Method invocation failed {}", (Object)string3, (Object)throwable);
                    }
                }, 0L);
            }
            return true;
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to handle {}", string2, (Object)throwable);
            return false;
        }
    }

    public void a(CefBrowser cefBrowser, Object object) {
        Method[] methodArray = object.getClass().getDeclaredMethods();
        Map map = this.mS.computeIfAbsent(cefBrowser.getIdentifier(), n2 -> new HashMap());
        for (Method method : methodArray) {
            if (!method.isAnnotationPresent(JSCallback.class)) continue;
            JSCallback jSCallback = method.getAnnotation(JSCallback.class);
            method.setAccessible(true);
            map.put(jSCallback.value().getName(), Pair.of(object, new a(method)));
        }
    }

    public void a(CefBrowser cefBrowser, dB dB2) {
        String string = dB2.gN().getEventName();
        LOGGER.info("Sending event {}", (Object)string);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("eventName", string);
        jsonObject.add("event", db.iR.toJsonTree((Object)dB2));
        CefFrame cefFrame = cefBrowser.getMainFrame();
        cefFrame.executeJavaScript("blcDispatchEvent(" + jsonObject + ")", cefFrame.getURL(), 0);
    }

    public static a gz() {
        return mR;
    }

    public static class a {
        public final Method method;
        public final Param[] mU;
        public final Class<?>[] parameterTypes;

        public a(Method method) {
            this.method = method;
            this.mU = new Param[method.getParameterCount()];
            this.parameterTypes = new Class[method.getParameterCount()];
            for (Parameter parameter : method.getParameters()) {
                Param param = parameter.getAnnotation(Param.class);
                if (param == null) {
                    throw new RuntimeException("Method " + method.getName() + " does not have all its parameters annotated with Param");
                }
                this.mU[var3_3] = param;
                this.parameterTypes[var3_3] = parameter.getType();
            }
        }
    }
}

