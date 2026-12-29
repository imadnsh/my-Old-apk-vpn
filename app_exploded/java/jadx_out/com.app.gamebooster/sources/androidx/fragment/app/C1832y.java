package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p000.AbstractC12305no2;
import p000.C12599pd0;
import p000.C13286to2;

/* renamed from: androidx.fragment.app.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1832y extends AbstractC12305no2 {

    /* renamed from: g */
    public static final C12599pd0 f21070g = new C12599pd0(0);

    /* renamed from: d */
    public final boolean f21074d;

    /* renamed from: a */
    public final HashMap f21071a = new HashMap();

    /* renamed from: b */
    public final HashMap f21072b = new HashMap();

    /* renamed from: c */
    public final HashMap f21073c = new HashMap();

    /* renamed from: e */
    public boolean f21075e = false;

    /* renamed from: f */
    public boolean f21076f = false;

    public C1832y(boolean z) {
        this.f21074d = z;
    }

    /* renamed from: a */
    public final void m9899a(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (this.f21076f) {
            if (AbstractC1831x.m9841M(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        String str = abstractComponentCallbacksC1822o.mWho;
        HashMap hashMap = this.f21071a;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(abstractComponentCallbacksC1822o.mWho, abstractComponentCallbacksC1822o);
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: b */
    public final void m9900b(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + abstractComponentCallbacksC1822o);
        }
        m9902d(abstractComponentCallbacksC1822o.mWho, z);
    }

    /* renamed from: c */
    public final void m9901c(String str, boolean z) {
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m9902d(str, z);
    }

    /* renamed from: d */
    public final void m9902d(String str, boolean z) {
        HashMap hashMap = this.f21072b;
        C1832y c1832y = (C1832y) hashMap.get(str);
        if (c1832y != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c1832y.f21072b.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c1832y.m9901c((String) it.next(), true);
                }
            }
            c1832y.onCleared();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f21073c;
        C13286to2 c13286to2 = (C13286to2) hashMap2.get(str);
        if (c13286to2 != null) {
            c13286to2.m34757a();
            hashMap2.remove(str);
        }
    }

    /* renamed from: e */
    public final void m9903e(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        if (this.f21076f) {
            if (AbstractC1831x.m9841M(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f21071a.remove(abstractComponentCallbacksC1822o.mWho) == null || !AbstractC1831x.m9841M(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + abstractComponentCallbacksC1822o);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1832y.class == obj.getClass()) {
            C1832y c1832y = (C1832y) obj;
            if (this.f21071a.equals(c1832y.f21071a) && this.f21072b.equals(c1832y.f21072b) && this.f21073c.equals(c1832y.f21073c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f21073c.hashCode() + ((this.f21072b.hashCode() + (this.f21071a.hashCode() * 31)) * 31);
    }

    @Override // p000.AbstractC12305no2
    public final void onCleared() {
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f21075e = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f21071a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f21072b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f21073c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
