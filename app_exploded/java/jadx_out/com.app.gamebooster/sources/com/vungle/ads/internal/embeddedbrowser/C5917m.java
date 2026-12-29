package com.vungle.ads.internal.embeddedbrowser;

import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.lang.ref.WeakReference;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5917m extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Object f41765a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5917m(Object obj) {
        super(0);
        this.f41765a = obj;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        EmbeddedBrowserActivity embeddedBrowserActivity;
        WeakReference weakReference = C5919o.f41771e;
        if ((weakReference != null ? weakReference.get() : null) == this.f41765a) {
            C5919o.f41771e = null;
            C5911i c5911i = C5919o.f41769c;
            C5919o.f41769c = c5911i != null ? C5911i.m27730a(c5911i) : null;
            WeakReference weakReference2 = C5919o.f41770d;
            if (weakReference2 != null && (embeddedBrowserActivity = (EmbeddedBrowserActivity) weakReference2.get()) != null) {
                C5911i c5911i2 = embeddedBrowserActivity.f41697a;
                embeddedBrowserActivity.f41697a = c5911i2 != null ? C5911i.m27730a(c5911i2) : null;
            }
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowser", "[release] ad released, the browser stays open");
        }
        return Ti2.f14964a;
    }
}
