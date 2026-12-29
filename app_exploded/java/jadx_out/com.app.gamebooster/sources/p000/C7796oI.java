package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* renamed from: oI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7796oI {

    /* renamed from: a */
    public final String f53894a;

    /* renamed from: b */
    public final String f53895b;

    /* renamed from: c */
    public final String f53896c;

    /* renamed from: d */
    public final String f53897d;

    /* renamed from: e */
    public final String f53898e;

    /* renamed from: f */
    public final String f53899f;

    /* renamed from: oI$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        new a(null);
    }

    public C7796oI(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f53894a = str;
        this.f53895b = str2;
        this.f53896c = str3;
        this.f53897d = str4;
        this.f53898e = str5;
        this.f53899f = str6;
    }

    /* renamed from: a */
    public final JSONObject m32958a() {
        JSONObject jSONObject = new JSONObject();
        String str = this.f53895b;
        if (str != null) {
            jSONObject.put("sdk", str);
        }
        String str2 = this.f53896c;
        if (str2 != null) {
            jSONObject.put("app_version", str2);
        }
        String str3 = this.f53897d;
        if (str3 != null) {
            jSONObject.put("type", str3);
        }
        String str4 = this.f53894a;
        if (str4 != null) {
            jSONObject.put("device_type", str4);
        }
        String str5 = this.f53898e;
        if (str5 != null) {
            jSONObject.put("device_model", str5);
        }
        String str6 = this.f53899f;
        if (str6 != null) {
            jSONObject.put("device_os", str6);
        }
        return jSONObject;
    }

    public final String toString() {
        String jSONObject = m32958a().toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return jSONObject;
    }
}
