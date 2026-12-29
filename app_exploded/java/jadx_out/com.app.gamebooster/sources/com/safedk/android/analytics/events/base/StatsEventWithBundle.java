package com.safedk.android.analytics.events.base;

import android.util.Base64;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class StatsEventWithBundle extends StatsEvent implements Serializable {

    /* renamed from: a */
    private static final String f40772a = "CrashEvent";

    /* renamed from: b */
    private static final String f40773b = "report";

    /* renamed from: i */
    protected static final String f40774i = "metadata";

    /* renamed from: c */
    private JSONObject f40775c;

    public StatsEventWithBundle(String sdk, StatsCollector.EventType eventType, JSONObject report) {
        super(sdk, eventType);
        this.f40764E = eventType;
        this.f40762C = sdk;
        this.f40766G = C5672n.m26980b(System.currentTimeMillis());
        this.f40775c = report;
    }

    /* renamed from: f */
    public JSONObject mo26611f() throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        Logger.printFullVerboseLog(f40772a, "report : ", this.f40775c);
        jSONObject.put("report", m26641a(this.f40775c.toString().replace("\\/", "/")));
        return jSONObject;
    }

    /* renamed from: a */
    private String m26641a(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return new String(Base64.encode(byteArray, 2));
    }
}
