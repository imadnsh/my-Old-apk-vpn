package p000;

import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GJ0 implements W12 {

    /* renamed from: a */
    public final C12678q31 f4879a;

    /* renamed from: b */
    public final /* synthetic */ HJ0 f4880b;

    /* renamed from: c */
    public final /* synthetic */ Object f4881c;

    public GJ0(HJ0 hj0, Object obj) {
        this.f4880b = hj0;
        this.f4881c = obj;
        int[] iArr = AbstractC8970Fx0.f4654a;
        this.f4879a = new C12678q31();
    }

    @Override // p000.W12
    /* renamed from: a */
    public final long mo2549a(int i) {
        LayoutNode layoutNode = (LayoutNode) this.f4880b.f5620j.m5135g(this.f4881c);
        if (layoutNode == null || !layoutNode.m9469J()) {
            return 0L;
        }
        int size = layoutNode.getChildren$ui().size();
        if (i < 0 || i >= size) {
            AbstractC13145sw0.m34493d("Index (" + i + ") is out of bound of [0, " + size + ')');
        }
        if (!this.f4879a.m33469b(i)) {
            return 0L;
        }
        return (layoutNode.getChildren$ui().get(i).m9512z() << 32) | (layoutNode.getChildren$ui().get(i).m9502p() & 4294967295L);
    }

    @Override // p000.W12
    /* renamed from: b */
    public final void mo2550b(C12479or1 c12479or1) {
        C7954qN c7954qN;
        AbstractC11039g11 abstractC11039g11;
        LayoutNode layoutNode = (LayoutNode) this.f4880b.f5620j.m5135g(this.f4881c);
        if (layoutNode == null || (c7954qN = layoutNode.f20651G) == null || (abstractC11039g11 = (AbstractC11039g11) c7954qN.f55492g) == null) {
            return;
        }
        AbstractC9028Gz0.m2876d0(abstractC11039g11, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", c12479or1);
    }

    @Override // p000.W12
    /* renamed from: c */
    public final void mo2551c(int i, long j) {
        HJ0 hj0 = this.f4880b;
        LayoutNode layoutNode = (LayoutNode) hj0.f5620j.m5135g(this.f4881c);
        if (layoutNode == null || !layoutNode.m9469J()) {
            return;
        }
        int size = layoutNode.getChildren$ui().size();
        if (i < 0 || i >= size) {
            AbstractC13145sw0.m34493d("Index (" + i + ") is out of bound of [0, " + size + ')');
        }
        if (layoutNode.m9470K()) {
            AbstractC13145sw0.m34490a("Pre-measure called on node that is not placed");
        }
        LayoutNode layoutNode2 = hj0.f5611a;
        layoutNode2.f20680r = true;
        ((AndroidComposeView) AbstractC13860xJ0.m35710a(layoutNode)).m9541s(layoutNode.getChildren$ui().get(i), j);
        layoutNode2.f20680r = false;
        this.f4879a.m33468a(i);
    }

    @Override // p000.W12
    /* renamed from: d */
    public final int mo2552d() {
        List<LayoutNode> children$ui;
        LayoutNode layoutNode = (LayoutNode) this.f4880b.f5620j.m5135g(this.f4881c);
        if (layoutNode == null || (children$ui = layoutNode.getChildren$ui()) == null) {
            return 0;
        }
        return children$ui.size();
    }

    @Override // p000.W12
    public final void dispose() {
        HJ0 hj0 = this.f4880b;
        LayoutNode layoutNode = hj0.f5611a;
        hj0.m3044h();
        O31 o31 = hj0.f5620j;
        Object obj = this.f4881c;
        LayoutNode layoutNode2 = (LayoutNode) o31.m5139k(obj);
        if (layoutNode2 != null) {
            if (hj0.f5625o <= 0) {
                AbstractC13145sw0.m34491b("No pre-composed items to dispose");
            }
            int m8114j = ((X31) ((C31) layoutNode.m9501o()).f1571b).m8114j(layoutNode2);
            if (m8114j < ((X31) ((C31) layoutNode.m9501o()).f1571b).f17380c - hj0.f5625o) {
                AbstractC13145sw0.m34491b("Item is not in pre-composed item range");
            }
            hj0.f5624n++;
            hj0.f5625o--;
            AJ0 aj0 = (AJ0) hj0.f5616f.m5135g(layoutNode2);
            if (aj0 != null) {
                HJ0.m3040c(aj0);
            }
            int i = (((X31) ((C31) layoutNode.m9501o()).f1571b).f17380c - hj0.f5625o) - hj0.f5624n;
            hj0.m3046j(m8114j, i);
            hj0.m3043g(i);
        }
        if (hj0.f5623m.m8113i(obj)) {
            LayoutNode.m9457Y(layoutNode, true, 6);
        }
    }
}
