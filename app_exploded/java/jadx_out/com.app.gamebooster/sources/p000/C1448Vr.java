package p000;

import java.io.File;

/* renamed from: Vr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1448Vr implements V01 {

    /* renamed from: a */
    public final /* synthetic */ int f16512a;

    /* renamed from: b */
    public final Object f16513b;

    public /* synthetic */ C1448Vr(Object obj, int i) {
        this.f16512a = i;
        this.f16513b = obj;
    }

    @Override // p000.V01
    /* renamed from: a */
    public final boolean mo296a(Object obj) {
        switch (this.f16512a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        switch (this.f16512a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new U01(new C9685Tc1(bArr), new HY0(1, bArr, (InterfaceC1382Ur) this.f16513b));
            case 1:
                return new U01(new C9685Tc1(obj), new C0550IK(obj.toString(), (C8364wN) this.f16513b, 0));
            default:
                File file = (File) obj;
                return new U01(new C9685Tc1(file), new C0550IK(file, (InterfaceC10240b70) this.f16513b, 1));
        }
    }
}
