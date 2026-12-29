package p000;

import androidx.media3.common.util.Consumer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface X22 {
    /* renamed from: I */
    int mo66I();

    /* renamed from: f */
    default O22 mo8105f(int i, byte[] bArr, int i2) {
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        mo67r(bArr, 0, i2, W22.f16678c, new WX0(m32841n, 22));
        return new C1409VH(m32841n.m31341g());
    }

    /* renamed from: r */
    void mo67r(byte[] bArr, int i, int i2, W22 w22, Consumer consumer);

    default void reset() {
    }
}
