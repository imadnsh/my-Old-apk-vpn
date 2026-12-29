package com.ironsource;

import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5412x implements InterfaceC3410Gf<JSONObject>, InterfaceC3374Ef<C5374v> {

    /* renamed from: a */
    private final Map<String, C3557P0> f38185a = new LinkedHashMap();

    /* renamed from: b */
    private int f38186b;

    /* renamed from: com.ironsource.x$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f38187a;

        static {
            int[] iArr = new int[EnumC3356Df.values().length];
            try {
                iArr[EnumC3356Df.f28315f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3356Df.f28311b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3356Df.f28312c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3356Df.f28313d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3356Df.f28314e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f38187a = iArr;
        }
    }

    /* renamed from: b */
    private final void m24620b(C5374v c5374v) {
        int i = a.f38187a[c5374v.m24427f().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.f38186b++;
                return;
            }
            if (i != 3 && i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            int i2 = this.f38186b;
            if (i2 > 0) {
                this.f38186b = i2 - 1;
            }
        }
    }

    /* renamed from: a */
    public final int m24621a() {
        return this.f38186b;
    }

    @Override // com.ironsource.InterfaceC3374Ef
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo18243a(C5374v c5374v) {
        AbstractC10379bz0.m10865q(c5374v, "record");
        String m24424c = c5374v.m24424c();
        Map<String, C3557P0> map = this.f38185a;
        C3557P0 c3557p0 = map.get(m24424c);
        if (c3557p0 == null) {
            c3557p0 = new C3557P0();
            map.put(m24424c, c3557p0);
        }
        c3557p0.mo18243a(c5374v.m24421a(new C5393w()));
        m24620b(c5374v);
    }

    @Override // com.ironsource.InterfaceC5271r7
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo19251a(EnumC3392Ff enumC3392Ff) {
        AbstractC10379bz0.m10865q(enumC3392Ff, C5126m4.a.f35779t);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        for (Map.Entry<String, C3557P0> entry : this.f38185a.entrySet()) {
            String key = entry.getKey();
            JSONObject mo19251a = entry.getValue().mo19251a(enumC3392Ff);
            if (mo19251a.length() > 0) {
                jsonObjectInit.put(key, mo19251a);
            }
        }
        return jsonObjectInit;
    }

    /* renamed from: b */
    public final boolean m24623b() {
        return !this.f38185a.isEmpty();
    }
}
