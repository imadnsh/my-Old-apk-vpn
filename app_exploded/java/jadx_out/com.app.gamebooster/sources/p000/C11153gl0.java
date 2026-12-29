package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: gl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11153gl0 extends AbstractC11790kg0 {

    /* renamed from: e */
    public final float f45805e;

    /* renamed from: f */
    public final float f45806f;

    /* renamed from: g */
    public final float f45807g;

    /* renamed from: h */
    public final float f45808h;

    /* renamed from: i */
    public final K12 f45809i;

    public C11153gl0(C10990fl0 c10990fl0) {
        super(c10990fl0);
        this.f45805e = c10990fl0.f50218s;
        this.f45806f = c10990fl0.f50219t;
        this.f45807g = c10990fl0.m31721o();
        this.f45808h = c10990fl0.m31722p();
        this.f45809i = c10990fl0.f45180N;
    }

    @Override // p000.AbstractC11790kg0
    /* renamed from: a */
    public final void mo1191a(WritableMap writableMap) {
        super.mo1191a(writableMap);
        writableMap.putDouble("x", AbstractC13263th0.m34702W(this.f45805e));
        writableMap.putDouble("y", AbstractC13263th0.m34702W(this.f45806f));
        writableMap.putDouble("absoluteX", AbstractC13263th0.m34702W(this.f45807g));
        writableMap.putDouble("absoluteY", AbstractC13263th0.m34702W(this.f45808h));
        K12 k12 = this.f45809i;
        if (k12.f7560e == -1.0d) {
            return;
        }
        writableMap.putMap("stylusData", k12.m3947a());
    }
}
