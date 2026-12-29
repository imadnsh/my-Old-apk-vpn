package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: lX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7615lX extends AbstractC10552d20 {

    /* renamed from: a */
    public final float f51623a;

    public C7615lX(int i, int i2, float f) {
        super(i, i2);
        this.f51623a = f;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putDouble("offset", this.f51623a);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topDrawerSlide";
    }
}
