package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: jZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11608jZ1 extends AbstractC12097mZ1 {

    /* renamed from: d */
    public static final C9701Tk1 f50111d = new C9701Tk1(5);

    /* renamed from: c */
    public final boolean f50112c;

    public C11608jZ1(int i, int i2, boolean z) {
        super(i, "topDismiss", i2, "onDismiss");
        this.f50112c = z;
    }

    @Override // p000.AbstractC12097mZ1, p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putBoolean("isNativeDismiss", this.f50112c);
        return createMap;
    }
}
