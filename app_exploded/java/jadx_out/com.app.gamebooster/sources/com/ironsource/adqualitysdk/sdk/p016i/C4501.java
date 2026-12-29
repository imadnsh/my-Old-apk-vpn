package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴋ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4501 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4484 f33031;

    /* renamed from: ﾇ */
    public final /* synthetic */ View f33032;

    public C4501(C4484 c4484, View view) {
        this.f33031 = c4484;
        this.f33032 = view;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4424 c4424 = this.f33031.f32989.f32878;
        View view = this.f33032;
        C4424 c44242 = C4424.f32817;
        synchronized (c4424) {
            Iterator it = c4424.f32819.iterator();
            while (it.hasNext()) {
                ((InterfaceC3858k1) it.next()).mo20512(view);
            }
        }
    }
}
