package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KH1 implements InterfaceC0021AJ, InterfaceC8429xJ {

    /* renamed from: a */
    public final RunnableC8496yM f7809a;

    /* renamed from: b */
    public final C8297vM f7810b;

    /* renamed from: c */
    public int f7811c;

    /* renamed from: d */
    public int f7812d = -1;

    /* renamed from: e */
    public KF0 f7813e;

    /* renamed from: f */
    public List f7814f;

    /* renamed from: g */
    public int f7815g;

    /* renamed from: h */
    public volatile U01 f7816h;

    /* renamed from: i */
    public File f7817i;

    /* renamed from: j */
    public LH1 f7818j;

    public KH1(C8297vM c8297vM, RunnableC8496yM runnableC8496yM) {
        this.f7810b = c8297vM;
        this.f7809a = runnableC8496yM;
    }

    @Override // p000.InterfaceC0021AJ
    /* renamed from: b */
    public final boolean mo136b() {
        List list;
        ArrayList m7122X;
        ArrayList m35120a = this.f7810b.m35120a();
        boolean z = false;
        if (!m35120a.isEmpty()) {
            C8297vM c8297vM = this.f7810b;
            C10918fG1 m35184a = c8297vM.f58998c.m35184a();
            Class<?> cls = c8297vM.f58999d.getClass();
            Class cls2 = c8297vM.f59002g;
            Class cls3 = c8297vM.f59006k;
            C9076Hw0 c9076Hw0 = m35184a.f44855h;
            G21 g21 = (G21) ((AtomicReference) c9076Hw0.f6090b).getAndSet(null);
            if (g21 == null) {
                g21 = new G21(cls, cls2, cls3);
            } else {
                g21.f4744a = cls;
                g21.f4745b = cls2;
                g21.f4746c = cls3;
            }
            synchronized (((C1969bi) c9076Hw0.f6091c)) {
                list = (List) ((C1969bi) c9076Hw0.f6091c).get(g21);
            }
            ((AtomicReference) c9076Hw0.f6090b).set(g21);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                C10251bA2 c10251bA2 = m35184a.f44848a;
                synchronized (c10251bA2) {
                    m7122X = ((C1320Ts) c10251bA2.f21691a).m7122X(cls);
                }
                Iterator it = m7122X.iterator();
                while (it.hasNext()) {
                    Iterator it2 = m35184a.f44850c.m5582i((Class) it.next(), cls2).iterator();
                    while (it2.hasNext()) {
                        Class cls4 = (Class) it2.next();
                        if (!m35184a.f44853f.m5656a(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                C9076Hw0 c9076Hw02 = m35184a.f44855h;
                List unmodifiableList = Collections.unmodifiableList(arrayList);
                synchronized (((C1969bi) c9076Hw02.f6091c)) {
                    ((C1969bi) c9076Hw02.f6091c).put(new G21(cls, cls2, cls3), unmodifiableList);
                }
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List list3 = this.f7814f;
                    if (list3 != null && this.f7815g < list3.size()) {
                        this.f7816h = null;
                        while (!z && this.f7815g < this.f7814f.size()) {
                            List list4 = this.f7814f;
                            int i = this.f7815g;
                            this.f7815g = i + 1;
                            V01 v01 = (V01) list4.get(i);
                            File file = this.f7817i;
                            C8297vM c8297vM2 = this.f7810b;
                            this.f7816h = v01.mo297b(file, c8297vM2.f59000e, c8297vM2.f59001f, c8297vM2.f59004i);
                            if (this.f7816h != null && this.f7810b.m35122c(this.f7816h.f15134c.mo2370a()) != null) {
                                this.f7816h.f15134c.mo2372d(this.f7810b.f59010o, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                    int i2 = this.f7812d + 1;
                    this.f7812d = i2;
                    if (i2 >= list2.size()) {
                        int i3 = this.f7811c + 1;
                        this.f7811c = i3;
                        if (i3 >= m35120a.size()) {
                            break;
                        }
                        this.f7812d = 0;
                    }
                    KF0 kf0 = (KF0) m35120a.get(this.f7811c);
                    Class cls5 = (Class) list2.get(this.f7812d);
                    Id2 m35124e = this.f7810b.m35124e(cls5);
                    C8297vM c8297vM3 = this.f7810b;
                    this.f7818j = new LH1(c8297vM3.f58998c.f59273a, kf0, c8297vM3.f59009n, c8297vM3.f59000e, c8297vM3.f59001f, m35124e, cls5, c8297vM3.f59004i);
                    File mo10889d = c8297vM3.f59003h.m35259f().mo10889d(this.f7818j);
                    this.f7817i = mo10889d;
                    if (mo10889d != null) {
                        this.f7813e = kf0;
                        this.f7814f = this.f7810b.f58998c.m35184a().m29412f(mo10889d);
                        this.f7815g = 0;
                    }
                }
            } else if (!File.class.equals(this.f7810b.f59006k)) {
                throw new IllegalStateException("Failed to find any load path from " + this.f7810b.f58999d.getClass() + " to " + this.f7810b.f59006k);
            }
        }
        return false;
    }

    @Override // p000.InterfaceC8429xJ
    /* renamed from: c */
    public final void mo4094c(Exception exc) {
        this.f7809a.mo3819c(this.f7818j, exc, this.f7816h.f15134c, 4);
    }

    @Override // p000.InterfaceC0021AJ
    public final void cancel() {
        U01 u01 = this.f7816h;
        if (u01 != null) {
            u01.f15134c.cancel();
        }
    }

    @Override // p000.InterfaceC8429xJ
    /* renamed from: f */
    public final void mo4095f(Object obj) {
        this.f7809a.mo3818a(this.f7813e, obj, this.f7816h.f15134c, 4, this.f7818j);
    }
}
