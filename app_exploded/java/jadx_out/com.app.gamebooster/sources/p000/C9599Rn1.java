package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: Rn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9599Rn1 extends AbstractC11790kg0 {

    /* renamed from: e */
    public final /* synthetic */ int f13350e = 1;

    /* renamed from: f */
    public final double f13351f;

    /* renamed from: g */
    public final float f13352g;

    /* renamed from: h */
    public final float f13353h;

    /* renamed from: i */
    public final double f13354i;

    public C9599Rn1(C9545Qn1 c9545Qn1) {
        super(c9545Qn1);
        this.f13351f = c9545Qn1.f12682L;
        this.f13352g = c9545Qn1.f12684N;
        this.f13353h = c9545Qn1.f12685O;
        this.f13354i = c9545Qn1.f12683M;
    }

    @Override // p000.AbstractC11790kg0
    /* renamed from: a */
    public final void mo1191a(WritableMap writableMap) {
        switch (this.f13350e) {
            case 0:
                super.mo1191a(writableMap);
                writableMap.putDouble("scale", this.f13351f);
                writableMap.putDouble("focalX", AbstractC13263th0.m34702W(this.f13352g));
                writableMap.putDouble("focalY", AbstractC13263th0.m34702W(this.f13353h));
                writableMap.putDouble("velocity", this.f13354i);
                break;
            default:
                super.mo1191a(writableMap);
                writableMap.putDouble("rotation", this.f13351f);
                writableMap.putDouble("anchorX", AbstractC13263th0.m34702W(this.f13352g));
                writableMap.putDouble("anchorY", AbstractC13263th0.m34702W(this.f13353h));
                writableMap.putDouble("velocity", this.f13354i);
                break;
        }
    }

    public C9599Rn1(KJ1 kj1) {
        super(kj1);
        this.f13351f = kj1.f7856M;
        this.f13352g = kj1.f7858O;
        this.f13353h = kj1.f7859P;
        this.f13354i = kj1.f7857N;
    }
}
