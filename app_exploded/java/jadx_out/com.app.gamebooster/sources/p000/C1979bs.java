package p000;

import android.graphics.ImageDecoder;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: bs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1979bs implements NH1 {

    /* renamed from: a */
    public final /* synthetic */ int f22065a;

    /* renamed from: b */
    public final C0054Ao f22066b;

    public C1979bs(int i) {
        this.f22065a = i;
        switch (i) {
            case 1:
                this.f22066b = new C0054Ao();
                break;
            default:
                this.f22066b = new C0054Ao();
                break;
        }
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        switch (this.f22065a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // p000.NH1
    /* renamed from: b */
    public final JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        ImageDecoder.Source createSource;
        ImageDecoder.Source createSource2;
        switch (this.f22065a) {
            case 0:
                createSource = ImageDecoder.createSource((ByteBuffer) obj);
                return this.f22066b.m314c(createSource, i, i2, c8721Bg1);
            default:
                createSource2 = ImageDecoder.createSource(AbstractC6656gs.m29851b((InputStream) obj));
                return this.f22066b.m314c(createSource2, i, i2, c8721Bg1);
        }
    }
}
