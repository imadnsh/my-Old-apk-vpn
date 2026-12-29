package p000;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* renamed from: mP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7673mP implements ImageDecoder$OnHeaderDecodedListener {

    /* renamed from: a */
    public final C13758wj0 f52453a = C13758wj0.m35497a();

    /* renamed from: b */
    public final int f52454b;

    /* renamed from: c */
    public final int f52455c;

    /* renamed from: d */
    public final EnumC8231uM f52456d;

    /* renamed from: e */
    public final C0166CV f52457e;

    /* renamed from: f */
    public final boolean f52458f;

    /* renamed from: g */
    public final EnumC12313nr1 f52459g;

    public C7673mP(int i, int i2, C8721Bg1 c8721Bg1) {
        this.f52454b = i;
        this.f52455c = i2;
        this.f52456d = (EnumC8231uM) c8721Bg1.m711a(C0295EV.f3422f);
        this.f52457e = (C0166CV) c8721Bg1.m711a(C0166CV.f1946g);
        C14075yg1 c14075yg1 = C0295EV.f3425i;
        this.f52458f = c8721Bg1.m711a(c14075yg1) != null && ((Boolean) c8721Bg1.m711a(c14075yg1)).booleanValue();
        this.f52459g = (EnumC12313nr1) c8721Bg1.m711a(C0295EV.f3423g);
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Size size;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        if (this.f52453a.m35499c(this.f52454b, this.f52455c, this.f52458f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f52456d == EnumC8231uM.f58382b) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new C7605lP());
        size = imageInfo.getSize();
        int i = this.f52454b;
        if (i == Integer.MIN_VALUE) {
            i = size.getWidth();
        }
        int i2 = this.f52455c;
        if (i2 == Integer.MIN_VALUE) {
            i2 = size.getHeight();
        }
        float m1213b = this.f52457e.m1213b(size.getWidth(), size.getHeight(), i, i2);
        int round = Math.round(size.getWidth() * m1213b);
        int round2 = Math.round(size.getHeight() * m1213b);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + m1213b);
        }
        imageDecoder.setTargetSize(round, round2);
        EnumC12313nr1 enumC12313nr1 = this.f52459g;
        if (enumC12313nr1 != null) {
            if (Build.VERSION.SDK_INT < 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                return;
            }
            if (enumC12313nr1 == EnumC12313nr1.f53582a) {
                colorSpace = imageInfo.getColorSpace();
                if (colorSpace != null) {
                    colorSpace2 = imageInfo.getColorSpace();
                    if (colorSpace2.isWideGamut()) {
                        named = ColorSpace.Named.DISPLAY_P3;
                        imageDecoder.setTargetColorSpace(ColorSpace.get(named));
                    }
                }
            }
            named = ColorSpace.Named.SRGB;
            imageDecoder.setTargetColorSpace(ColorSpace.get(named));
        }
    }
}
