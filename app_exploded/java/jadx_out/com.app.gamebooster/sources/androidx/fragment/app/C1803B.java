package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: androidx.fragment.app.B */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1803B {

    /* renamed from: a */
    public final ArrayList f20936a = new ArrayList();

    /* renamed from: b */
    public final HashMap f20937b = new HashMap();

    /* renamed from: c */
    public final HashMap f20938c = new HashMap();

    /* renamed from: d */
    public C1832y f20939d;

    /* renamed from: a */
    public final void m9782a(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (this.f20936a.contains(abstractComponentCallbacksC1822o)) {
            throw new IllegalStateException("Fragment already added: " + abstractComponentCallbacksC1822o);
        }
        synchronized (this.f20936a) {
            this.f20936a.add(abstractComponentCallbacksC1822o);
        }
        abstractComponentCallbacksC1822o.mAdded = true;
    }

    /* renamed from: b */
    public final AbstractComponentCallbacksC1822o m9783b(String str) {
        C1802A c1802a = (C1802A) this.f20937b.get(str);
        if (c1802a != null) {
            return c1802a.f20933c;
        }
        return null;
    }

    /* renamed from: c */
    public final AbstractComponentCallbacksC1822o m9784c(String str) {
        AbstractComponentCallbacksC1822o findFragmentByWho;
        for (C1802A c1802a : this.f20937b.values()) {
            if (c1802a != null && (findFragmentByWho = c1802a.f20933c.findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* renamed from: d */
    public final ArrayList m9785d() {
        ArrayList arrayList = new ArrayList();
        for (C1802A c1802a : this.f20937b.values()) {
            if (c1802a != null) {
                arrayList.add(c1802a);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final ArrayList m9786e() {
        ArrayList arrayList = new ArrayList();
        for (C1802A c1802a : this.f20937b.values()) {
            if (c1802a != null) {
                arrayList.add(c1802a.f20933c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List m9787f() {
        ArrayList arrayList;
        if (this.f20936a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f20936a) {
            arrayList = new ArrayList(this.f20936a);
        }
        return arrayList;
    }

    /* renamed from: g */
    public final void m9788g(C1802A c1802a) {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
        String str = abstractComponentCallbacksC1822o.mWho;
        HashMap hashMap = this.f20937b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(abstractComponentCallbacksC1822o.mWho, c1802a);
        if (abstractComponentCallbacksC1822o.mRetainInstanceChangedWhileDetached) {
            if (abstractComponentCallbacksC1822o.mRetainInstance) {
                this.f20939d.m9899a(abstractComponentCallbacksC1822o);
            } else {
                this.f20939d.m9903e(abstractComponentCallbacksC1822o);
            }
            abstractComponentCallbacksC1822o.mRetainInstanceChangedWhileDetached = false;
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: h */
    public final void m9789h(C1802A c1802a) {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
        if (abstractComponentCallbacksC1822o.mRetainInstance) {
            this.f20939d.m9903e(abstractComponentCallbacksC1822o);
        }
        String str = abstractComponentCallbacksC1822o.mWho;
        HashMap hashMap = this.f20937b;
        if (hashMap.get(str) == c1802a && ((C1802A) hashMap.put(abstractComponentCallbacksC1822o.mWho, null)) != null && AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: i */
    public final Bundle m9790i(Bundle bundle, String str) {
        HashMap hashMap = this.f20938c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }
}
