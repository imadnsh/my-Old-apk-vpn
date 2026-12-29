package com.iab.omid.library.applovin.attestation;

import android.content.Context;
import com.iab.omid.library.applovin.utils.C3194d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.iab.omid.library.applovin.attestation.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3155c {

    /* renamed from: d */
    private static final Map<String, InterfaceC3163k> f27616d = new HashMap();

    /* renamed from: e */
    private static volatile C3155c f27617e;

    /* renamed from: a */
    private final C3156d f27618a = new C3156d();

    /* renamed from: b */
    private final Context f27619b;

    /* renamed from: c */
    private volatile List<InterfaceC3154b> f27620c;

    private C3155c(Context context) {
        this.f27619b = context != null ? context.getApplicationContext() : null;
        m16869c();
    }

    /* renamed from: a */
    public static C3155c m16868a(Context context) {
        if (f27617e == null) {
            synchronized (C3155c.class) {
                try {
                    if (f27617e == null) {
                        f27617e = new C3155c(context);
                    }
                } finally {
                }
            }
        }
        return f27617e;
    }

    /* renamed from: c */
    private void m16869c() {
        f27616d.put("FireTVFOSDAT", C3162j.m16881a(this.f27619b));
    }

    /* renamed from: b */
    public boolean m16872b() {
        return m16870a().size() > 0;
    }

    /* renamed from: a */
    public List<InterfaceC3154b> m16870a() {
        List<InterfaceC3154b> list;
        InterfaceC3154b m16873a;
        if (this.f27620c != null) {
            return this.f27620c;
        }
        synchronized (this) {
            if (this.f27620c != null) {
                list = this.f27620c;
            } else {
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, InterfaceC3163k> entry : f27616d.entrySet()) {
                        if (entry.getValue().mo16882a() && (m16873a = this.f27618a.m16873a(entry.getKey(), this.f27619b)) != null) {
                            arrayList.add(m16873a);
                        }
                    }
                    this.f27620c = arrayList;
                    list = this.f27620c;
                } catch (Exception e) {
                    C3194d.m17066a("Error getting supported attestation mechanisms", e);
                    this.f27620c = new ArrayList();
                    return this.f27620c;
                }
            }
        }
        return list;
    }

    /* renamed from: a */
    public boolean m16871a(String str) {
        InterfaceC3163k interfaceC3163k = f27616d.get(str);
        if (interfaceC3163k != null) {
            return interfaceC3163k.mo16882a();
        }
        return false;
    }
}
