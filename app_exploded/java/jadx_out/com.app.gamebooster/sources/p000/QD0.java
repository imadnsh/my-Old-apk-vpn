package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QD0 {

    /* renamed from: a */
    public final InterfaceC8790Co0 f12329a;

    /* renamed from: b */
    public final LinkedHashMap f12330b;

    /* renamed from: c */
    public boolean f12331c;

    /* renamed from: d */
    public final F20 f12332d;

    /* renamed from: e */
    public final F20 f12333e;

    public QD0(InterfaceC8790Co0 interfaceC8790Co0) {
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "_prefs");
        this.f12329a = interfaceC8790Co0;
        this.f12330b = new LinkedHashMap();
        this.f12332d = new F20();
        this.f12333e = new F20();
    }

    /* renamed from: a */
    public final void m5941a() {
        String m32327c;
        if (this.f12331c) {
            return;
        }
        m32327c = ((C11987lr1) this.f12329a).m32327c("OneSignal", "PREFS_OS_JWT_TOKENS", null);
        if (m32327c != null) {
            try {
                JSONObject jSONObject = new JSONObject(m32327c);
                Iterator<String> keys = jSONObject.keys();
                AbstractC10379bz0.m10864p(keys, "keys(...)");
                while (keys.hasNext()) {
                    String next = keys.next();
                    LinkedHashMap linkedHashMap = this.f12330b;
                    AbstractC10379bz0.m10862n(next);
                    String string = jSONObject.getString(next);
                    AbstractC10379bz0.m10864p(string, "getString(...)");
                    linkedHashMap.put(next, string);
                }
            } catch (JSONException e) {
                PS0.m5640g("JwtTokenStore: failed to parse persisted tokens, starting fresh: " + e.getMessage(), null);
            }
        }
        this.f12331c = true;
    }

    /* renamed from: b */
    public final String m5942b(String str) {
        String str2;
        synchronized (this.f12330b) {
            m5941a();
            str2 = (String) this.f12330b.get(str);
        }
        return str2;
    }
}
