package p000;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: Ac */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0040Ac implements NH1 {

    /* renamed from: a */
    public final /* synthetic */ int f364a;

    /* renamed from: b */
    public final C9076Hw0 f365b;

    public /* synthetic */ C0040Ac(C9076Hw0 c9076Hw0, int i) {
        this.f364a = i;
        this.f365b = c9076Hw0;
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        switch (this.f364a) {
            case 0:
                ImageHeaderParser$ImageType m29048R = AbstractC6490eM.m29048R((ArrayList) this.f365b.f6090b, (ByteBuffer) obj);
                if (m29048R == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && m29048R == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                }
                break;
            default:
                C9076Hw0 c9076Hw0 = this.f365b;
                ImageHeaderParser$ImageType m29047Q = AbstractC6490eM.m29047Q((ArrayList) c9076Hw0.f6090b, (InputStream) obj, (C13210tK0) c9076Hw0.f6091c);
                if (m29047Q == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && m29047Q == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                }
                break;
        }
        return true;
    }

    @Override // p000.NH1
    /* renamed from: b */
    public final JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        ImageDecoder.Source createSource;
        ImageDecoder.Source createSource2;
        switch (this.f364a) {
            case 0:
                createSource = ImageDecoder.createSource((ByteBuffer) obj);
                return C9076Hw0.m3334e(createSource, i, i2, c8721Bg1);
            default:
                createSource2 = ImageDecoder.createSource(AbstractC6656gs.m29851b((InputStream) obj));
                return C9076Hw0.m3334e(createSource2, i, i2, c8721Bg1);
        }
    }
}
