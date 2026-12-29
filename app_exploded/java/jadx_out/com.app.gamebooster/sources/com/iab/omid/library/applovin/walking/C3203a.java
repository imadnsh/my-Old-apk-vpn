package com.iab.omid.library.applovin.walking;

import android.view.View;
import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.internal.C3173c;
import com.iab.omid.library.applovin.internal.C3175e;
import com.iab.omid.library.applovin.utils.C3198h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.applovin.walking.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3203a {

    /* renamed from: a */
    private final HashMap<View, String> f27737a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f27738b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f27739c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f27740d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f27741e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f27742f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f27743g = new HashMap<>();

    /* renamed from: h */
    private final HashSet<String> f27744h = new HashSet<>();

    /* renamed from: i */
    private final Map<View, Boolean> f27745i = new WeakHashMap();

    /* renamed from: j */
    private boolean f27746j;

    /* renamed from: com.iab.omid.library.applovin.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C3175e f27747a;

        /* renamed from: b */
        private final ArrayList<String> f27748b = new ArrayList<>();

        public a(C3175e c3175e, String str) {
            this.f27747a = c3175e;
            m17133a(str);
        }

        /* renamed from: a */
        public C3175e m17132a() {
            return this.f27747a;
        }

        /* renamed from: b */
        public ArrayList<String> m17134b() {
            return this.f27748b;
        }

        /* renamed from: a */
        public void m17133a(String str) {
            this.f27748b.add(str);
        }
    }

    /* renamed from: a */
    public View m17120a(String str) {
        return this.f27739c.get(str);
    }

    /* renamed from: b */
    public a m17122b(View view) {
        a aVar = this.f27738b.get(view);
        if (aVar != null) {
            this.f27738b.remove(view);
        }
        return aVar;
    }

    /* renamed from: c */
    public String m17125c(View view) {
        if (this.f27737a.size() == 0) {
            return null;
        }
        String str = this.f27737a.get(view);
        if (str != null) {
            this.f27737a.remove(view);
        }
        return str;
    }

    /* renamed from: d */
    public EnumC3211c m17128d(View view) {
        return this.f27740d.contains(view) ? EnumC3211c.PARENT_VIEW : this.f27746j ? EnumC3211c.OBSTRUCTION_VIEW : EnumC3211c.UNDERLYING_VIEW;
    }

    /* renamed from: e */
    public void m17130e() {
        C3173c m16920c = C3173c.m16920c();
        if (m16920c != null) {
            for (C3152a c3152a : m16920c.m16921a()) {
                View m16852e = c3152a.m16852e();
                if (c3152a.m16855h()) {
                    String m16850c = c3152a.m16850c();
                    if (m16852e != null) {
                        boolean m17092e = C3198h.m17092e(m16852e);
                        if (m17092e) {
                            this.f27744h.add(m16850c);
                        }
                        String m17117a = m17117a(m16852e, m17092e);
                        if (m17117a == null) {
                            this.f27741e.add(m16850c);
                            this.f27737a.put(m16852e, m16850c);
                            m17118a(c3152a);
                        } else if (m17117a != "noWindowFocus") {
                            this.f27742f.add(m16850c);
                            this.f27739c.put(m16850c, m16852e);
                            this.f27743g.put(m16850c, m17117a);
                        }
                    } else {
                        this.f27742f.add(m16850c);
                        this.f27743g.put(m16850c, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private Boolean m17116a(View view) {
        if (view.hasWindowFocus()) {
            this.f27745i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f27745i.containsKey(view)) {
            return this.f27745i.get(view);
        }
        Map<View, Boolean> map = this.f27745i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: b */
    public String m17123b(String str) {
        return this.f27743g.get(str);
    }

    /* renamed from: c */
    public HashSet<String> m17126c() {
        return this.f27741e;
    }

    /* renamed from: d */
    public void m17129d() {
        this.f27746j = true;
    }

    /* renamed from: e */
    public boolean m17131e(View view) {
        if (!this.f27745i.containsKey(view)) {
            return true;
        }
        this.f27745i.put(view, Boolean.TRUE);
        return false;
    }

    /* renamed from: a */
    private String m17117a(View view, boolean z) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m17116a(view).booleanValue() && !z) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m17088a = C3198h.m17088a(view);
            if (m17088a != null) {
                return m17088a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f27740d.addAll(hashSet);
        return null;
    }

    /* renamed from: b */
    public HashSet<String> m17124b() {
        return this.f27742f;
    }

    /* renamed from: c */
    public boolean m17127c(String str) {
        return this.f27744h.contains(str);
    }

    /* renamed from: a */
    public void m17121a() {
        this.f27737a.clear();
        this.f27738b.clear();
        this.f27739c.clear();
        this.f27740d.clear();
        this.f27741e.clear();
        this.f27742f.clear();
        this.f27743g.clear();
        this.f27746j = false;
        this.f27744h.clear();
    }

    /* renamed from: a */
    private void m17118a(C3152a c3152a) {
        Iterator<C3175e> it = c3152a.m16853f().iterator();
        while (it.hasNext()) {
            m17119a(it.next(), c3152a);
        }
    }

    /* renamed from: a */
    private void m17119a(C3175e c3175e, C3152a c3152a) {
        View view = c3175e.m16937c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f27738b.get(view);
        if (aVar != null) {
            aVar.m17133a(c3152a.m16850c());
        } else {
            this.f27738b.put(view, new a(c3175e, c3152a.m16850c()));
        }
    }
}
