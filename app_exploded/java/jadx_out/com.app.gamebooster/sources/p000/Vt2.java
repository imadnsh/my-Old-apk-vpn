package p000;

import android.os.CancellationSignal;
import android.view.animation.LinearInterpolator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Vt2 {
    /* renamed from: a */
    public static Integer m7774a(int i) {
        if (((i < 0 || i > 97) ? null : Integer.valueOf(i)) == null) {
            return null;
        }
        return Integer.valueOf(((i - 140) + (i - 143)) / 2);
    }

    /* renamed from: b */
    public static Integer m7775b(int i) {
        if (i < -140 || i > -44) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: d */
    public static Integer m7776d(int i) {
        if (i < -20 || i > -3) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: e */
    public static Integer m7777e(int i) {
        if (i < -113 || i > -51) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: f */
    public static Integer m7778f(int i) {
        if (i < -10 || i > 40) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: g */
    public static Integer m7779g(int i) {
        if (i < 0 || i > 15) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: h */
    public static Integer m7780h(int i) {
        if (i < 0 || i > 4) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: j */
    public static Integer m7781j(int i) {
        if (i < 0 || i > 1282) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: c */
    public abstract void mo6488c(LinearInterpolator linearInterpolator, CancellationSignal cancellationSignal, C11406iG0 c11406iG0);

    /* renamed from: i */
    public abstract void mo6489i(int i);

    /* renamed from: k */
    public abstract boolean mo6490k();

    /* renamed from: l */
    public abstract void mo6491l(boolean z);

    /* renamed from: m */
    public abstract void mo6492m(boolean z);

    /* renamed from: n */
    public abstract void mo6493n();

    /* renamed from: o */
    public abstract void mo6494o(int i);
}
