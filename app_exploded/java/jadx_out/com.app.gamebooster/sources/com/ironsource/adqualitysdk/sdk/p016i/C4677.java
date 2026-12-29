package com.ironsource.adqualitysdk.sdk.p016i;

import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.〳 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4677 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4462 f33768;

    public C4677(C4462 c4462) {
        this.f33768 = c4462;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4462 c4462 = this.f33768;
        InneractiveContentController inneractiveContentController = (InneractiveContentController) arrayList.get(0);
        VideoContentListener videoContentListener = (VideoContentListener) arrayList.get(1);
        c4462.getClass();
        inneractiveContentController.setEventsListener(videoContentListener);
        return null;
    }
}
