package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;

/* renamed from: zc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8581zc implements JH1 {

    /* renamed from: a */
    public final /* synthetic */ int f61899a;

    /* renamed from: b */
    public final Object f61900b;

    public /* synthetic */ C8581zc(Object obj, int i) {
        this.f61899a = i;
        this.f61900b = obj;
    }

    /* renamed from: b */
    private final void m36330b() {
    }

    /* renamed from: c */
    private final void m36331c() {
    }

    /* renamed from: d */
    private final void m36332d() {
    }

    @Override // p000.JH1
    /* renamed from: a */
    public final Class mo1510a() {
        switch (this.f61899a) {
            case 0:
                return Drawable.class;
            case 1:
                return byte[].class;
            case 2:
                return ((File) this.f61900b).getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // p000.JH1
    public final Object get() {
        switch (this.f61899a) {
            case 0:
                return (AnimatedImageDrawable) this.f61900b;
            case 1:
                return (byte[]) this.f61900b;
            case 2:
                return (File) this.f61900b;
            default:
                return (Bitmap) this.f61900b;
        }
    }

    @Override // p000.JH1
    public final int getSize() {
        int intrinsicWidth;
        int intrinsicHeight;
        switch (this.f61899a) {
            case 0:
                intrinsicWidth = ((AnimatedImageDrawable) this.f61900b).getIntrinsicWidth();
                intrinsicHeight = ((AnimatedImageDrawable) this.f61900b).getIntrinsicHeight();
                return AbstractC10992fl2.m29626d(Bitmap.Config.ARGB_8888) * intrinsicHeight * intrinsicWidth * 2;
            case 1:
                return ((byte[]) this.f61900b).length;
            case 2:
                return 1;
            default:
                return AbstractC10992fl2.m29625c((Bitmap) this.f61900b);
        }
    }

    @Override // p000.JH1
    public final void recycle() {
        switch (this.f61899a) {
            case 0:
                ((AnimatedImageDrawable) this.f61900b).stop();
                ((AnimatedImageDrawable) this.f61900b).clearAnimationCallbacks();
                break;
        }
    }

    public C8581zc(byte[] bArr) {
        this.f61899a = 1;
        H02.m2941p(bArr, "Argument must not be null");
        this.f61900b = bArr;
    }

    public C8581zc(File file) {
        this.f61899a = 2;
        H02.m2941p(file, "Argument must not be null");
        this.f61900b = file;
    }
}
