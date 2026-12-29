package p000;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout$BaseBehavior;

/* renamed from: o8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7786o8 extends C0134C2 {

    /* renamed from: d */
    public final /* synthetic */ int f53770d = 1;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f53771e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f53772f;

    /* renamed from: g */
    public final /* synthetic */ Object f53773g;

    public C7786o8(AndroidComposeView androidComposeView, LayoutNode layoutNode, AndroidComposeView androidComposeView2) {
        this.f53771e = androidComposeView;
        this.f53773g = layoutNode;
        this.f53772f = androidComposeView2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d2, code lost:
    
        if (r5.intValue() == r10.getSemanticsOwner().m6998a().f12462g) goto L44;
     */
    @Override // p000.C0134C2
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo990d(p000.C1592Y2 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7786o8.mo990d(Y2, android.view.View):void");
    }

    @Override // p000.C0134C2
    /* renamed from: g */
    public boolean mo993g(View view, int i, Bundle bundle) {
        boolean z;
        switch (this.f53770d) {
            case 1:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f53772f;
                AppBarLayout$BaseBehavior appBarLayout$BaseBehavior = (AppBarLayout$BaseBehavior) this.f53773g;
                C0977Oe c0977Oe = (C0977Oe) this.f53771e;
                if (i != 4096) {
                    if (i != 8192) {
                        break;
                    } else {
                        if (appBarLayout$BaseBehavior.m16368x() != 0) {
                            z = false;
                            View m16362u = AppBarLayout$BaseBehavior.m16362u(appBarLayout$BaseBehavior, coordinatorLayout);
                            if (!m16362u.canScrollVertically(-1)) {
                                c0977Oe.setExpanded(true);
                                break;
                            } else {
                                int i2 = -c0977Oe.getDownNestedPreScrollRange();
                                if (i2 != 0) {
                                    appBarLayout$BaseBehavior.m16369y(coordinatorLayout, (C0977Oe) this.f53771e, m16362u, i2, new int[]{0, 0});
                                    break;
                                }
                            }
                        } else {
                            z = false;
                        }
                        break;
                    }
                } else {
                    c0977Oe.setExpanded(false);
                    break;
                }
        }
        return super.mo993g(view, i, bundle);
    }

    public C7786o8(C0977Oe c0977Oe, CoordinatorLayout coordinatorLayout, AppBarLayout$BaseBehavior appBarLayout$BaseBehavior) {
        this.f53773g = appBarLayout$BaseBehavior;
        this.f53771e = c0977Oe;
        this.f53772f = coordinatorLayout;
    }
}
