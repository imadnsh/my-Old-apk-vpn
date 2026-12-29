package p000;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CS0 {

    /* renamed from: a */
    public final Context f1899a;

    /* renamed from: CS0$a */
    public static final class C0163a {
        public /* synthetic */ C0163a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0163a() {
        }
    }

    static {
        new C0163a(null);
    }

    public CS0(Context context) {
        this.f1899a = context;
    }

    /* renamed from: a */
    public final SharedPreferences m1186a() {
        Context context = this.f1899a;
        if (context != null) {
            return context.getSharedPreferences("OneSignal", 0);
        }
        return null;
    }

    /* renamed from: b */
    public final JSONObject m1187b() {
        try {
            SharedPreferences m1186a = m1186a();
            String string = m1186a != null ? m1186a.getString("MODEL_STORE_config", null) : null;
            if (string == null || string.length() <= 0) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() > 0) {
                return jSONArray.getJSONObject(0);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
    
        if (r1.length() > 0) goto L11;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m1188c(org.json.JSONObject r4) {
        /*
            r3 = this;
            r0 = 0
            android.content.SharedPreferences r1 = r3.m1186a()     // Catch: java.lang.Exception -> L16
            if (r1 == 0) goto L16
            java.lang.String r2 = "GT_APP_ID"
            java.lang.String r1 = r1.getString(r2, r0)     // Catch: java.lang.Exception -> L16
            if (r1 == 0) goto L16
            int r2 = r1.length()     // Catch: java.lang.Exception -> L16
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r1 = r0
        L17:
            if (r1 != 0) goto L55
            android.content.Context r1 = r3.f1899a
            if (r1 != 0) goto L20
            java.lang.String r4 = "e1100000-0000-4000-a000-000000000004"
            goto L54
        L20:
            android.content.SharedPreferences r1 = r3.m1186a()     // Catch: java.lang.Exception -> L42
            if (r1 == 0) goto L2c
            java.lang.String r2 = "MODEL_STORE_config"
            java.lang.String r0 = r1.getString(r2, r0)     // Catch: java.lang.Exception -> L42
        L2c:
            if (r0 == 0) goto L42
            int r1 = r0.length()     // Catch: java.lang.Exception -> L42
            if (r1 <= 0) goto L42
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Exception -> L42
            r1.<init>(r0)     // Catch: java.lang.Exception -> L42
            int r0 = r1.length()     // Catch: java.lang.Exception -> L42
            if (r0 != 0) goto L42
            java.lang.String r4 = "e1100000-0000-4000-a000-000000000003"
            goto L54
        L42:
            if (r4 != 0) goto L47
            java.lang.String r4 = "e1100000-0000-4000-a000-000000000002"
            goto L54
        L47:
            java.lang.String r0 = "appId"
            boolean r4 = r4.has(r0)
            if (r4 != 0) goto L52
            java.lang.String r4 = "e1100000-0000-4000-a000-000000000001"
            goto L54
        L52:
            java.lang.String r4 = "e1100000-0000-4000-a000-000000000000"
        L54:
            return r4
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.CS0.m1188c(org.json.JSONObject):java.lang.String");
    }
}
