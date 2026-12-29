package p000;

import android.util.Base64;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.util.Assertions;

/* renamed from: yC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8486yC implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f60965a;

    public /* synthetic */ C8486yC(int i) {
        this.f60965a = i;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        switch (this.f60965a) {
            case 0:
                try {
                    Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    return (VideoFrameProcessor.Factory) Assertions.checkNotNull(cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null));
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            case 1:
                byte[] bArr = new byte[12];
                C8099sP.f56969i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 2:
                return new C1485WO();
            default:
                throw new IllegalStateException();
        }
    }
}
