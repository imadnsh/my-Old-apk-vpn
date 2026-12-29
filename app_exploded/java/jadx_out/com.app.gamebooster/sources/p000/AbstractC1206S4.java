package p000;

import android.content.Intent;
import android.os.Bundle;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* renamed from: S4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1206S4 {

    /* renamed from: a */
    public final LinkedHashMap f13613a = new LinkedHashMap();

    /* renamed from: b */
    public final LinkedHashMap f13614b = new LinkedHashMap();

    /* renamed from: c */
    public final LinkedHashMap f13615c = new LinkedHashMap();

    /* renamed from: d */
    public final ArrayList f13616d = new ArrayList();

    /* renamed from: e */
    public final transient LinkedHashMap f13617e = new LinkedHashMap();

    /* renamed from: f */
    public final LinkedHashMap f13618f = new LinkedHashMap();

    /* renamed from: g */
    public final Bundle f13619g = new Bundle();

    /* renamed from: a */
    public final boolean m6633a(int i, int i2, Intent intent) {
        String str = (String) this.f13613a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        C0940O4 c0940o4 = (C0940O4) this.f13617e.get(str);
        if ((c0940o4 != null ? c0940o4.f10625a : null) != null) {
            ArrayList arrayList = this.f13616d;
            if (arrayList.contains(str)) {
                c0940o4.f10625a.onActivityResult(c0940o4.f10626b.mo2483c(i2, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f13618f.remove(str);
        this.f13619g.putParcelable(str, new C0204D4(i2, intent));
        return true;
    }

    /* renamed from: b */
    public abstract void mo6634b(int i, AbstractC0397G4 abstractC0397G4, Object obj);

    /* renamed from: c */
    public final C1141R4 m6635c(String str, AbstractC0397G4 abstractC0397G4, InterfaceC0268E4 interfaceC0268E4) {
        AbstractC10379bz0.m10865q(str, "key");
        m6637e(str);
        this.f13617e.put(str, new C0940O4(abstractC0397G4, interfaceC0268E4));
        LinkedHashMap linkedHashMap = this.f13618f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            interfaceC0268E4.onActivityResult(obj);
        }
        Bundle bundle = this.f13619g;
        C0204D4 c0204d4 = (C0204D4) QF0.m5951E(bundle, str, C0204D4.class);
        if (c0204d4 != null) {
            bundle.remove(str);
            interfaceC0268E4.onActivityResult(abstractC0397G4.mo2483c(c0204d4.f2411a, c0204d4.f2412b));
        }
        return new C1141R4(this, str, abstractC0397G4, 1);
    }

    /* renamed from: d */
    public final C1141R4 m6636d(final String str, XN0 xn0, final AbstractC0397G4 abstractC0397G4, final InterfaceC0268E4 interfaceC0268E4) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(abstractC0397G4, "contract");
        AbstractC10379bz0.m10865q(interfaceC0268E4, "callback");
        HN0 lifecycle = xn0.getLifecycle();
        ZN0 zn0 = (ZN0) lifecycle;
        if (zn0.f19234d.compareTo(FN0.f4191d) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + xn0 + " is attempting to register while current state is " + zn0.f19234d + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        m6637e(str);
        LinkedHashMap linkedHashMap = this.f13615c;
        C1006P4 c1006p4 = (C1006P4) linkedHashMap.get(str);
        if (c1006p4 == null) {
            c1006p4 = new C1006P4(lifecycle);
        }
        PN0 pn0 = new PN0() { // from class: N4
            @Override // p000.PN0
            public final void onStateChanged(XN0 xn02, EN0 en0) {
                AbstractC1206S4 abstractC1206S4 = AbstractC1206S4.this;
                Bundle bundle = abstractC1206S4.f13619g;
                LinkedHashMap linkedHashMap2 = abstractC1206S4.f13617e;
                LinkedHashMap linkedHashMap3 = abstractC1206S4.f13618f;
                String str2 = str;
                AbstractC10379bz0.m10865q(str2, "$key");
                InterfaceC0268E4 interfaceC0268E42 = interfaceC0268E4;
                AbstractC10379bz0.m10865q(interfaceC0268E42, "$callback");
                AbstractC0397G4 abstractC0397G42 = abstractC0397G4;
                AbstractC10379bz0.m10865q(abstractC0397G42, "$contract");
                if (EN0.ON_START != en0) {
                    if (EN0.ON_STOP == en0) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (EN0.ON_DESTROY == en0) {
                            abstractC1206S4.m6638f(str2);
                            return;
                        }
                        return;
                    }
                }
                linkedHashMap2.put(str2, new C0940O4(abstractC0397G42, interfaceC0268E42));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    interfaceC0268E42.onActivityResult(obj);
                }
                C0204D4 c0204d4 = (C0204D4) QF0.m5951E(bundle, str2, C0204D4.class);
                if (c0204d4 != null) {
                    bundle.remove(str2);
                    interfaceC0268E42.onActivityResult(abstractC0397G42.mo2483c(c0204d4.f2411a, c0204d4.f2412b));
                }
            }
        };
        c1006p4.f11328a.mo3078a(pn0);
        c1006p4.f11329b.add(pn0);
        linkedHashMap.put(str, c1006p4);
        return new C1141R4(this, str, abstractC0397G4, 0);
    }

    /* renamed from: e */
    public final void m6637e(String str) {
        LinkedHashMap linkedHashMap = this.f13614b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        Iterator it = ((C1082QD) AbstractC13386uQ1.m34895l0(C1073Q4.f12203j)).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            Integer valueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f13613a;
            if (!linkedHashMap2.containsKey(valueOf)) {
                int intValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue), str);
                linkedHashMap.put(str, Integer.valueOf(intValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* renamed from: f */
    public final void m6638f(String str) {
        Integer num;
        AbstractC10379bz0.m10865q(str, "key");
        if (!this.f13616d.contains(str) && (num = (Integer) this.f13614b.remove(str)) != null) {
            this.f13613a.remove(num);
        }
        this.f13617e.remove(str);
        LinkedHashMap linkedHashMap = this.f13618f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Dropping pending result for request ", str, ": ");
            m4597n.append(linkedHashMap.get(str));
            AbstractC6925S.m30769z("ActivityResultRegistry", m4597n.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f13619g;
        if (bundle.containsKey(str)) {
            AbstractC6925S.m30769z("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C0204D4) QF0.m5951E(bundle, str, C0204D4.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f13615c;
        C1006P4 c1006p4 = (C1006P4) linkedHashMap2.get(str);
        if (c1006p4 != null) {
            ArrayList arrayList = c1006p4.f11329b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c1006p4.f11328a.mo3079b((PN0) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
