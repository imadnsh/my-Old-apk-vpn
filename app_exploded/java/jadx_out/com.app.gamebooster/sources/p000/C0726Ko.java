package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* renamed from: Ko */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0726Ko implements JH1, InterfaceC9344Mv0 {

    /* renamed from: a */
    public final /* synthetic */ int f8200a = 0;

    /* renamed from: b */
    public final Object f8201b;

    /* renamed from: c */
    public final Object f8202c;

    public C0726Ko(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap) {
        H02.m2941p(bitmap, "Bitmap must not be null");
        this.f8201b = bitmap;
        H02.m2941p(interfaceC0655Jo, "BitmapPool must not be null");
        this.f8202c = interfaceC0655Jo;
    }

    /* renamed from: b */
    public static C0726Ko m4190b(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new C0726Ko(interfaceC0655Jo, bitmap);
    }

    @Override // p000.JH1
    /* renamed from: a */
    public final Class mo1510a() {
        switch (this.f8200a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // p000.JH1
    public final Object get() {
        switch (this.f8200a) {
            case 0:
                return (Bitmap) this.f8201b;
            default:
                return new BitmapDrawable((Resources) this.f8201b, (Bitmap) ((JH1) this.f8202c).get());
        }
    }

    @Override // p000.JH1
    public final int getSize() {
        switch (this.f8200a) {
            case 0:
                return AbstractC10992fl2.m29625c((Bitmap) this.f8201b);
            default:
                return ((JH1) this.f8202c).getSize();
        }
    }

    @Override // p000.InterfaceC9344Mv0
    public final void initialize() {
        switch (this.f8200a) {
            case 0:
                ((Bitmap) this.f8201b).prepareToDraw();
                break;
            default:
                JH1 jh1 = (JH1) this.f8202c;
                if (jh1 instanceof InterfaceC9344Mv0) {
                    ((InterfaceC9344Mv0) jh1).initialize();
                    break;
                }
                break;
        }
    }

    @Override // p000.JH1
    public final void recycle() {
        switch (this.f8200a) {
            case 0:
                ((InterfaceC0655Jo) this.f8202c).mo3905b((Bitmap) this.f8201b);
                break;
            default:
                ((JH1) this.f8202c).recycle();
                break;
        }
    }

    public C0726Ko(Resources resources, JH1 jh1) {
        H02.m2941p(resources, "Argument must not be null");
        this.f8201b = resources;
        H02.m2941p(jh1, "Argument must not be null");
        this.f8202c = jh1;
    }
}
