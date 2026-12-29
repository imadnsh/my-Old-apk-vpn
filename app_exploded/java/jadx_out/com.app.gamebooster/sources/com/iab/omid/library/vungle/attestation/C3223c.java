package com.iab.omid.library.vungle.attestation;

import android.content.Context;
import com.iab.omid.library.vungle.utils.C3264d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.iab.omid.library.vungle.attestation.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3223c {

    /* renamed from: d */
    private static final Map<String, InterfaceC3231k> f27784d = new HashMap();

    /* renamed from: e */
    private static volatile C3223c f27785e;

    /* renamed from: a */
    private final C3224d f27786a = new C3224d();

    /* renamed from: b */
    private final Context f27787b;

    /* renamed from: c */
    private volatile List<InterfaceC3222b> f27788c;

    private C3223c(Context context) {
        this.f27787b = context != null ? context.getApplicationContext() : null;
        m17181c();
    }

    /* renamed from: a */
    public static C3223c m17180a(Context context) {
        if (f27785e == null) {
            synchronized (C3223c.class) {
                try {
                    if (f27785e == null) {
                        f27785e = new C3223c(context);
                    }
                } finally {
                }
            }
        }
        return f27785e;
    }

    /* renamed from: c */
    private void m17181c() {
        f27784d.put("FireTVFOSDAT", C3230j.m17193a(this.f27787b));
    }

    /* renamed from: b */
    public boolean m17184b() {
        return m17182a().size() > 0;
    }

    /* renamed from: a */
    public List<InterfaceC3222b> m17182a() {
        List<InterfaceC3222b> list;
        InterfaceC3222b m17185a;
        if (this.f27788c != null) {
            return this.f27788c;
        }
        synchronized (this) {
            if (this.f27788c != null) {
                list = this.f27788c;
            } else {
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, InterfaceC3231k> entry : f27784d.entrySet()) {
                        if (entry.getValue().mo17194a() && (m17185a = this.f27786a.m17185a(entry.getKey(), this.f27787b)) != null) {
                            arrayList.add(m17185a);
                        }
                    }
                    this.f27788c = arrayList;
                    list = this.f27788c;
                } catch (Exception e) {
                    C3264d.m17391a("Error getting supported attestation mechanisms", e);
                    this.f27788c = new ArrayList();
                    return this.f27788c;
                }
            }
        }
        return list;
    }

    /* renamed from: a */
    public boolean m17183a(String str) {
        InterfaceC3231k interfaceC3231k = f27784d.get(str);
        if (interfaceC3231k != null) {
            return interfaceC3231k.mo17194a();
        }
        return false;
    }
}
