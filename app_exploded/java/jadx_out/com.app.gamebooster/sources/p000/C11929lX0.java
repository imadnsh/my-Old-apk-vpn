package p000;

import androidx.compose.p003ui.node.LayoutNode;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: lX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11929lX0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f51624i;

    /* renamed from: j */
    public final /* synthetic */ C12092mX0 f51625j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11929lX0(C12092mX0 c12092mX0, int i) {
        super(0);
        this.f51624i = i;
        this.f51625j = c12092mX0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        AbstractC10674do1 placementScope;
        switch (this.f51624i) {
            case 0:
                C12092mX0 c12092mX0 = this.f51625j;
                C14022yJ0 c14022yJ0 = c12092mX0.f52517f;
                c14022yJ0.f61014i = 0;
                X31 m9461B = c14022yJ0.f61006a.m9461B();
                Object[] objArr = m9461B.f17378a;
                int i = m9461B.f17380c;
                for (int i2 = 0; i2 < i; i2++) {
                    C12092mX0 c12092mX02 = ((LayoutNode) objArr[i2]).f20652H.f61021p;
                    c12092mX02.f52519h = c12092mX02.f52520i;
                    c12092mX02.f52520i = Integer.MAX_VALUE;
                    c12092mX02.f52530s = false;
                    if (c12092mX02.f52523l == EnumC13208tJ0.f57652b) {
                        c12092mX02.f52523l = EnumC13208tJ0.f57653c;
                    }
                }
                LayoutNode layoutNode = c14022yJ0.f61006a;
                LayoutNode layoutNode2 = c14022yJ0.f61006a;
                X31 m9461B2 = layoutNode.m9461B();
                Object[] objArr2 = m9461B2.f17378a;
                int i3 = m9461B2.f17380c;
                for (int i4 = 0; i4 < i3; i4++) {
                    ((LayoutNode) objArr2[i4]).f20652H.f61021p.f52534w.getClass();
                }
                if (c12092mX0.mo29116J().f18587k) {
                    List<LayoutNode> children$ui = layoutNode2.getChildren$ui();
                    int size = children$ui.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        children$ui.get(i5).getOuterCoordinator$ui().f18587k = true;
                    }
                }
                c12092mX0.mo29116J().mo8610C0().mo511b();
                if (c12092mX0.mo29116J().f18587k) {
                    List<LayoutNode> children$ui2 = layoutNode2.getChildren$ui();
                    int size2 = children$ui2.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        children$ui2.get(i6).getOuterCoordinator$ui().f18587k = false;
                    }
                }
                X31 m9461B3 = layoutNode2.m9461B();
                Object[] objArr3 = m9461B3.f17378a;
                int i7 = m9461B3.f17380c;
                for (int i8 = 0; i8 < i7; i8++) {
                    LayoutNode layoutNode3 = (LayoutNode) objArr3[i8];
                    C14022yJ0 c14022yJ02 = layoutNode3.f20652H;
                    if (c14022yJ02.f61021p.f52519h != layoutNode3.m9510x()) {
                        layoutNode2.m9476R();
                        layoutNode2.m9464E();
                        if (layoutNode3.m9510x() == Integer.MAX_VALUE) {
                            if (c14022yJ02.f61008c || AbstractC10216az0.m10528x(layoutNode3)) {
                                C10782eU0 c10782eU0 = c14022yJ02.f61022q;
                                AbstractC10379bz0.m10862n(c10782eU0);
                                c10782eU0.m29125u0(false);
                            }
                            c14022yJ02.f61021p.m32488v0();
                        }
                    }
                }
                X31 m9461B4 = layoutNode2.m9461B();
                Object[] objArr4 = m9461B4.f17378a;
                int i9 = m9461B4.f17380c;
                for (int i10 = 0; i10 < i9; i10++) {
                    C13534vJ0 c13534vJ0 = ((LayoutNode) objArr4[i10]).f20652H.f61021p.f52534w;
                    c13534vJ0.getClass();
                    c13534vJ0.f58962c = false;
                }
                break;
            case 1:
                C12092mX0 c12092mX03 = this.f51625j;
                c12092mX03.f52517f.m36055a().mo936P(c12092mX03.f52507A);
                break;
            default:
                C12092mX0 c12092mX04 = this.f51625j;
                C14022yJ0 c14022yJ03 = c12092mX04.f52517f;
                AbstractC11715k91 abstractC11715k91 = c14022yJ03.m36055a().f50655q;
                if (abstractC11715k91 == null || (placementScope = abstractC11715k91.f18588l) == null) {
                    placementScope = AbstractC13860xJ0.m35710a(c14022yJ03.f61006a).getPlacementScope();
                }
                Function1 function1 = c12092mX04.f52512F;
                if (function1 == null) {
                    AbstractC11715k91 m36055a = c14022yJ03.m36055a();
                    long j = c12092mX04.f52513G;
                    float f = c12092mX04.f52514H;
                    placementScope.getClass();
                    AbstractC10674do1.m28910a(placementScope, m36055a);
                    m36055a.mo1423q0(C14125yx0.m36234c(j, m36055a.f44413e), f, null);
                } else {
                    AbstractC11715k91 m36055a2 = c14022yJ03.m36055a();
                    long j2 = c12092mX04.f52513G;
                    float f2 = c12092mX04.f52514H;
                    placementScope.getClass();
                    AbstractC10674do1.m28910a(placementScope, m36055a2);
                    m36055a2.mo1423q0(C14125yx0.m36234c(j2, m36055a2.f44413e), f2, function1);
                }
                break;
        }
        return Ti2.f14964a;
    }
}
