package p000;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adjust.sdk.Constants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.EnumC10040Zs0;

/* renamed from: bt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10361bt0 {

    /* renamed from: a */
    public final String f22078a;

    /* renamed from: b */
    public final String f22079b;

    /* renamed from: c */
    public final EnumC10040Zs0 f22080c;

    /* renamed from: d */
    public final String f22081d;

    /* renamed from: e */
    public final ArrayList f22082e;

    /* renamed from: f */
    public final ArrayList f22083f;

    /* renamed from: g */
    public final C12810qt0 f22084g;

    /* renamed from: h */
    public boolean f22085h;

    /* renamed from: i */
    public final boolean f22086i;

    /* renamed from: bt0$a */
    public static final class C1981a {
        public /* synthetic */ C1981a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1981a() {
        }
    }

    static {
        new C1981a(null);
    }

    public C10361bt0(JSONObject jSONObject, InterfaceC9110Im0 interfaceC9110Im0) {
        EnumC10040Zs0 enumC10040Zs0;
        String str;
        AbstractC10379bz0.m10865q(jSONObject, "json");
        AbstractC10379bz0.m10865q(interfaceC9110Im0, "promptFactory");
        this.f22082e = new ArrayList();
        this.f22083f = new ArrayList();
        this.f22078a = jSONObject.optString("id", null);
        this.f22079b = jSONObject.optString("name", null);
        this.f22081d = jSONObject.optString("url", null);
        jSONObject.optString("pageId", null);
        EnumC10040Zs0.C1714a c1714a = EnumC10040Zs0.Companion;
        String optString = jSONObject.optString("url_target", null);
        c1714a.getClass();
        EnumC10040Zs0[] values = EnumC10040Zs0.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC10040Zs0 = null;
                break;
            }
            enumC10040Zs0 = values[i];
            str = enumC10040Zs0.text;
            if (E12.m1726m0(str, optString, true)) {
                break;
            } else {
                i++;
            }
        }
        this.f22080c = enumC10040Zs0;
        if (enumC10040Zs0 == null) {
            this.f22080c = EnumC10040Zs0.IN_APP_WEBVIEW;
        }
        this.f22086i = jSONObject.optBoolean(AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, true);
        if (jSONObject.has("outcomes")) {
            JSONArray jSONArray = jSONObject.getJSONArray("outcomes");
            int length2 = jSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                ArrayList arrayList = this.f22082e;
                Object obj = jSONArray.get(i2);
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type org.json.JSONObject");
                arrayList.add(new C11177gt0((JSONObject) obj));
            }
        }
        if (jSONObject.has("tags")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("tags");
            AbstractC10379bz0.m10864p(jSONObject2, "getJSONObject(...)");
            this.f22084g = new C12810qt0(jSONObject2);
        }
        if (jSONObject.has("prompts")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("prompts");
            int length3 = jSONArray2.length();
            for (int i3 = 0; i3 < length3; i3++) {
                String string = jSONArray2.getString(i3);
                AbstractC10379bz0.m10862n(string);
                C12155mt0 c12155mt0 = (C12155mt0) interfaceC9110Im0;
                AbstractC11992lt0 c12484ot0 = string.equals(Constants.PUSH) ? new C12484ot0(c12155mt0.f52803a) : string.equals(FirebaseAnalytics.Param.LOCATION) ? new C11014ft0(c12155mt0.f52804b) : null;
                if (c12484ot0 != null) {
                    this.f22083f.add(c12484ot0);
                }
            }
        }
    }
}
