package p000;

import com.facebook.react.bridge.WritableMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CT0 extends AbstractC11790kg0 {

    /* renamed from: e */
    public final float f1918e;

    /* renamed from: f */
    public final float f1919f;

    /* renamed from: g */
    public final float f1920g;

    /* renamed from: h */
    public final float f1921h;

    /* renamed from: i */
    public final int f1922i;

    public CT0(BT0 bt0) {
        super(bt0);
        this.f1918e = bt0.f50218s;
        this.f1919f = bt0.f50219t;
        this.f1920g = bt0.m31721o();
        this.f1921h = bt0.m31722p();
        this.f1922i = (int) (bt0.f1080S - bt0.f1079R);
    }

    @Override // p000.AbstractC11790kg0
    /* renamed from: a */
    public final void mo1191a(WritableMap writableMap) {
        super.mo1191a(writableMap);
        writableMap.putDouble("x", AbstractC13263th0.m34702W(this.f1918e));
        writableMap.putDouble("y", AbstractC13263th0.m34702W(this.f1919f));
        writableMap.putDouble("absoluteX", AbstractC13263th0.m34702W(this.f1920g));
        writableMap.putDouble("absoluteY", AbstractC13263th0.m34702W(this.f1921h));
        writableMap.putInt("duration", this.f1922i);
    }
}
