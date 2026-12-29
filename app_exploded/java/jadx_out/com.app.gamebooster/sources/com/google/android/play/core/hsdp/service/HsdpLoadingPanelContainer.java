package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HsdpLoadingPanelContainer extends FrameLayout {

    /* renamed from: a */
    public Runnable f27295a;

    public HsdpLoadingPanelContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Runnable runnable = this.f27295a;
        if (runnable != null) {
            removeCallbacks(runnable);
            post(this.f27295a);
        }
    }

    public void setOnConfigurationChangedListener(Runnable runnable) {
        this.f27295a = runnable;
    }
}
