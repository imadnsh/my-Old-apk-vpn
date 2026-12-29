package p000;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p003ui.node.LayoutNode;
import java.util.List;

/* renamed from: ub */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8246ub implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final /* synthetic */ En2 f58539a;

    /* renamed from: b */
    public final /* synthetic */ LayoutNode f58540b;

    public C8246ub(En2 en2, LayoutNode layoutNode) {
        this.f58539a = en2;
        this.f58540b = layoutNode;
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        En2 en2 = this.f58539a;
        ViewGroup.LayoutParams layoutParams = en2.getLayoutParams();
        AbstractC10379bz0.m10862n(layoutParams);
        en2.measure(AbstractC8515yb.m36162l(en2, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return en2.getMeasuredHeight();
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        En2 en2 = this.f58539a;
        ViewGroup.LayoutParams layoutParams = en2.getLayoutParams();
        AbstractC10379bz0.m10862n(layoutParams);
        en2.measure(makeMeasureSpec, AbstractC8515yb.m36162l(en2, 0, i, layoutParams.height));
        return en2.getMeasuredWidth();
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        En2 en2 = this.f58539a;
        int childCount = en2.getChildCount();
        C13157t00 c13157t00 = C13157t00.f57499a;
        if (childCount == 0) {
            return interfaceC12584pX0.mo3059R(C7945qE.m33515j(j), C7945qE.m33514i(j), c13157t00, C6734i3.f46811u);
        }
        if (C7945qE.m33515j(j) != 0) {
            en2.getChildAt(0).setMinimumWidth(C7945qE.m33515j(j));
        }
        if (C7945qE.m33514i(j) != 0) {
            en2.getChildAt(0).setMinimumHeight(C7945qE.m33514i(j));
        }
        int m33515j = C7945qE.m33515j(j);
        int m33513h = C7945qE.m33513h(j);
        ViewGroup.LayoutParams layoutParams = en2.getLayoutParams();
        AbstractC10379bz0.m10862n(layoutParams);
        int m36162l = AbstractC8515yb.m36162l(en2, m33515j, m33513h, layoutParams.width);
        int m33514i = C7945qE.m33514i(j);
        int m33512g = C7945qE.m33512g(j);
        ViewGroup.LayoutParams layoutParams2 = en2.getLayoutParams();
        AbstractC10379bz0.m10862n(layoutParams2);
        en2.measure(m36162l, AbstractC8515yb.m36162l(en2, m33514i, m33512g, layoutParams2.height));
        return interfaceC12584pX0.mo3059R(en2.getMeasuredWidth(), en2.getMeasuredHeight(), c13157t00, new C8111sb(en2, this.f58540b, 1));
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        En2 en2 = this.f58539a;
        ViewGroup.LayoutParams layoutParams = en2.getLayoutParams();
        AbstractC10379bz0.m10862n(layoutParams);
        en2.measure(AbstractC8515yb.m36162l(en2, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return en2.getMeasuredHeight();
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        En2 en2 = this.f58539a;
        ViewGroup.LayoutParams layoutParams = en2.getLayoutParams();
        AbstractC10379bz0.m10862n(layoutParams);
        en2.measure(makeMeasureSpec, AbstractC8515yb.m36162l(en2, 0, i, layoutParams.height));
        return en2.getMeasuredWidth();
    }
}
