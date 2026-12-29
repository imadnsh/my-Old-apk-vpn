package p000;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: eq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6522eq implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final InterfaceC7869p7 f44419a;

    /* renamed from: b */
    public final boolean f44420b;

    public C6522eq(boolean z, InterfaceC7869p7 interfaceC7869p7) {
        this.f44419a = interfaceC7869p7;
        this.f44420b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6522eq)) {
            return false;
        }
        C6522eq c6522eq = (C6522eq) obj;
        return AbstractC10379bz0.m10859k(this.f44419a, c6522eq.f44419a) && this.f44420b == c6522eq.f44420b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f44420b) + (this.f44419a.hashCode() * 31);
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(final InterfaceC12584pX0 interfaceC12584pX0, final List list, long j) {
        int m33515j;
        int m33514i;
        AbstractC10837eo1 mo936P;
        boolean isEmpty = list.isEmpty();
        C13157t00 c13157t00 = C13157t00.f57499a;
        if (isEmpty) {
            return interfaceC12584pX0.mo3059R(C7945qE.m33515j(j), C7945qE.m33514i(j), c13157t00, new C0301Eb(29));
        }
        long j2 = this.f44420b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final InterfaceC11440iX0 interfaceC11440iX0 = (InterfaceC11440iX0) list.get(0);
            Object mo3081t = interfaceC11440iX0.mo3081t();
            C1644Yp c1644Yp = mo3081t instanceof C1644Yp ? (C1644Yp) mo3081t : null;
            if (c1644Yp != null ? c1644Yp.f18846b : false) {
                m33515j = C7945qE.m33515j(j);
                m33514i = C7945qE.m33514i(j);
                int m33515j2 = C7945qE.m33515j(j);
                int m33514i2 = C7945qE.m33514i(j);
                if (!((m33514i2 >= 0) & (m33515j2 >= 0))) {
                    AbstractC13471uw0.m35010a("width and height must be >= 0");
                }
                mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34618h(m33515j2, m33515j2, m33514i2, m33514i2));
            } else {
                mo936P = interfaceC11440iX0.mo936P(j2);
                m33515j = Math.max(C7945qE.m33515j(j), mo936P.f44409a);
                m33514i = Math.max(C7945qE.m33514i(j), mo936P.f44410b);
            }
            final int i = m33514i;
            final int i2 = m33515j;
            final AbstractC10837eo1 abstractC10837eo1 = mo936P;
            return interfaceC12584pX0.mo3059R(i2, i, c13157t00, new Function1() { // from class: cq
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    AbstractC1977bq.m10733b((AbstractC10674do1) obj, AbstractC10837eo1.this, interfaceC11440iX0, interfaceC12584pX0.getLayoutDirection(), i2, i, this.f44419a);
                    return Ti2.f14964a;
                }
            });
        }
        final AbstractC10837eo1[] abstractC10837eo1Arr = new AbstractC10837eo1[list.size()];
        final WE1 we1 = new WE1();
        we1.f16818a = C7945qE.m33515j(j);
        final WE1 we12 = new WE1();
        we12.f16818a = C7945qE.m33514i(j);
        List list2 = list;
        int size = list2.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC11440iX0 interfaceC11440iX02 = (InterfaceC11440iX0) list.get(i3);
            Object mo3081t2 = interfaceC11440iX02.mo3081t();
            C1644Yp c1644Yp2 = mo3081t2 instanceof C1644Yp ? (C1644Yp) mo3081t2 : null;
            if (c1644Yp2 != null ? c1644Yp2.f18846b : false) {
                z = true;
            } else {
                AbstractC10837eo1 mo936P2 = interfaceC11440iX02.mo936P(j2);
                abstractC10837eo1Arr[i3] = mo936P2;
                we1.f16818a = Math.max(we1.f16818a, mo936P2.f44409a);
                we12.f16818a = Math.max(we12.f16818a, mo936P2.f44410b);
            }
        }
        if (z) {
            int i4 = we1.f16818a;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = we12.f16818a;
            long m34611a = AbstractC8158tE.m34611a(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                InterfaceC11440iX0 interfaceC11440iX03 = (InterfaceC11440iX0) list.get(i7);
                Object mo3081t3 = interfaceC11440iX03.mo3081t();
                C1644Yp c1644Yp3 = mo3081t3 instanceof C1644Yp ? (C1644Yp) mo3081t3 : null;
                if (c1644Yp3 != null ? c1644Yp3.f18846b : false) {
                    abstractC10837eo1Arr[i7] = interfaceC11440iX03.mo936P(m34611a);
                }
            }
        }
        return interfaceC12584pX0.mo3059R(we1.f16818a, we12.f16818a, c13157t00, new Function1() { // from class: dq
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                AbstractC10837eo1[] abstractC10837eo1Arr2 = abstractC10837eo1Arr;
                int length = abstractC10837eo1Arr2.length;
                int i8 = 0;
                int i9 = 0;
                while (i9 < length) {
                    int i10 = i8;
                    AbstractC10837eo1 abstractC10837eo12 = abstractC10837eo1Arr2[i9];
                    AbstractC10379bz0.m10863o(abstractC10837eo12, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    AbstractC1977bq.m10733b(abstractC10674do1, abstractC10837eo12, (InterfaceC11440iX0) list.get(i10), interfaceC12584pX0.getLayoutDirection(), we1.f16818a, we12.f16818a, this.f44419a);
                    i9++;
                    i8 = i10 + 1;
                }
                return Ti2.f14964a;
            }
        });
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb.append(this.f44419a);
        sb.append(", propagateMinConstraints=");
        return GD0.m2532n(sb, this.f44420b, ')');
    }
}
