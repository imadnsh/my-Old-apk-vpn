package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpecKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10837eo1;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC8272uz;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C1081QC;
import p000.C10987fk0;
import p000.C1276TB;
import p000.C13157t00;
import p000.C6548fC;
import p000.C7945qE;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC11440iX0;
import p000.InterfaceC12255nX0;
import p000.InterfaceC12420oX0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7869p7;
import p000.InterfaceC9728Ty0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZStackElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ ZStackElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZStackElement$toComposable$1(ZStackElement zStackElement, InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.this$0 = zStackElement;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        boolean isHeightGreedy;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        final InterfaceC7869p7 composeAlignment = AlignKt.toComposeAlignment(this.this$0.getAlign());
        List<? extends UIElement> content = this.this$0.getContent();
        final boolean z = false;
        if (!(content instanceof Collection) || !content.isEmpty()) {
            Iterator<T> it = content.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                isHeightGreedy = ZStackElementKt.isHeightGreedy((UIElement) it.next());
                if (isHeightGreedy) {
                    z = true;
                    break;
                }
            }
        }
        ZStackElement zStackElement = this.this$0;
        Function1 function1 = this.$dispatch;
        InterfaceC11202h11 interfaceC11202h11 = this.$modifier;
        InterfaceC12255nX0 interfaceC12255nX0 = new InterfaceC12255nX0() { // from class: com.adapty.ui.internal.ui.element.ZStackElement$toComposable$1.2
            @Override // p000.InterfaceC12255nX0
            public /* bridge */ /* synthetic */ int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i2) {
                return super.maxIntrinsicHeight(interfaceC9728Ty0, list, i2);
            }

            @Override // p000.InterfaceC12255nX0
            public /* bridge */ /* synthetic */ int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i2) {
                return super.maxIntrinsicWidth(interfaceC9728Ty0, list, i2);
            }

            @Override // p000.InterfaceC12255nX0
            /* renamed from: measure-3p2s80s */
            public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List<? extends InterfaceC11440iX0> list, long j) {
                int m33512g;
                Integer valueOf;
                int i2;
                Integer valueOf2;
                int i3;
                AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$Layout");
                AbstractC10379bz0.m10865q(list, "measurables");
                Integer num = null;
                if (C7945qE.m33510e(j) || (z && C7945qE.m33508c(j))) {
                    m33512g = C7945qE.m33512g(j);
                } else {
                    Iterator<T> it2 = list.iterator();
                    if (it2.hasNext()) {
                        try {
                            i2 = ((InterfaceC11440iX0) it2.next()).mo932E(C7945qE.m33513h(j));
                        } catch (IllegalStateException unused) {
                            i2 = 0;
                        }
                        valueOf2 = Integer.valueOf(i2);
                        while (it2.hasNext()) {
                            try {
                                i3 = ((InterfaceC11440iX0) it2.next()).mo932E(C7945qE.m33513h(j));
                            } catch (IllegalStateException unused2) {
                                i3 = 0;
                            }
                            Integer valueOf3 = Integer.valueOf(i3);
                            if (valueOf2.compareTo(valueOf3) < 0) {
                                valueOf2 = valueOf3;
                            }
                        }
                    } else {
                        valueOf2 = null;
                    }
                    if (valueOf2 != null) {
                        if (valueOf2.intValue() <= 0) {
                            valueOf2 = null;
                        }
                        if (valueOf2 != null) {
                            m33512g = C10987fk0.m29587r(valueOf2.intValue(), C7945qE.m33514i(j), C7945qE.m33512g(j));
                        }
                    }
                    m33512g = C7945qE.m33512g(j);
                }
                long m33506a = C7945qE.m33506a(j, 0, 0, 0, m33512g, 2);
                List<? extends InterfaceC11440iX0> list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((InterfaceC11440iX0) it3.next()).mo936P(m33506a));
                }
                Iterator it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    valueOf = Integer.valueOf(((AbstractC10837eo1) it4.next()).f44409a);
                    while (it4.hasNext()) {
                        Integer valueOf4 = Integer.valueOf(((AbstractC10837eo1) it4.next()).f44409a);
                        if (valueOf.compareTo(valueOf4) < 0) {
                            valueOf = valueOf4;
                        }
                    }
                } else {
                    valueOf = null;
                }
                int m29587r = C10987fk0.m29587r(valueOf != null ? valueOf.intValue() : 0, C7945qE.m33515j(j), C7945qE.m33513h(j));
                Iterator it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    Integer valueOf5 = Integer.valueOf(((AbstractC10837eo1) it5.next()).f44410b);
                    loop1: while (true) {
                        num = valueOf5;
                        while (it5.hasNext()) {
                            valueOf5 = Integer.valueOf(((AbstractC10837eo1) it5.next()).f44410b);
                            if (num.compareTo(valueOf5) < 0) {
                                break;
                            }
                        }
                    }
                }
                int m29587r2 = C10987fk0.m29587r(num != null ? num.intValue() : 0, C7945qE.m33514i(j), C7945qE.m33512g(j));
                return interfaceC12584pX0.mo3059R(m29587r, m29587r2, C13157t00.f57499a, new ZStackElement$toComposable$1$2$measure$1(arrayList, composeAlignment, m29587r, m29587r2, interfaceC12584pX0));
            }

            @Override // p000.InterfaceC12255nX0
            public /* bridge */ /* synthetic */ int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i2) {
                return super.minIntrinsicHeight(interfaceC9728Ty0, list, i2);
            }

            @Override // p000.InterfaceC12255nX0
            public /* bridge */ /* synthetic */ int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i2) {
                return super.minIntrinsicWidth(interfaceC9728Ty0, list, i2);
            }
        };
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, interfaceC11202h11);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, interfaceC12255nX0, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        AbstractC9028Gz0.m2871b(DimSpecKt.getLocalParentImposesHeight().mo1432a(Boolean.TRUE), FB1.m2147S(interfaceC1537XB, 1310739149, new ZStackElement$toComposable$1$1$1(zStackElement, function1)), interfaceC1537XB, 56);
        c6548fC2.m29367p(true);
    }
}
