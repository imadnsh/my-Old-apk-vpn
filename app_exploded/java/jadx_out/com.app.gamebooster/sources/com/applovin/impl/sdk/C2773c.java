package com.applovin.impl.sdk;

import com.applovin.impl.sdk.C2778h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2773c implements C2778h.d {

    /* renamed from: a */
    private final C2782l f25620a;

    /* renamed from: b */
    private final Map f25621b = new HashMap();

    /* renamed from: c */
    private final Object f25622c = new Object();

    /* renamed from: d */
    private final List f25623d = new ArrayList();

    /* renamed from: e */
    private final Object f25624e = new Object();

    /* renamed from: f */
    private final Set f25625f = new HashSet();

    /* renamed from: g */
    private final Set f25626g;

    /* renamed from: h */
    private boolean f25627h;

    /* renamed from: com.applovin.impl.sdk.c$a */
    public interface a {
        /* renamed from: a */
        void mo14214a(List list);
    }

    public C2773c(C2782l c2782l) {
        HashSet hashSet = new HashSet();
        this.f25626g = hashSet;
        this.f25627h = false;
        this.f25620a = c2782l;
        hashSet.add(C2778h.c.LOADING);
        hashSet.add(C2778h.c.LOAD);
        hashSet.add(C2778h.c.SHOW);
        hashSet.add(C2778h.c.CLICK);
        hashSet.add(C2778h.c.SHOW_ERROR);
        hashSet.add(C2778h.c.DESTROY);
    }

    /* renamed from: c */
    private boolean m14426c() {
        return this.f25625f.isEmpty() && this.f25623d.isEmpty();
    }

    /* renamed from: d */
    private void m14427d() {
        List m14428a = m14428a();
        Iterator it = m14424b().iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo14214a(m14428a);
        }
    }

    /* renamed from: a */
    public List m14428a() {
        ArrayList arrayList;
        synchronized (this.f25622c) {
            try {
                arrayList = new ArrayList(this.f25621b.size());
                Iterator it = this.f25621b.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(((C2778h.b) it.next()).m14515a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public void m14433b(Object obj) {
        synchronized (this.f25624e) {
            try {
                this.f25625f.remove(obj);
                if (this.f25627h && m14426c()) {
                    this.f25620a.m14695m().m14510a(this);
                    this.f25627h = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.sdk.C2778h.d
    /* renamed from: a */
    public void mo14430a(C2778h.b bVar) {
        m14425b(bVar);
        m14427d();
    }

    /* renamed from: b */
    public void m14432b(a aVar) {
        synchronized (this.f25624e) {
            try {
                this.f25623d.remove(aVar);
                if (this.f25627h && m14426c()) {
                    this.f25620a.m14695m().m14510a(this);
                    this.f25627h = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14431a(Object obj) {
        synchronized (this.f25624e) {
            try {
                this.f25625f.add(obj);
                if (!this.f25627h) {
                    this.f25620a.m14695m().m14511a(this, this.f25626g);
                    this.f25627h = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    private List m14424b() {
        ArrayList arrayList;
        synchronized (this.f25624e) {
            arrayList = new ArrayList(this.f25623d);
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m14429a(a aVar) {
        synchronized (this.f25624e) {
            if (aVar != null) {
                try {
                    if (!this.f25623d.contains(aVar)) {
                        this.f25623d.add(aVar);
                        if (!this.f25627h) {
                            this.f25620a.m14695m().m14511a(this, this.f25626g);
                            this.f25627h = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: b */
    private void m14425b(C2778h.b bVar) {
        synchronized (this.f25622c) {
            try {
                if (bVar == null) {
                    return;
                }
                String m14516b = bVar.m14516b();
                if (bVar.m14517c() == C2778h.c.DESTROY) {
                    this.f25621b.remove(m14516b);
                } else {
                    if (this.f25621b.containsKey(m14516b)) {
                        return;
                    }
                    this.f25621b.put(m14516b, bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
