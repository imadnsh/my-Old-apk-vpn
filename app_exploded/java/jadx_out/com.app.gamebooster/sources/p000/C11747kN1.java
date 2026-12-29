package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* renamed from: kN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11747kN1 extends AbstractC10552d20 {

    /* renamed from: a */
    public final float f50792a;

    /* renamed from: b */
    public final boolean f50793b;

    /* renamed from: c */
    public final boolean f50794c;

    /* renamed from: d */
    public final short f50795d;

    public C11747kN1(int i, int i2, float f, boolean z, boolean z2, short s) {
        super(i, i2);
        this.f50792a = f;
        this.f50793b = z;
        this.f50794c = z2;
        this.f50795d = s;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return this.f50795d;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, this.f50792a);
        createMap.putInt("closing", this.f50793b ? 1 : 0);
        createMap.putInt("goingForward", this.f50794c ? 1 : 0);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topTransitionProgress";
    }
}
