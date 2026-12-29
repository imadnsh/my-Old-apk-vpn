package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.Choreographer;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｿ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4878 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4866 f34453;

    public C4878(C4866 c4866) {
        this.f34453 = c4866;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4866 c4866 = this.f34453;
        if (!c4866.f34391) {
            c4866.f34388 = null;
            return;
        }
        HashMap hashMap = new HashMap(c4866.f34390);
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            this.f34453.f34389.post((Runnable) hashMap.get((InterfaceC4096) it.next()));
        }
        C4866 c48662 = this.f34453;
        if (c48662.f34388 == null) {
            c48662.f34388 = new ChoreographerFrameCallbackC4881(this);
        }
        Choreographer.getInstance().postFrameCallback(this.f34453.f34388);
    }
}
