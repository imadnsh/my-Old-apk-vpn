package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: mZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12097mZ1 extends AbstractC10552d20 implements InterfaceC13170t41 {

    /* renamed from: a */
    public final String f52570a;

    /* renamed from: b */
    public final String f52571b;

    public AbstractC12097mZ1(int i, String str, int i2, String str2) {
        super(i, i2);
        this.f52570a = str;
        this.f52571b = str2;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // p000.AbstractC10552d20
    public WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return this.f52570a;
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public final String mo7068h() {
        return this.f52571b;
    }
}
