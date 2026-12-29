package com.vungle.ads.internal.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11723kC0;
import p000.AbstractC13019s81;
import p000.AbstractC13190tB0;
import p000.AbstractC7626li;
import p000.AbstractC8272uz;
import p000.C10908fC0;
import p000.C13157t00;
import p000.C14005yB0;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.JB0;
import p000.OB0;

/* renamed from: com.vungle.ads.internal.model.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6105t implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C6105t f42180a = new C6105t();

    /* renamed from: b */
    public static final InterfaceC14014yF0 f42181b;

    /* renamed from: c */
    public static final Set f42182c;

    /* renamed from: d */
    public static final Set f42183d;

    /* renamed from: e */
    public static final AQ1 f42184e;

    static {
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(AbstractC10379bz0.m10844a(C6100s.Companion.serializer()));
        f42181b = m10824G;
        f42182c = AbstractC7626li.m32280R0(new String[]{"store_view_pattern", "ii_url", "appstore_url_pattern"});
        f42183d = AbstractC13019s81.m34095f0("scheme_whitelist");
        f42184e = m10824G.getDescriptor();
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        C10908fC0 c10908fC0;
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        JB0 jb0 = interfaceC0415GM instanceof JB0 ? (JB0) interfaceC0415GM : null;
        if (jb0 == null) {
            return (List) f42181b.deserialize(interfaceC0415GM);
        }
        OB0 mo3752g = jb0.mo3752g();
        C14005yB0 c14005yB0 = mo3752g instanceof C14005yB0 ? (C14005yB0) mo3752g : null;
        if (c14005yB0 == null) {
            return null;
        }
        AbstractC13190tB0 mo3751d = jb0.mo3751d();
        InterfaceC14014yF0 interfaceC14014yF0 = f42181b;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c14005yB0, 10));
        for (OB0 ob0 : c14005yB0.f60956a) {
            C10908fC0 c10908fC02 = ob0 instanceof C10908fC0 ? (C10908fC0) ob0 : null;
            if (c10908fC02 == null) {
                c10908fC0 = new C10908fC0(C13157t00.f57499a);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : c10908fC02.f44791a.entrySet()) {
                    String str = (String) entry.getKey();
                    Object obj = (OB0) entry.getValue();
                    if (!f42182c.contains(str) || !(obj instanceof AbstractC11723kC0) || !((AbstractC11723kC0) obj).mo8472b()) {
                        if (f42183d.contains(str) && (obj instanceof C14005yB0)) {
                            Iterable<OB0> iterable = (Iterable) obj;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                for (OB0 ob02 : iterable) {
                                    if ((ob02 instanceof AbstractC11723kC0) && ((AbstractC11723kC0) ob02).mo8472b()) {
                                    }
                                }
                            }
                        }
                    }
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                c10908fC0 = new C10908fC0(linkedHashMap);
            }
            arrayList.add(c10908fC0);
        }
        return (List) mo3751d.m34607a(interfaceC14014yF0, new C14005yB0(arrayList));
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42184e;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        f42181b.serialize(i00, (List) obj);
    }
}
