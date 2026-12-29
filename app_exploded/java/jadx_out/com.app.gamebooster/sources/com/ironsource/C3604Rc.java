package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Rc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3604Rc {

    /* renamed from: a */
    private final C3343D2 f29742a;

    /* renamed from: b */
    private final boolean f29743b;

    /* renamed from: com.ironsource.Rc$a */
    public static final class a {

        /* renamed from: a */
        public static final a f29744a = new a();

        /* renamed from: b */
        public static final String f29745b = "adm";

        /* renamed from: c */
        public static final String f29746c = "isOneFlow";

        /* renamed from: d */
        public static final String f29747d = "isMultipleAdObjects";

        /* renamed from: e */
        public static final String f29748e = "adsInternalInfo";

        /* renamed from: f */
        public static final String f29749f = "success";

        /* renamed from: g */
        public static final String f29750g = "error";

        /* renamed from: h */
        public static final String f29751h = "data";

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3604Rc() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final HashMap<String, String> m19499a() {
        C3433I2 m18002g;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("isOneFlow", String.valueOf(this.f29743b));
        hashMap.put("isMultipleAdObjects", "true");
        List<C3538O> mo19266a = C4957dc.f34873x.m21537d().mo20254M().mo19266a();
        String jSONObject = mo19266a != null ? IronSourceNetworkBridge.jsonObjectInit().put("success", true).put("data", mo19266a).toString() : IronSourceNetworkBridge.jsonObjectInit().put("success", false).put("error", "Failed to get ad internal info").toString();
        AbstractC10379bz0.m10862n(jSONObject);
        hashMap.put(a.f29748e, jSONObject);
        C3343D2 c3343d2 = this.f29742a;
        if (c3343d2 != null && (m18002g = c3343d2.m18002g()) != null) {
            hashMap.put("adm", m18002g.m18584a());
            hashMap.putAll(m18002g.m18585b());
        }
        return hashMap;
    }

    public C3604Rc(C3343D2 c3343d2, boolean z) {
        this.f29742a = c3343d2;
        this.f29743b = z;
    }

    public /* synthetic */ C3604Rc(C3343D2 c3343d2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : c3343d2, (i & 2) != 0 ? false : z);
    }
}
