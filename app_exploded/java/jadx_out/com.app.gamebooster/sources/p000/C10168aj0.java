package p000;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: aj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10168aj0 {

    /* renamed from: f */
    public static final byte[] f20287f = {0, 0, 1};

    /* renamed from: b */
    public boolean f20289b;

    /* renamed from: e */
    public Object f20292e;

    /* renamed from: a */
    public int f20288a = -1;

    /* renamed from: c */
    public int f20290c = -1;

    /* renamed from: d */
    public int f20291d = -1;

    /* renamed from: a */
    public void m9349a(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int i = this.f20288a;
        if (i != -1) {
            drawable.setAlpha(i);
        }
        if (this.f20289b) {
            drawable.setColorFilter((ColorFilter) this.f20292e);
        }
        int i2 = this.f20290c;
        if (i2 != -1) {
            drawable.setDither(i2 != 0);
        }
        int i3 = this.f20291d;
        if (i3 != -1) {
            drawable.setFilterBitmap(i3 != 0);
        }
    }

    /* renamed from: b */
    public void m9350b(int i, byte[] bArr, int i2) {
        if (this.f20289b) {
            int i3 = i2 - i;
            byte[] bArr2 = (byte[]) this.f20292e;
            int length = bArr2.length;
            int i4 = this.f20290c + i3;
            if (length < i4) {
                this.f20292e = Arrays.copyOf(bArr2, i4 * 2);
            }
            System.arraycopy(bArr, i, (byte[]) this.f20292e, this.f20290c, i3);
            this.f20290c += i3;
        }
    }
}
