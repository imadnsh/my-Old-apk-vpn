package com.iab.omid.library.vungle.walking;

import android.view.View;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.internal.C3242c;
import com.iab.omid.library.vungle.internal.C3244e;
import com.iab.omid.library.vungle.utils.C3268h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.iab.omid.library.vungle.walking.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3273a {

    /* renamed from: a */
    private final HashMap<View, String> f27909a = new HashMap<>();

    /* renamed from: b */
    private final HashMap<View, a> f27910b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, View> f27911c = new HashMap<>();

    /* renamed from: d */
    private final HashSet<View> f27912d = new HashSet<>();

    /* renamed from: e */
    private final HashSet<String> f27913e = new HashSet<>();

    /* renamed from: f */
    private final HashSet<String> f27914f = new HashSet<>();

    /* renamed from: g */
    private final HashMap<String, String> f27915g = new HashMap<>();

    /* renamed from: h */
    private final HashSet<String> f27916h = new HashSet<>();

    /* renamed from: i */
    private final Map<View, Boolean> f27917i = new WeakHashMap();

    /* renamed from: j */
    private boolean f27918j;

    /* renamed from: com.iab.omid.library.vungle.walking.a$a */
    public static class a {

        /* renamed from: a */
        private final C3244e f27919a;

        /* renamed from: b */
        private final ArrayList<String> f27920b = new ArrayList<>();

        public a(C3244e c3244e, String str) {
            this.f27919a = c3244e;
            m17458a(str);
        }

        /* renamed from: a */
        public C3244e m17457a() {
            return this.f27919a;
        }

        /* renamed from: b */
        public ArrayList<String> m17459b() {
            return this.f27920b;
        }

        /* renamed from: a */
        public void m17458a(String str) {
            this.f27920b.add(str);
        }
    }

    /* renamed from: a */
    public View m17445a(String str) {
        return this.f27911c.get(str);
    }

    /* renamed from: b */
    public a m17447b(View view) {
        a aVar = this.f27910b.get(view);
        if (aVar != null) {
            this.f27910b.remove(view);
        }
        return aVar;
    }

    /* renamed from: c */
    public String m17450c(View view) {
        if (this.f27909a.size() == 0) {
            return null;
        }
        String str = this.f27909a.get(view);
        if (str != null) {
            this.f27909a.remove(view);
        }
        return str;
    }

    /* renamed from: d */
    public EnumC3281c m17453d(View view) {
        return this.f27912d.contains(view) ? EnumC3281c.PARENT_VIEW : this.f27918j ? EnumC3281c.OBSTRUCTION_VIEW : EnumC3281c.UNDERLYING_VIEW;
    }

    /* renamed from: e */
    public void m17455e() {
        C3242c m17233c = C3242c.m17233c();
        if (m17233c != null) {
            for (C3220a c3220a : m17233c.m17234a()) {
                View m17164e = c3220a.m17164e();
                if (c3220a.m17167h()) {
                    String m17162c = c3220a.m17162c();
                    if (m17164e != null) {
                        boolean m17417e = C3268h.m17417e(m17164e);
                        if (m17417e) {
                            this.f27916h.add(m17162c);
                        }
                        String m17442a = m17442a(m17164e, m17417e);
                        if (m17442a == null) {
                            this.f27913e.add(m17162c);
                            this.f27909a.put(m17164e, m17162c);
                            m17443a(c3220a);
                        } else if (m17442a != "noWindowFocus") {
                            this.f27914f.add(m17162c);
                            this.f27911c.put(m17162c, m17164e);
                            this.f27915g.put(m17162c, m17442a);
                        }
                    } else {
                        this.f27914f.add(m17162c);
                        this.f27915g.put(m17162c, "noAdView");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private Boolean m17441a(View view) {
        if (view.hasWindowFocus()) {
            this.f27917i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f27917i.containsKey(view)) {
            return this.f27917i.get(view);
        }
        Map<View, Boolean> map = this.f27917i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    /* renamed from: b */
    public String m17448b(String str) {
        return this.f27915g.get(str);
    }

    /* renamed from: c */
    public HashSet<String> m17451c() {
        return this.f27913e;
    }

    /* renamed from: d */
    public void m17454d() {
        this.f27918j = true;
    }

    /* renamed from: e */
    public boolean m17456e(View view) {
        if (!this.f27917i.containsKey(view)) {
            return true;
        }
        this.f27917i.put(view, Boolean.TRUE);
        return false;
    }

    /* renamed from: a */
    private String m17442a(View view, boolean z) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (m17441a(view).booleanValue() && !z) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String m17413a = C3268h.m17413a(view);
            if (m17413a != null) {
                return m17413a;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f27912d.addAll(hashSet);
        return null;
    }

    /* renamed from: b */
    public HashSet<String> m17449b() {
        return this.f27914f;
    }

    /* renamed from: c */
    public boolean m17452c(String str) {
        return this.f27916h.contains(str);
    }

    /* renamed from: a */
    public void m17446a() {
        this.f27909a.clear();
        this.f27910b.clear();
        this.f27911c.clear();
        this.f27912d.clear();
        this.f27913e.clear();
        this.f27914f.clear();
        this.f27915g.clear();
        this.f27918j = false;
        this.f27916h.clear();
    }

    /* renamed from: a */
    private void m17443a(C3220a c3220a) {
        Iterator<C3244e> it = c3220a.m17165f().iterator();
        while (it.hasNext()) {
            m17444a(it.next(), c3220a);
        }
    }

    /* renamed from: a */
    private void m17444a(C3244e c3244e, C3220a c3220a) {
        View view = c3244e.m17251c().get();
        if (view == null) {
            return;
        }
        a aVar = this.f27910b.get(view);
        if (aVar != null) {
            aVar.m17458a(c3220a.m17162c());
        } else {
            this.f27910b.put(view, new a(c3244e, c3220a.m17162c()));
        }
    }
}
