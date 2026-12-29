package com.vungle.ads.internal.embeddedbrowser;

import java.lang.ref.WeakReference;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5913j extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Object f41749a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5913j(Object obj) {
        super(0);
        this.f41749a = obj;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        WeakReference weakReference;
        EmbeddedBrowserActivity embeddedBrowserActivity;
        WeakReference weakReference2 = C5919o.f41771e;
        if ((weakReference2 != null ? weakReference2.get() : null) == this.f41749a && (weakReference = C5919o.f41770d) != null && (embeddedBrowserActivity = (EmbeddedBrowserActivity) weakReference.get()) != null) {
            embeddedBrowserActivity.f41715s = "ad_dismissed";
            embeddedBrowserActivity.finish();
        }
        return Ti2.f14964a;
    }
}
