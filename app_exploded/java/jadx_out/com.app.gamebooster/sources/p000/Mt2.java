package p000;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Mt2 {

    /* renamed from: b */
    public static final Qt2 f9733b;

    /* renamed from: a */
    public final Qt2 f9734a;

    static {
        int i = Build.VERSION.SDK_INT;
        f9733b = (i >= 34 ? new Dt2() : i >= 31 ? new Ct2() : i >= 30 ? new Bt2() : i >= 29 ? new At2() : new C14115yt2()).mo353b().f12764a.mo3331a().f12764a.mo2805b().f12764a.mo2806c();
    }

    public Mt2(Qt2 qt2) {
        this.f9734a = qt2;
    }

    /* renamed from: a */
    public Qt2 mo3331a() {
        return this.f9734a;
    }

    /* renamed from: b */
    public Qt2 mo2805b() {
        return this.f9734a;
    }

    /* renamed from: c */
    public Qt2 mo2806c() {
        return this.f9734a;
    }

    /* renamed from: d */
    public void mo2443d(View view) {
    }

    /* renamed from: e */
    public void mo2444e(Qt2 qt2) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mt2)) {
            return false;
        }
        Mt2 mt2 = (Mt2) obj;
        return mo2449p() == mt2.mo2449p() && mo2808o() == mt2.mo2808o() && Objects.equals(mo2447l(), mt2.mo2447l()) && Objects.equals(mo2807j(), mt2.mo2807j()) && Objects.equals(mo3332f(), mt2.mo3332f());
    }

    /* renamed from: f */
    public C0706KU mo3332f() {
        return null;
    }

    /* renamed from: g */
    public C9670Sw0 mo2445g(int i) {
        return C9670Sw0.f14251e;
    }

    /* renamed from: h */
    public C9670Sw0 mo2446h(int i) {
        if ((i & 8) == 0) {
            return C9670Sw0.f14251e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo2449p()), Boolean.valueOf(mo2808o()), mo2447l(), mo2807j(), mo3332f());
    }

    /* renamed from: i */
    public C9670Sw0 mo3692i() {
        return mo2447l();
    }

    /* renamed from: j */
    public C9670Sw0 mo2807j() {
        return C9670Sw0.f14251e;
    }

    /* renamed from: k */
    public C9670Sw0 mo3693k() {
        return mo2447l();
    }

    /* renamed from: l */
    public C9670Sw0 mo2447l() {
        return C9670Sw0.f14251e;
    }

    /* renamed from: m */
    public C9670Sw0 mo3694m() {
        return mo2447l();
    }

    /* renamed from: n */
    public Qt2 mo2448n(int i, int i2, int i3, int i4) {
        return f9733b;
    }

    /* renamed from: o */
    public boolean mo2808o() {
        return false;
    }

    /* renamed from: p */
    public boolean mo2449p() {
        return false;
    }

    /* renamed from: q */
    public boolean mo2450q(int i) {
        return true;
    }

    /* renamed from: r */
    public void mo2451r(C9670Sw0[] c9670Sw0Arr) {
    }

    /* renamed from: s */
    public void mo2452s(C9670Sw0 c9670Sw0) {
    }

    /* renamed from: t */
    public void mo2453t(Qt2 qt2) {
    }

    /* renamed from: u */
    public void mo2809u(C9670Sw0 c9670Sw0) {
    }

    /* renamed from: v */
    public void mo2454v(int i) {
    }
}
