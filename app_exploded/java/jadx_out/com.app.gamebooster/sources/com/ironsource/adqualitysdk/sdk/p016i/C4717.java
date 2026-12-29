package com.ironsource.adqualitysdk.sdk.p016i;

import com.amazon.device.ads.DTBFetchManager;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﬥ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4717 extends HashMap implements InterfaceC4213 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4709 f33922;

    /* renamed from: ﾒ */
    public final C4293 f33923;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4717(C4709 c4709, HashMap hashMap, C4293 c4293) {
        super(hashMap);
        this.f33922 = c4709;
        this.f33923 = c4293;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        DTBFetchManager dTBFetchManager = (DTBFetchManager) obj2;
        this.f33922.m20649(this, this.f33923, StringFog.decrypt("wAwPouS9lGrJOSOF5qyFacw5PozMqIcs9C05\n", "hFhN5IHJ9wI=\n"), str, dTBFetchManager);
        return (DTBFetchManager) super.put(str, dTBFetchManager);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4213
    /* renamed from: ﾒ */
    public final Object mo20488() {
        return this;
    }
}
