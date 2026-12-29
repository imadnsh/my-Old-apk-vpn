package p000;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;

/* renamed from: yz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14131yz0 extends AbstractC0183Cm {

    /* renamed from: c */
    public final int f61532c;

    /* renamed from: d */
    public final int f61533d;

    /* renamed from: e */
    public C13231tU1 f61534e;

    public C14131yz0(int i) {
        if (!(i > 0)) {
            throw new IllegalArgumentException();
        }
        this.f61532c = 2;
        this.f61533d = i;
    }

    @Override // p000.AbstractC0183Cm, p000.InterfaceC8849Dq1
    /* renamed from: b */
    public final InterfaceC0993Os mo1388b() {
        if (this.f61534e == null) {
            this.f61534e = new C13231tU1(GD0.m2524f(this.f61532c, "i", this.f61533d, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ));
        }
        return this.f61534e;
    }

    @Override // p000.AbstractC0183Cm
    /* renamed from: c */
    public final void mo1389c(Bitmap bitmap) {
        NativeBlurFilter.m16117a(this.f61532c, this.f61533d, bitmap);
    }
}
