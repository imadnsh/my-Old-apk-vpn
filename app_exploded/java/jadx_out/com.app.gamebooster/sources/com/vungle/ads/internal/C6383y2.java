package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.bidding.C5861g;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.y2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6383y2 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f42815a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6383y2(Context context) {
        super(0);
        this.f42815a = context;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return ServiceLocator.f41613d.m28406a(this.f42815a).getService(C5861g.class);
    }
}
