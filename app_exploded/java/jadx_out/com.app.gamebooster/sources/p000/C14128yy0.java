package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: yy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14128yy0 extends AbstractC10552d20 {

    /* renamed from: a */
    public final String f61524a;

    /* renamed from: b */
    public final WritableMap f61525b;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public C14128yy0(int i, int i2, String str, WritableMap writableMap) {
        super(i, i2);
        this.f61524a = str;
        this.f61525b = writableMap;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        return this.f61525b;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return this.f61524a;
    }
}
