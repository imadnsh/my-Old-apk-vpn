package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* renamed from: ug0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13423ug0 implements JH1, InterfaceC9344Mv0 {

    /* renamed from: a */
    public final Drawable f58581a;

    /* renamed from: b */
    public final /* synthetic */ int f58582b;

    public C13423ug0(int i, Drawable drawable) {
        this.f58582b = i;
        H02.m2941p(drawable, "Argument must not be null");
        this.f58581a = drawable;
    }

    /* renamed from: b */
    private final void m34936b() {
    }

    @Override // p000.JH1
    /* renamed from: a */
    public final Class mo1510a() {
        switch (this.f58582b) {
            case 0:
                return C13260tg0.class;
            default:
                return this.f58581a.getClass();
        }
    }

    @Override // p000.JH1
    public final Object get() {
        Drawable drawable = this.f58581a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // p000.JH1
    public final int getSize() {
        switch (this.f58582b) {
            case 0:
                C8666Ag0 c8666Ag0 = (C8666Ag0) ((C13260tg0) this.f58581a).f57889a.f5867b;
                DZ1 dz1 = c8666Ag0.f417a;
                return (dz1.f2739j.length * 4) + dz1.f2733d.limit() + dz1.f2738i.length + c8666Ag0.f430n;
            default:
                Drawable drawable = this.f58581a;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
        }
    }

    @Override // p000.InterfaceC9344Mv0
    public void initialize() {
        switch (this.f58582b) {
            case 0:
                ((C8666Ag0) ((C13260tg0) this.f58581a).f57889a.f5867b).f428l.prepareToDraw();
                break;
            default:
                Drawable drawable = this.f58581a;
                if (!(drawable instanceof BitmapDrawable)) {
                    if (drawable instanceof C13260tg0) {
                        ((C8666Ag0) ((C13260tg0) drawable).f57889a.f5867b).f428l.prepareToDraw();
                        break;
                    }
                } else {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                    break;
                }
                break;
        }
    }

    @Override // p000.JH1
    public final void recycle() {
        C13210tK0 c13210tK0;
        C13210tK0 c13210tK02;
        C13210tK0 c13210tK03;
        switch (this.f58582b) {
            case 0:
                C13260tg0 c13260tg0 = (C13260tg0) this.f58581a;
                c13260tg0.stop();
                c13260tg0.f57892d = true;
                C8666Ag0 c8666Ag0 = (C8666Ag0) c13260tg0.f57889a.f5867b;
                ComponentCallbacks2C13368uH1 componentCallbacks2C13368uH1 = c8666Ag0.f420d;
                c8666Ag0.f419c.clear();
                Bitmap bitmap = c8666Ag0.f428l;
                if (bitmap != null) {
                    c8666Ag0.f421e.mo3905b(bitmap);
                    c8666Ag0.f428l = null;
                }
                c8666Ag0.f422f = false;
                C13912xg0 c13912xg0 = c8666Ag0.f425i;
                if (c13912xg0 != null) {
                    componentCallbacks2C13368uH1.m34870i(c13912xg0);
                    c8666Ag0.f425i = null;
                }
                C13912xg0 c13912xg02 = c8666Ag0.f427k;
                if (c13912xg02 != null) {
                    componentCallbacks2C13368uH1.m34870i(c13912xg02);
                    c8666Ag0.f427k = null;
                }
                C13912xg0 c13912xg03 = c8666Ag0.f429m;
                if (c13912xg03 != null) {
                    componentCallbacks2C13368uH1.m34870i(c13912xg03);
                    c8666Ag0.f429m = null;
                }
                DZ1 dz1 = c8666Ag0.f417a;
                C10251bA2 c10251bA2 = dz1.f2732c;
                dz1.f2741l = null;
                byte[] bArr = dz1.f2738i;
                if (bArr != null && (c13210tK03 = (C13210tK0) c10251bA2.f21692b) != null) {
                    c13210tK03.m34636k(bArr);
                }
                int[] iArr = dz1.f2739j;
                if (iArr != null && (c13210tK02 = (C13210tK0) c10251bA2.f21692b) != null) {
                    c13210tK02.m34636k(iArr);
                }
                Bitmap bitmap2 = dz1.f2742m;
                if (bitmap2 != null) {
                    ((InterfaceC0655Jo) c10251bA2.f21691a).mo3905b(bitmap2);
                }
                dz1.f2742m = null;
                dz1.f2733d = null;
                dz1.f2748s = null;
                byte[] bArr2 = dz1.f2734e;
                if (bArr2 != null && (c13210tK0 = (C13210tK0) c10251bA2.f21692b) != null) {
                    c13210tK0.m34636k(bArr2);
                }
                c8666Ag0.f426j = true;
                break;
        }
    }
}
