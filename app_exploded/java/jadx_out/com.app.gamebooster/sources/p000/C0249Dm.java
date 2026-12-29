package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: Dm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0249Dm implements InterfaceC13623vs1 {

    /* renamed from: m */
    public static final C13785ws0 f2885m;

    /* renamed from: n */
    public static final Object f2886n;

    /* renamed from: a */
    public final C9120Ir0 f2887a;

    /* renamed from: b */
    public final String f2888b;

    /* renamed from: c */
    public final InterfaceC14111ys1 f2889c;

    /* renamed from: d */
    public final Object f2890d;

    /* renamed from: e */
    public final EnumC9066Hr0 f2891e;

    /* renamed from: f */
    public final HashMap f2892f;

    /* renamed from: g */
    public boolean f2893g;

    /* renamed from: h */
    public EnumC10039Zr1 f2894h;

    /* renamed from: i */
    public boolean f2895i;

    /* renamed from: j */
    public boolean f2896j;

    /* renamed from: k */
    public final ArrayList f2897k;

    /* renamed from: l */
    public final C14269zr0 f2898l;

    static {
        int i = C13785ws0.f59995a;
        HashSet hashSet = new HashSet(2);
        Collections.addAll(hashSet, "id", "uri_source");
        f2885m = new C13785ws0(hashSet);
        f2886n = new Object();
    }

    public C0249Dm(C9120Ir0 c9120Ir0, String str, String str2, InterfaceC14111ys1 interfaceC14111ys1, Object obj, EnumC9066Hr0 enumC9066Hr0, boolean z, boolean z2, EnumC10039Zr1 enumC10039Zr1, C14269zr0 c14269zr0) {
        this.f2887a = c9120Ir0;
        this.f2888b = str;
        HashMap hashMap = new HashMap();
        this.f2892f = hashMap;
        hashMap.put("id", str);
        hashMap.put("uri_source", c9120Ir0 == null ? "null-request" : c9120Ir0.f6636b);
        this.f2889c = interfaceC14111ys1;
        this.f2890d = obj == null ? f2886n : obj;
        this.f2891e = enumC9066Hr0;
        this.f2893g = z;
        this.f2894h = enumC10039Zr1;
        this.f2895i = z2;
        this.f2896j = false;
        this.f2897k = new ArrayList();
        this.f2898l = c14269zr0;
    }

    /* renamed from: b */
    public static void m1586b(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0313Em) it.next()).mo1383b();
        }
    }

    /* renamed from: c */
    public static void m1587c(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0313Em) it.next()).mo1384c();
        }
    }

    /* renamed from: d */
    public static void m1588d(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0313Em) it.next()).mo1385d();
        }
    }

    /* renamed from: a */
    public final void m1589a(AbstractC0313Em abstractC0313Em) {
        boolean z;
        synchronized (this) {
            this.f2897k.add(abstractC0313Em);
            z = this.f2896j;
        }
        if (z) {
            abstractC0313Em.mo1382a();
        }
    }

    /* renamed from: e */
    public final void m1590e() {
        ArrayList arrayList;
        synchronized (this) {
            if (this.f2896j) {
                arrayList = null;
            } else {
                this.f2896j = true;
                arrayList = new ArrayList(this.f2897k);
            }
        }
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0313Em) it.next()).mo1382a();
        }
    }

    /* renamed from: f */
    public final synchronized boolean m1591f() {
        return this.f2895i;
    }

    /* renamed from: g */
    public final synchronized boolean m1592g() {
        return this.f2893g;
    }

    /* renamed from: h */
    public final void m1593h(Object obj, String str) {
        if (f2885m.contains(str)) {
            return;
        }
        this.f2892f.put(str, obj);
    }

    /* renamed from: i */
    public final void m1594i(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            m1593h(entry.getValue(), (String) entry.getKey());
        }
    }

    /* renamed from: j */
    public final void m1595j(String str, String str2) {
        HashMap hashMap = this.f2892f;
        hashMap.put("origin", str);
        hashMap.put("origin_sub", str2);
    }
}
