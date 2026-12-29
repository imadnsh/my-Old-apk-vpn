package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CQ1 implements AQ1, InterfaceC1516Ws {

    /* renamed from: a */
    public final String f1860a;

    /* renamed from: b */
    public final QF0 f1861b;

    /* renamed from: c */
    public final int f1862c;

    /* renamed from: d */
    public final List f1863d;

    /* renamed from: e */
    public final HashSet f1864e;

    /* renamed from: f */
    public final String[] f1865f;

    /* renamed from: g */
    public final AQ1[] f1866g;

    /* renamed from: h */
    public final List[] f1867h;

    /* renamed from: i */
    public final boolean[] f1868i;

    /* renamed from: j */
    public final Map f1869j;

    /* renamed from: k */
    public final AQ1[] f1870k;

    /* renamed from: l */
    public final C13497v42 f1871l;

    public CQ1(String str, QF0 qf0, int i, List list, C8070rx c8070rx) {
        AbstractC10379bz0.m10865q(str, "serialName");
        this.f1860a = str;
        this.f1861b = qf0;
        this.f1862c = i;
        this.f1863d = c8070rx.f56565b;
        ArrayList arrayList = c8070rx.f56566c;
        AbstractC10379bz0.m10865q(arrayList, "<this>");
        HashSet hashSet = new HashSet(AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList, 12)));
        AbstractC8207tz.m34822r1(arrayList, hashSet);
        this.f1864e = hashSet;
        int i2 = 0;
        this.f1865f = (String[]) arrayList.toArray(new String[0]);
        this.f1866g = Uv2.m7526r(c8070rx.f56568e);
        this.f1867h = (List[]) c8070rx.f56569f.toArray(new List[0]);
        ArrayList arrayList2 = c8070rx.f56570g;
        AbstractC10379bz0.m10865q(arrayList2, "<this>");
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            zArr[i2] = ((Boolean) it.next()).booleanValue();
            i2++;
        }
        this.f1868i = zArr;
        String[] strArr = this.f1865f;
        AbstractC10379bz0.m10865q(strArr, "<this>");
        C7755ni c7755ni = new C7755ni(new C1399V7(strArr, 19), 1);
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(c7755ni, 10));
        Iterator it2 = c7755ni.iterator();
        while (true) {
            C0363FX c0363fx = (C0363FX) it2;
            if (!c0363fx.f4295b.hasNext()) {
                this.f1869j = AbstractC10949fW0.m29447t0(arrayList3);
                this.f1870k = Uv2.m7526r(list);
                this.f1871l = AbstractC13019s81.m34078U(new KN1(this, 2));
                return;
            }
            C9018Gu0 c9018Gu0 = (C9018Gu0) c0363fx.next();
            arrayList3.add(new Pair(c9018Gu0.f5344b, Integer.valueOf(c9018Gu0.f5343a)));
        }
    }

    @Override // p000.InterfaceC1516Ws
    /* renamed from: a */
    public final Set mo538a() {
        return this.f1864e;
    }

    @Override // p000.AQ1
    /* renamed from: b */
    public final QF0 mo106b() {
        return this.f1861b;
    }

    @Override // p000.AQ1
    /* renamed from: c */
    public final boolean mo107c() {
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: d */
    public final int mo108d(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        Integer num = (Integer) this.f1869j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p000.AQ1
    /* renamed from: e */
    public final int mo109e() {
        return this.f1862c;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof CQ1) {
            AQ1 aq1 = (AQ1) obj;
            if (AbstractC10379bz0.m10859k(this.f1860a, aq1.mo113i()) && Arrays.equals(this.f1870k, ((CQ1) obj).f1870k)) {
                int mo109e = aq1.mo109e();
                int i2 = this.f1862c;
                if (i2 == mo109e) {
                    for (0; i < i2; i + 1) {
                        AQ1[] aq1Arr = this.f1866g;
                        i = (AbstractC10379bz0.m10859k(aq1Arr[i].mo113i(), aq1.mo112h(i).mo113i()) && AbstractC10379bz0.m10859k(aq1Arr[i].mo106b(), aq1.mo112h(i).mo106b())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: f */
    public final String mo110f(int i) {
        return this.f1865f[i];
    }

    @Override // p000.AQ1
    /* renamed from: g */
    public final List mo111g(int i) {
        return this.f1867h[i];
    }

    @Override // p000.AQ1
    public final List getAnnotations() {
        return this.f1863d;
    }

    @Override // p000.AQ1
    /* renamed from: h */
    public final AQ1 mo112h(int i) {
        return this.f1866g[i];
    }

    public final int hashCode() {
        return ((Number) this.f1871l.getValue()).intValue();
    }

    @Override // p000.AQ1
    /* renamed from: i */
    public final String mo113i() {
        return this.f1860a;
    }

    @Override // p000.AQ1
    public final boolean isInline() {
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: j */
    public final boolean mo114j(int i) {
        return this.f1868i[i];
    }

    public final String toString() {
        return AbstractC8207tz.m34802X0(C10987fk0.m29598w0(0, this.f1862c), ", ", GD0.m2531m(new StringBuilder(), this.f1860a, '('), ")", new C11599jV0(this, 28), 24);
    }
}
