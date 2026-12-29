package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: vk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13599vk1 extends AbstractC10552d20 {

    /* renamed from: a */
    public final int f59306a;

    /* renamed from: b */
    public final float f59307b;

    public C13599vk1(int i, int i2, float f) {
        super(i);
        this.f59306a = i2;
        this.f59307b = (Float.isInfinite(f) || Float.isNaN(f)) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : f;
    }

    @Override // p000.AbstractC10552d20
    public final void dispatch(RCTEventEmitter rCTEventEmitter) {
        AbstractC10379bz0.m10865q(rCTEventEmitter, "rctEventEmitter");
        int viewTag = getViewTag();
        String internal_getEventNameCompat = internal_getEventNameCompat();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putInt(C5126m4.i.f35940O, this.f59306a);
        createMap.putDouble("offset", this.f59307b);
        rCTEventEmitter.receiveEvent(viewTag, internal_getEventNameCompat, createMap);
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topPageScroll";
    }
}
