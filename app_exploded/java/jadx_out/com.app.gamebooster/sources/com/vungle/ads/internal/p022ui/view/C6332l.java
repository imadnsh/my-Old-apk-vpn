package com.vungle.ads.internal.p022ui.view;

import android.app.Activity;
import com.vungle.ads.internal.util.AbstractC6341b;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.ui.view.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6332l extends AbstractC6341b {

    /* renamed from: a */
    public final /* synthetic */ C6333m f42706a;

    public C6332l(C6333m c6333m) {
        this.f42706a = c6333m;
    }

    @Override // com.vungle.ads.internal.util.AbstractC6341b
    /* renamed from: a */
    public final void mo28458a(Activity activity) {
        WeakReference weakReference;
        AbstractC10379bz0.m10865q(activity, "activity");
        weakReference = this.f42706a.f42709f;
        if (AbstractC10379bz0.m10859k(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("NativeAd-VideoContentView", "onActivityPaused and pause video");
            TextureViewSurfaceTextureListenerC6324d videoView = this.f42706a.getVideoView();
            if (videoView != null) {
                videoView.m28436h();
            }
        }
    }

    @Override // com.vungle.ads.internal.util.AbstractC6341b
    /* renamed from: b */
    public final void mo28459b(Activity activity) {
        WeakReference weakReference;
        AbstractC10379bz0.m10865q(activity, "activity");
        weakReference = this.f42706a.f42709f;
        if (AbstractC10379bz0.m10859k(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("NativeAd-VideoContentView", "onActivityResumed and try to play video");
            TextureViewSurfaceTextureListenerC6324d videoView = this.f42706a.getVideoView();
            if (videoView != null) {
                videoView.m28438j();
            }
        }
    }
}
