package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᔨ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4434 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4424 f32842;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC3858k1 f32843;

    public C4434(C4424 c4424, InterfaceC3858k1 interfaceC3858k1) {
        this.f32842 = c4424;
        this.f32843 = interfaceC3858k1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        Iterator it = this.f32842.f32820.iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) it.next()).get();
            if (view != null) {
                AbstractC3865n.m20532(new C4439(this, view));
            }
        }
    }
}
