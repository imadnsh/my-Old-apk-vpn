package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: f90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10899f90 extends AbstractC11790kg0 {

    /* renamed from: e */
    public final /* synthetic */ int f44676e = 1;

    /* renamed from: f */
    public final float f44677f;

    /* renamed from: g */
    public final float f44678g;

    /* renamed from: h */
    public final float f44679h;

    /* renamed from: i */
    public final float f44680i;

    public C10899f90(C10736e90 c10736e90) {
        super(c10736e90);
        this.f44677f = c10736e90.f50218s;
        this.f44678g = c10736e90.f50219t;
        this.f44679h = c10736e90.m31721o();
        this.f44680i = c10736e90.m31722p();
    }

    @Override // p000.AbstractC11790kg0
    /* renamed from: a */
    public final void mo1191a(WritableMap writableMap) {
        switch (this.f44676e) {
            case 0:
                super.mo1191a(writableMap);
                writableMap.putDouble("x", AbstractC13263th0.m34702W(this.f44677f));
                writableMap.putDouble("y", AbstractC13263th0.m34702W(this.f44678g));
                writableMap.putDouble("absoluteX", AbstractC13263th0.m34702W(this.f44679h));
                writableMap.putDouble("absoluteY", AbstractC13263th0.m34702W(this.f44680i));
                break;
            default:
                super.mo1191a(writableMap);
                writableMap.putDouble("x", AbstractC13263th0.m34702W(this.f44677f));
                writableMap.putDouble("y", AbstractC13263th0.m34702W(this.f44678g));
                writableMap.putDouble("absoluteX", AbstractC13263th0.m34702W(this.f44679h));
                writableMap.putDouble("absoluteY", AbstractC13263th0.m34702W(this.f44680i));
                break;
        }
    }

    public C10899f90(C10566d62 c10566d62) {
        super(c10566d62);
        this.f44677f = c10566d62.f50218s;
        this.f44678g = c10566d62.f50219t;
        this.f44679h = c10566d62.m31721o();
        this.f44680i = c10566d62.m31722p();
    }
}
