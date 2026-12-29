package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵂ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4538 extends WeakHashMap implements InterfaceC4213 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4512 f33287;

    /* renamed from: ﾒ */
    public final C4293 f33288;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4538(C4512 c4512, WeakHashMap weakHashMap, C4293 c4293) {
        super(weakHashMap);
        this.f33287 = c4512;
        this.f33288 = c4293;
    }

    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        View view = (View) obj;
        WeakReference weakReference = (WeakReference) obj2;
        this.f33287.m20649(this, this.f33288, StringFog.decrypt("bN9DOrqvIZN121Y4hKsTn2/fR328vxQ=\n", "Ir43U8zKYPc=\n"), view, weakReference);
        return (WeakReference) super.put(view, weakReference);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4213
    /* renamed from: ﾒ */
    public final Object mo20488() {
        return this;
    }
}
