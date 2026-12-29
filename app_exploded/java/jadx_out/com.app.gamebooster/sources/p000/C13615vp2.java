package p000;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;

/* renamed from: vp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13615vp2 extends AbstractC10552d20 {

    /* renamed from: a */
    public final EnumC13452up2 f59357a;

    /* renamed from: b */
    public final boolean f59358b;

    /* renamed from: c */
    public final WritableMap f59359c;

    /* renamed from: d */
    public final WritableMap f59360d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13615vp2(int i, int i2, EnumC13452up2 enumC13452up2, Rect rect, Rect rect2, boolean z) {
        super(i, i2);
        AbstractC10379bz0.m10865q(rect, "targetRect");
        AbstractC10379bz0.m10865q(rect2, "thresholdRect");
        this.f59357a = enumC13452up2;
        this.f59358b = z;
        this.f59359c = AbstractC13778wp2.m35512c(rect);
        this.f59360d = AbstractC13778wp2.m35512c(rect2);
    }

    @Override // p000.AbstractC10552d20
    public final boolean experimental_isSynchronous() {
        return this.f59358b;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putInt(C5126m4.a.f35779t, this.f59357a.f58674a);
        createMap.putMap("targetRect", this.f59359c);
        createMap.putMap("thresholdRect", this.f59360d);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "modeChange";
    }
}
