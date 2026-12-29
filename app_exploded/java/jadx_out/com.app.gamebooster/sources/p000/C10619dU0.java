package p000;

import androidx.compose.p003ui.node.LayoutNode;
import java.util.List;

/* renamed from: dU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10619dU0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f43392i;

    /* renamed from: j */
    public final /* synthetic */ C10782eU0 f43393j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10619dU0(C10782eU0 c10782eU0, int i) {
        super(0);
        this.f43392i = i;
        this.f43393j = c10782eU0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        AbstractC10129aU0 mo1419S0;
        switch (this.f43392i) {
            case 0:
                C10782eU0 c10782eU0 = this.f43393j;
                C14022yJ0 c14022yJ0 = c10782eU0.f44114f;
                c14022yJ0.f61013h = 0;
                X31 m9461B = c14022yJ0.f61006a.m9461B();
                Object[] objArr = m9461B.f17378a;
                int i = m9461B.f17380c;
                for (int i2 = 0; i2 < i; i2++) {
                    C10782eU0 c10782eU02 = ((LayoutNode) objArr[i2]).f20652H.f61022q;
                    AbstractC10379bz0.m10862n(c10782eU02);
                    c10782eU02.f44116h = c10782eU02.f44117i;
                    c10782eU02.f44117i = Integer.MAX_VALUE;
                    if (c10782eU02.f44118j == EnumC13208tJ0.f57652b) {
                        c10782eU02.f44118j = EnumC13208tJ0.f57653c;
                    }
                }
                LayoutNode layoutNode = c14022yJ0.f61006a;
                LayoutNode layoutNode2 = c14022yJ0.f61006a;
                X31 m9461B2 = layoutNode.m9461B();
                Object[] objArr2 = m9461B2.f17378a;
                int i3 = m9461B2.f17380c;
                for (int i4 = 0; i4 < i3; i4++) {
                    C10782eU0 c10782eU03 = ((LayoutNode) objArr2[i4]).f20652H.f61022q;
                    AbstractC10379bz0.m10862n(c10782eU03);
                    c10782eU03.f44125q.getClass();
                }
                C8752Bw0 c8752Bw0 = c10782eU0.mo29116J().f2312S;
                if (c8752Bw0 != null) {
                    boolean z = c8752Bw0.f18587k;
                    List<LayoutNode> children$ui = layoutNode2.getChildren$ui();
                    int size = children$ui.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        AbstractC10129aU0 mo1419S02 = children$ui.get(i5).getOuterCoordinator$ui().mo1419S0();
                        if (mo1419S02 != null) {
                            mo1419S02.f18587k = z;
                        }
                    }
                }
                C8752Bw0 c8752Bw02 = c10782eU0.mo29116J().f2312S;
                AbstractC10379bz0.m10862n(c8752Bw02);
                c8752Bw02.mo8610C0().mo511b();
                if (c10782eU0.mo29116J().f2312S != null) {
                    List<LayoutNode> children$ui2 = layoutNode2.getChildren$ui();
                    int size2 = children$ui2.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        AbstractC10129aU0 mo1419S03 = children$ui2.get(i6).getOuterCoordinator$ui().mo1419S0();
                        if (mo1419S03 != null) {
                            mo1419S03.f18587k = false;
                        }
                    }
                }
                X31 m9461B3 = layoutNode2.m9461B();
                Object[] objArr3 = m9461B3.f17378a;
                int i7 = m9461B3.f17380c;
                for (int i8 = 0; i8 < i7; i8++) {
                    C10782eU0 c10782eU04 = ((LayoutNode) objArr3[i8]).f20652H.f61022q;
                    AbstractC10379bz0.m10862n(c10782eU04);
                    int i9 = c10782eU04.f44116h;
                    int i10 = c10782eU04.f44117i;
                    if (i9 != i10 && i10 == Integer.MAX_VALUE) {
                        c10782eU04.m29125u0(true);
                    }
                }
                X31 m9461B4 = layoutNode2.m9461B();
                Object[] objArr4 = m9461B4.f17378a;
                int i11 = m9461B4.f17380c;
                for (int i12 = 0; i12 < i11; i12++) {
                    C10782eU0 c10782eU05 = ((LayoutNode) objArr4[i12]).f20652H.f61022q;
                    AbstractC10379bz0.m10862n(c10782eU05);
                    C13534vJ0 c13534vJ0 = c10782eU05.f44125q;
                    c13534vJ0.getClass();
                    c13534vJ0.f58962c = false;
                }
                break;
            case 1:
                C10782eU0 c10782eU06 = this.f43393j;
                C14022yJ0 c14022yJ02 = c10782eU06.f44114f;
                AbstractC10674do1 abstractC10674do1 = null;
                if (AbstractC10216az0.m10528x(c14022yJ02.f61006a) || c14022yJ02.f61008c) {
                    AbstractC11715k91 abstractC11715k91 = c14022yJ02.m36055a().f50655q;
                    if (abstractC11715k91 != null) {
                        abstractC10674do1 = abstractC11715k91.f18588l;
                    }
                } else {
                    AbstractC11715k91 abstractC11715k912 = c14022yJ02.m36055a().f50655q;
                    if (abstractC11715k912 != null && (mo1419S0 = abstractC11715k912.mo1419S0()) != null) {
                        abstractC10674do1 = mo1419S0.f18588l;
                    }
                }
                if (abstractC10674do1 == null) {
                    abstractC10674do1 = AbstractC13860xJ0.m35710a(c14022yJ02.f61006a).getPlacementScope();
                }
                AbstractC10129aU0 mo1419S04 = c14022yJ02.m36055a().mo1419S0();
                AbstractC10379bz0.m10862n(mo1419S04);
                AbstractC10674do1.m28912o(abstractC10674do1, mo1419S04, c10782eU06.f44122n);
                break;
            default:
                C10782eU0 c10782eU07 = this.f43393j;
                AbstractC10129aU0 mo1419S05 = c10782eU07.f44114f.m36055a().mo1419S0();
                AbstractC10379bz0.m10862n(mo1419S05);
                mo1419S05.mo936P(c10782eU07.f44132x);
                break;
        }
        return Ti2.f14964a;
    }
}
