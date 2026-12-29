package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴹ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4529 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4484 f33268;

    /* renamed from: ﾇ */
    public final /* synthetic */ View f33269;

    public C4529(C4484 c4484, View view) {
        this.f33268 = c4484;
        this.f33269 = view;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4424 c4424 = this.f33268.f32989.f32878;
        View view = this.f33269;
        C4424 c44242 = C4424.f32817;
        synchronized (c4424) {
            Iterator it = c4424.f32819.iterator();
            while (it.hasNext()) {
                ((InterfaceC3858k1) it.next()).mo20513(view);
            }
        }
    }
}
