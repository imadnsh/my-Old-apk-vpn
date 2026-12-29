package p000;

import java.io.File;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ui2 implements V01 {

    /* renamed from: b */
    public static final Ui2 f15678b = new Ui2(0);

    /* renamed from: a */
    public final /* synthetic */ int f15679a;

    public /* synthetic */ Ui2(int i) {
        this.f15679a = i;
    }

    @Override // p000.V01
    /* renamed from: a */
    public final boolean mo296a(Object obj) {
        switch (this.f15679a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        switch (this.f15679a) {
            case 0:
                return new U01(new C9685Tc1(obj), new C6393cs(obj, 1));
            case 1:
                File file = (File) obj;
                return new U01(new C9685Tc1(file), new C6393cs(file, 0));
            default:
                return null;
        }
    }
}
