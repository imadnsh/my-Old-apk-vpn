package p000;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* renamed from: xZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13892xZ0 extends FrameLayout implements InterfaceC7775nz {

    /* renamed from: a */
    public final CollapsibleActionView f60438a;

    /* JADX WARN: Multi-variable type inference failed */
    public C13892xZ0(View view) {
        super(view.getContext());
        this.f60438a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // p000.InterfaceC7775nz
    public final void onActionViewCollapsed() {
        this.f60438a.onActionViewCollapsed();
    }

    @Override // p000.InterfaceC7775nz
    public final void onActionViewExpanded() {
        this.f60438a.onActionViewExpanded();
    }
}
