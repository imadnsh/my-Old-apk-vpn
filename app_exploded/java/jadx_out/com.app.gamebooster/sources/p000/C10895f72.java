package p000;

import kotlin.KotlinNothingValueException;

/* renamed from: f72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10895f72 implements InterfaceC10405c72 {

    /* renamed from: a */
    public final long f44663a;

    /* renamed from: b */
    public final /* synthetic */ C11221h72 f44664b;

    public C10895f72(C11221h72 c11221h72, long j) {
        this.f44664b = c11221h72;
        this.f44663a = j;
    }

    @Override // p000.InterfaceC10405c72
    /* renamed from: K */
    public final long mo10992K(YI0 yi0) {
        YI0 yi02 = (YI0) this.f44664b.f46120d.getValue();
        if (yi02 != null) {
            return yi0.mo8557x(yi02, this.f44663a);
        }
        AbstractC13634vw0.m35247d("Tried to open context menu before the anchor was placed.");
        throw new KotlinNothingValueException();
    }

    @Override // p000.InterfaceC10405c72
    /* renamed from: M */
    public final C11403iE1 mo10993M(YI0 yi0) {
        return Uv2.m7504g(mo10992K(yi0), 0L);
    }

    @Override // p000.InterfaceC10405c72
    /* renamed from: x */
    public final C10242b72 mo10994x() {
        return AbstractC10379bz0.m10868t(this.f44664b);
    }
}
