package p000;

import android.graphics.Bitmap;

/* renamed from: G9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0402G9 implements InterfaceC9928Xq0 {

    /* renamed from: a */
    public final Bitmap f4794a;

    public C0402G9(Bitmap bitmap) {
        this.f4794a = bitmap;
    }

    /* renamed from: a */
    public final int m2493a() {
        Bitmap.Config config = this.f4794a.getConfig();
        AbstractC10379bz0.m10862n(config);
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 3;
        }
        return config == Bitmap.Config.HARDWARE ? 4 : 0;
    }
}
