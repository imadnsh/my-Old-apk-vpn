package com.safedk.android.analytics.reporters;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5672n;
import com.vungle.ads.internal.task.C6282f;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.apache.commons.p027io.FilenameUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.reporters.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC5643b {

    /* renamed from: a */
    public static final String f40785a = "exceptions";

    /* renamed from: b */
    public static final String f40786b = "type";

    /* renamed from: c */
    public static final String f40787c = "message";

    /* renamed from: d */
    public static final String f40788d = "lines";

    /* renamed from: e */
    public static final String f40789e = "proguard_map_uuid";

    /* renamed from: g */
    private static final String f40790g = "build_params";

    /* renamed from: h */
    private static final String f40791h = "crash_stacktrace";

    /* renamed from: i */
    private static final String f40792i = "threads_traces";

    /* renamed from: j */
    private static final String f40793j = "is_low_memory";

    /* renamed from: f */
    protected Context f40794f;

    public AbstractC5643b() {
        this.f40794f = null;
        if (SafeDK.getInstance() != null) {
            this.f40794f = SafeDK.getInstance().m25140m();
        }
    }

    public AbstractC5643b(Context context) {
        this.f40794f = null;
        this.f40794f = context;
    }

    /* renamed from: a */
    protected JSONObject m26649a(Throwable th, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f40790g, C5672n.m26966a(m26643a()));
        jSONObject.put(f40793j, C5663e.m26859b(this.f40794f));
        jSONObject.put(f40791h, m26648a(th));
        if (z) {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                jSONArray.put(m26647a(entry.getKey(), entry.getValue()));
            }
            jSONObject.put(f40792i, jSONArray);
        }
        String proguardMD5 = SafeDK.getProguardMD5();
        if (!TextUtils.isEmpty(proguardMD5)) {
            jSONObject.put(f40789e, proguardMD5);
        }
        return jSONObject;
    }

    /* renamed from: a */
    private Bundle m26643a() {
        Bundle bundle = new Bundle();
        m26644a(Build.class, "", bundle);
        m26644a(Build.VERSION.class, "VERSION", bundle);
        return bundle;
    }

    /* renamed from: a */
    private void m26644a(Class<?> cls, String str, Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        for (Field field : cls.getFields()) {
            StringBuilder sb2 = new StringBuilder();
            if (str != null && str.length() > 0) {
                sb2.append(str);
                sb2.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            sb2.append(field.getName());
            try {
                Object obj = field.get(null);
                if (obj != null) {
                    if (field.getType().isArray()) {
                        bundle.putParcelableArrayList(sb2.toString(), (ArrayList) Arrays.asList(obj));
                    } else {
                        bundle.putString(sb2.toString(), obj.toString());
                    }
                }
            } catch (IllegalAccessException e) {
                sb.append("N/A");
            } catch (IllegalArgumentException e2) {
                sb.append("N/A");
            } catch (Exception e3) {
            }
        }
    }

    /* renamed from: a */
    protected JSONObject m26648a(Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONObject.put(f40785a, jSONArray);
        m26645a(th, jSONArray);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            m26645a(cause, jSONArray);
        }
        return jSONObject;
    }

    /* renamed from: a */
    private void m26645a(Throwable th, JSONArray jSONArray) throws JSONException {
        if (th == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", th.getClass());
        jSONObject.put("message", th.getMessage());
        m26646a(jSONObject, th.getStackTrace());
        jSONArray.put(jSONObject);
    }

    /* renamed from: a */
    private void m26646a(JSONObject jSONObject, StackTraceElement[] stackTraceElementArr) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("c", stackTraceElement.getClassName());
            jSONObject2.put("m", stackTraceElement.getMethodName());
            jSONObject2.put(C6282f.f42590e, stackTraceElement.getFileName());
            jSONObject2.put("l", stackTraceElement.getLineNumber());
            jSONObject2.put("n", stackTraceElement.isNativeMethod());
            jSONArray.put(jSONObject2);
        }
        jSONObject.put(f40788d, jSONArray);
    }

    /* renamed from: a */
    protected JSONObject m26647a(Thread thread, StackTraceElement[] stackTraceElementArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", thread.getName());
        m26646a(jSONObject, stackTraceElementArr);
        return jSONObject;
    }
}
