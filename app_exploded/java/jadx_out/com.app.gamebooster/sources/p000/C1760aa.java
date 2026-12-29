package p000;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: aa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1760aa implements InterfaceC10991fl1 {

    /* renamed from: e */
    public static HandlerThread f20126e;

    /* renamed from: f */
    public static Handler f20127f;

    /* renamed from: a */
    public int f20128a;

    /* renamed from: b */
    public Object f20129b;

    /* renamed from: c */
    public Object f20130c;

    /* renamed from: d */
    public Object f20131d;

    public C1760aa(Paint paint) {
        this.f20129b = paint;
        this.f20128a = 3;
    }

    /* renamed from: a */
    public static void m9287a(SparseIntArray sparseIntArray, long j) {
        if (sparseIntArray != null) {
            int i = (int) ((500000 + j) / C1848C.MICROS_PER_SECOND);
            if (j >= 0) {
                sparseIntArray.put(i, sparseIntArray.get(i) + 1);
            }
        }
    }

    /* renamed from: b */
    public int m9288b() {
        int i = this.f20128a;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    /* renamed from: c */
    public int m9289c() {
        Paint.Cap strokeCap = ((Paint) this.f20129b).getStrokeCap();
        int i = strokeCap == null ? -1 : AbstractC1961ba.f21857a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: d */
    public int m9290d() {
        Paint.Join strokeJoin = ((Paint) this.f20129b).getStrokeJoin();
        int i = strokeJoin == null ? -1 : AbstractC1961ba.f21858b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: e */
    public void m9291e(float f) {
        ((Paint) this.f20129b).setAlpha((int) Math.rint(f * 255.0f));
    }

    /* renamed from: f */
    public void m9292f(int i) {
        if (this.f20128a == i) {
            return;
        }
        this.f20128a = i;
        Paint paint = (Paint) this.f20129b;
        if (Build.VERSION.SDK_INT >= 29) {
            paint.setBlendMode(AbstractC13426uh0.m34955T(i));
        } else {
            paint.setXfermode(new PorterDuffXfermode(AbstractC13426uh0.m34956U(i)));
        }
    }

    /* renamed from: g */
    public void m9293g(long j) {
        ((Paint) this.f20129b).setColor(AbstractC14007yB2.m36023a0(j));
    }

    /* renamed from: h */
    public void m9294h(AbstractC0262Dz abstractC0262Dz) {
        this.f20131d = abstractC0262Dz;
        ((Paint) this.f20129b).setColorFilter(abstractC0262Dz != null ? abstractC0262Dz.f3046a : null);
    }

    /* renamed from: i */
    public void m9295i(int i) {
        ((Paint) this.f20129b).setFilterBitmap(!(i == 0));
    }

    /* renamed from: j */
    public void m9296j(Shader shader) {
        this.f20130c = shader;
        ((Paint) this.f20129b).setShader(shader);
    }

    /* renamed from: k */
    public void m9297k(int i) {
        ((Paint) this.f20129b).setStrokeCap(i == 2 ? Paint.Cap.SQUARE : i == 1 ? Paint.Cap.ROUND : i == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    /* renamed from: l */
    public void m9298l(int i) {
        ((Paint) this.f20129b).setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 2 ? Paint.Join.BEVEL : i == 1 ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    /* renamed from: m */
    public void m9299m(float f) {
        ((Paint) this.f20129b).setStrokeWidth(f);
    }

    /* renamed from: n */
    public void m9300n(int i) {
        ((Paint) this.f20129b).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public C1760aa(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.f20129b = str;
        this.f20128a = i2;
        if (arrayList == null) {
            unmodifiableList = Collections.EMPTY_LIST;
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f20130c = unmodifiableList;
        this.f20131d = bArr;
    }

    public C1760aa(int i, EnumC6392cr enumC6392cr, InterfaceC0481HG interfaceC0481HG, InterfaceC13999y90 interfaceC13999y90) {
        this.f20129b = interfaceC13999y90;
        this.f20128a = i;
        this.f20130c = enumC6392cr;
        this.f20131d = interfaceC0481HG;
    }
}
