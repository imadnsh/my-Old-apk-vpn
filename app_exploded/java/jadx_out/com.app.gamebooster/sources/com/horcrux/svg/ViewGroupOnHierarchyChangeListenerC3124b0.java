package com.horcrux.svg;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.horcrux.svg.b0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewGroupOnHierarchyChangeListenerC3124b0 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: a */
    public final /* synthetic */ VirtualViewManager f27502a;

    public ViewGroupOnHierarchyChangeListenerC3124b0(VirtualViewManager virtualViewManager) {
        this.f27502a = virtualViewManager;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        if (view instanceof VirtualView) {
            this.f27502a.invalidateSvgView((VirtualView) view);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        if (view instanceof VirtualView) {
            this.f27502a.invalidateSvgView((VirtualView) view);
        }
    }
}
