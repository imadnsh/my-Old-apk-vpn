package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LT1 extends AbstractC10552d20 {

    /* renamed from: a */
    public final int f8700a;

    /* renamed from: b */
    public final boolean f8701b;

    public LT1(int i, int i2, int i3, boolean z) {
        super(i, i2);
        this.f8700a = i3;
        this.f8701b = z;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt(FirebaseAnalytics.Param.INDEX, this.f8700a);
        createMap.putBoolean("isStable", this.f8701b);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topSheetDetentChanged";
    }
}
