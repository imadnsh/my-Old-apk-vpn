package p000;

import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.safedk.android.internal.C5651d;
import java.util.Arrays;

/* renamed from: Zf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10014Zf0 implements InterfaceC1958bX {

    /* renamed from: a */
    public final ColorDrawable f19471a;

    /* renamed from: b */
    public final Resources f19472b;

    /* renamed from: c */
    public C10273bK1 f19473c;

    /* renamed from: d */
    public final C14023yJ1 f19474d;

    /* renamed from: e */
    public final K50 f19475e;

    /* renamed from: f */
    public final C8874Ec0 f19476f;

    public C10014Zf0(C10159ag0 c10159ag0) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f19471a = colorDrawable;
        AbstractC12602pe0.m33331F();
        this.f19472b = c10159ag0.f20226a;
        this.f19473c = c10159ag0.f20232g;
        C8874Ec0 c8874Ec0 = new C8874Ec0(colorDrawable);
        this.f19476f = c8874Ec0;
        Drawable[] drawableArr = new Drawable[7];
        drawableArr[0] = m9025a(null);
        drawableArr[1] = m9025a(c10159ag0.f20227b);
        UL1 ul1 = c10159ag0.f20231f;
        c8874Ec0.setColorFilter(null);
        drawableArr[2] = Nv2.m5066e(c8874Ec0, ul1);
        drawableArr[3] = m9025a(c10159ag0.f20230e);
        drawableArr[4] = m9025a(c10159ag0.f20228c);
        drawableArr[5] = m9025a(c10159ag0.f20229d);
        K50 k50 = new K50(drawableArr);
        this.f19475e = k50;
        k50.f7619l = C5651d.f40912a;
        if (k50.f7618k == 1) {
            k50.f7618k = 0;
        }
        C14023yJ1 c14023yJ1 = new C14023yJ1(Nv2.m5065d(k50, this.f19473c));
        c14023yJ1.f61023d = null;
        this.f19474d = c14023yJ1;
        c14023yJ1.mutate();
        m9031g();
        AbstractC12602pe0.m33331F();
    }

    /* renamed from: a */
    public final Drawable m9025a(WL1 wl1) {
        return Nv2.m5066e(Nv2.m5064c(null, this.f19473c, this.f19472b), wl1);
    }

    /* renamed from: b */
    public final void m9026b(int i) {
        if (i >= 0) {
            K50 k50 = this.f19475e;
            k50.f7618k = 0;
            k50.f7624q[i] = true;
            k50.invalidateSelf();
        }
    }

    /* renamed from: c */
    public final void m9027c() {
        m9028d(1);
        m9028d(2);
        m9028d(3);
        m9028d(4);
        m9028d(5);
    }

    /* renamed from: d */
    public final void m9028d(int i) {
        if (i >= 0) {
            K50 k50 = this.f19475e;
            k50.f7618k = 0;
            k50.f7624q[i] = false;
            k50.invalidateSelf();
        }
    }

    /* renamed from: e */
    public final InterfaceC1035PW m9029e(int i) {
        K50 k50 = this.f19475e;
        InterfaceC1035PW[] interfaceC1035PWArr = k50.f7611d;
        if (!(i >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i < interfaceC1035PWArr.length)) {
            throw new IllegalArgumentException();
        }
        if (interfaceC1035PWArr[i] == null) {
            interfaceC1035PWArr[i] = new C1245Sh(k50, i);
        }
        InterfaceC1035PW interfaceC1035PW = interfaceC1035PWArr[i];
        interfaceC1035PW.mo1919q();
        return interfaceC1035PW.mo1919q() instanceof TL1 ? (TL1) interfaceC1035PW.mo1919q() : interfaceC1035PW;
    }

    /* renamed from: f */
    public final TL1 m9030f(int i) {
        InterfaceC1035PW m9029e = m9029e(i);
        if (m9029e instanceof TL1) {
            return (TL1) m9029e;
        }
        Drawable m5066e = Nv2.m5066e(m9029e.mo1918e(Nv2.f10541a), UL1.f15351m);
        m9029e.mo1918e(m5066e);
        AbstractC8978Ga2.m2708n(m5066e, "Parent has no child drawable!");
        return (TL1) m5066e;
    }

    /* renamed from: g */
    public final void m9031g() {
        K50 k50 = this.f19475e;
        if (k50 != null) {
            k50.f7625r++;
            k50.f7618k = 0;
            Arrays.fill(k50.f7624q, true);
            k50.invalidateSelf();
            m9027c();
            m9026b(1);
            k50.m3960c();
            k50.m3959a();
        }
    }

    /* renamed from: h */
    public final void m9032h(Drawable drawable, float f, boolean z) {
        Drawable m5064c = Nv2.m5064c(drawable, this.f19473c, this.f19472b);
        m5064c.mutate();
        this.f19476f.mo1921u(m5064c);
        K50 k50 = this.f19475e;
        k50.f7625r++;
        m9027c();
        m9026b(2);
        m9033i(f);
        if (z) {
            k50.m3960c();
        }
        k50.m3959a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m9033i(float f) {
        Drawable m3961d = this.f19475e.m3961d(3);
        if (m3961d == 0) {
            return;
        }
        if (f >= 0.999f) {
            if (m3961d instanceof Animatable) {
                ((Animatable) m3961d).stop();
            }
            m9028d(3);
        } else {
            if (m3961d instanceof Animatable) {
                ((Animatable) m3961d).start();
            }
            m9026b(3);
        }
        m3961d.setLevel(Math.round(f * 10000.0f));
    }
}
