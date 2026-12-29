package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: za0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14218za0 implements InterfaceC10600dK1 {

    /* renamed from: a */
    public final InterfaceC0573Ih f61874a;

    /* renamed from: b */
    public final InterfaceC0719Kh f61875b;

    /* renamed from: c */
    public final float f61876c;

    /* renamed from: d */
    public final C8427xH f61877d;

    /* renamed from: e */
    public final float f61878e;

    /* renamed from: f */
    public final C13894xa0 f61879f;

    public C14218za0(InterfaceC0573Ih interfaceC0573Ih, InterfaceC0719Kh interfaceC0719Kh, float f, C8427xH c8427xH, float f2, C13894xa0 c13894xa0) {
        this.f61874a = interfaceC0573Ih;
        this.f61875b = interfaceC0719Kh;
        this.f61876c = f;
        this.f61877d = c8427xH;
        this.f61878e = f2;
        this.f61879f = c13894xa0;
    }

    /* renamed from: f */
    public static int m36329f(List list, int i, int i2, int i3, C13894xa0 c13894xa0) {
        boolean z;
        boolean z2;
        long m34771a = C13311tx0.m34771a(0, 0);
        if (!list.isEmpty()) {
            int i4 = Integer.MAX_VALUE;
            C1114Qh c1114Qh = new C1114Qh(c13894xa0, AbstractC8158tE.m34611a(0, i, 0, Integer.MAX_VALUE), i2, i3);
            InterfaceC9674Sy0 interfaceC9674Sy0 = (InterfaceC9674Sy0) AbstractC8207tz.m34798T0(0, list);
            int mo932E = interfaceC9674Sy0 != null ? interfaceC9674Sy0.mo932E(i) : 0;
            int mo934L = interfaceC9674Sy0 != null ? interfaceC9674Sy0.mo934L(mo932E) : 0;
            boolean z3 = true;
            if (list.size() > 1) {
                z = true;
            } else {
                z = true;
                z3 = false;
            }
            int i5 = 0;
            if (c1114Qh.m6083b(z3, 0, C13311tx0.m34771a(i, Integer.MAX_VALUE), interfaceC9674Sy0 == null ? null : new C13311tx0(C13311tx0.m34771a(mo934L, mo932E)), 0, 0, 0, false, false).f14998c) {
                c13894xa0.getClass();
                EnumC13568va0 enumC13568va0 = EnumC13568va0.f59154a;
                m34771a = m34771a;
            } else {
                int size = list.size();
                int i6 = i;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i9 >= size) {
                        break;
                    }
                    int i12 = i6 - mo934L;
                    int i13 = i9 + 1;
                    int max = Math.max(i8, mo932E);
                    InterfaceC9674Sy0 interfaceC9674Sy02 = (InterfaceC9674Sy0) AbstractC8207tz.m34798T0(i13, list);
                    mo932E = interfaceC9674Sy02 != null ? interfaceC9674Sy02.mo932E(i) : 0;
                    int mo934L2 = interfaceC9674Sy02 != null ? interfaceC9674Sy02.mo934L(mo932E) + i2 : 0;
                    if (i9 + 2 < list.size()) {
                        i9 = i13;
                        z2 = z;
                    } else {
                        i9 = i13;
                        z2 = false;
                    }
                    int i14 = i9 - i11;
                    int i15 = i7;
                    int i16 = mo934L2;
                    C1317Tp m6083b = c1114Qh.m6083b(z2, i14, C13311tx0.m34771a(i12, i4), interfaceC9674Sy02 == null ? null : new C13311tx0(C13311tx0.m34771a(mo934L2, mo932E)), i15, i5, max, false, false);
                    if (m6083b.f14997b) {
                        int i17 = max + i3 + i5;
                        c1114Qh.m6082a(m6083b, interfaceC9674Sy02 != null, i15, i17, i12, i14);
                        int i18 = i16 - i2;
                        i7 = i15 + 1;
                        if (m6083b.f14998c) {
                            i10 = i9;
                            i5 = i17;
                            break;
                        }
                        i6 = i;
                        i11 = i9;
                        mo934L = i18;
                        i5 = i17;
                        i8 = 0;
                    } else {
                        mo934L = i16;
                        i6 = i12;
                        i7 = i15;
                        i8 = max;
                    }
                    i10 = i9;
                    i4 = Integer.MAX_VALUE;
                    z = true;
                }
                m34771a = C13311tx0.m34771a(i5 - i3, i10);
            }
        }
        return (int) (m34771a >> 32);
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: a */
    public final void mo9225a(int i, int[] iArr, int[] iArr2, InterfaceC12584pX0 interfaceC12584pX0) {
        this.f61874a.mo3275e(interfaceC12584pX0, i, iArr, interfaceC12584pX0.getLayoutDirection(), iArr2);
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: b */
    public final int mo9226b(AbstractC10837eo1 abstractC10837eo1) {
        return abstractC10837eo1.mo29121i0();
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: c */
    public final int mo9227c(AbstractC10837eo1 abstractC10837eo1) {
        return abstractC10837eo1.mo29123l0();
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: d */
    public final long mo9228d(int i, int i2, int i3, boolean z) {
        C11578jK1 c11578jK1 = AbstractC11415iK1.f47065a;
        return !z ? AbstractC8158tE.m34611a(i, i2, 0, i3) : Y51.m8394A(i, i2, 0, i3);
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: e */
    public final InterfaceC12420oX0 mo9229e(final AbstractC10837eo1[] abstractC10837eo1Arr, InterfaceC12584pX0 interfaceC12584pX0, final int[] iArr, int i, final int i2, final int[] iArr2, final int i3, final int i4, final int i5) {
        final EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
        return interfaceC12584pX0.mo3059R(i, i2, C13157t00.f57499a, new Function1() { // from class: ya0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AbstractC0492HP abstractC0492HP;
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                int[] iArr3 = iArr2;
                int i6 = iArr3 != null ? iArr3[i3] : 0;
                int i7 = i4;
                for (int i8 = i7; i8 < i5; i8++) {
                    AbstractC10837eo1 abstractC10837eo1 = abstractC10837eo1Arr[i8];
                    AbstractC10379bz0.m10862n(abstractC10837eo1);
                    Object mo3081t = abstractC10837eo1.mo3081t();
                    C10763eK1 c10763eK1 = mo3081t instanceof C10763eK1 ? (C10763eK1) mo3081t : null;
                    if (c10763eK1 == null || (abstractC0492HP = c10763eK1.f44021c) == null) {
                        abstractC0492HP = this.f61877d;
                    }
                    abstractC10674do1.m28918k(abstractC10837eo1, iArr[i8 - i7], abstractC0492HP.mo3143h(i2, abstractC10837eo1.mo29121i0(), enumC10270bJ0) + i6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                return Ti2.f14964a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14218za0)) {
            return false;
        }
        C14218za0 c14218za0 = (C14218za0) obj;
        c14218za0.getClass();
        return this.f61874a.equals(c14218za0.f61874a) && this.f61875b.equals(c14218za0.f61875b) && C0432GV.m2636b(this.f61876c, c14218za0.f61876c) && this.f61877d.equals(c14218za0.f61877d) && C0432GV.m2636b(this.f61878e, c14218za0.f61878e) && AbstractC10379bz0.m10859k(this.f61879f, c14218za0.f61879f);
    }

    public final int hashCode() {
        return this.f61879f.hashCode() + GD0.m2519a(Integer.MAX_VALUE, GD0.m2519a(Integer.MAX_VALUE, AbstractC8432xM.m35716b(this.f61878e, (this.f61877d.hashCode() + AbstractC8432xM.m35716b(this.f61876c, (this.f61875b.hashCode() + ((this.f61874a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f61874a + ", verticalArrangement=" + this.f61875b + ", mainAxisSpacing=" + ((Object) C0432GV.m2637c(this.f61876c)) + ", crossAxisAlignment=" + this.f61877d + ", crossAxisArrangementSpacing=" + ((Object) C0432GV.m2637c(this.f61878e)) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f61879f + ')';
    }
}
