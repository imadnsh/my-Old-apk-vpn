package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IG0 extends AbstractC10552d20 {

    /* renamed from: f */
    public static final HG0 f6251f = HG0.f5592b;

    /* renamed from: g */
    public static final HG0 f6252g = HG0.f5593c;

    /* renamed from: h */
    public static final HG0 f6253h = HG0.f5594d;

    /* renamed from: i */
    public static final HG0 f6254i = HG0.f5595e;

    /* renamed from: a */
    public final HG0 f6255a;

    /* renamed from: b */
    public final double f6256b;

    /* renamed from: c */
    public final double f6257c;

    /* renamed from: d */
    public final int f6258d;

    /* renamed from: e */
    public final int f6259e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IG0(int i, int i2, HG0 hg0, double d, double d2, int i3, int i4) {
        super(i, i2);
        AbstractC10379bz0.m10865q(hg0, "event");
        this.f6255a = hg0;
        this.f6256b = d;
        this.f6257c = d2;
        this.f6258d = i3;
        this.f6259e = i4;
    }

    @Override // p000.AbstractC10552d20
    public final boolean canCoalesce() {
        return false;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, this.f6257c);
        createMap.putDouble("height", this.f6256b);
        createMap.putInt("duration", this.f6258d);
        createMap.putInt("target", this.f6259e);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return this.f6255a.f5597a;
    }
}
