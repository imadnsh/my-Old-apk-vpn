package p000;

/* renamed from: jm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7491jm {

    /* renamed from: a */
    public boolean f50357a = false;

    /* renamed from: a */
    public static boolean m31763a(int i) {
        return (i & 1) == 1;
    }

    /* renamed from: b */
    public static boolean m31764b(int i) {
        return !m31763a(i);
    }

    /* renamed from: l */
    public static boolean m31765l(int i, int i2) {
        return (i & i2) == i2;
    }

    /* renamed from: c */
    public final synchronized void m31766c() {
        if (this.f50357a) {
            return;
        }
        this.f50357a = true;
        try {
            mo1861d();
        } catch (Exception e) {
            m31770k(e);
        }
    }

    /* renamed from: d */
    public abstract void mo1861d();

    /* renamed from: e */
    public final synchronized void m31767e(Throwable th) {
        if (this.f50357a) {
            return;
        }
        this.f50357a = true;
        try {
            mo223f(th);
        } catch (Exception e) {
            m31770k(e);
        }
    }

    /* renamed from: f */
    public abstract void mo223f(Throwable th);

    /* renamed from: g */
    public final synchronized void m31768g(int i, Object obj) {
        if (this.f50357a) {
            return;
        }
        this.f50357a = m31763a(i);
        try {
            mo224h(i, obj);
        } catch (Exception e) {
            m31770k(e);
        }
    }

    /* renamed from: h */
    public abstract void mo224h(int i, Object obj);

    /* renamed from: i */
    public final synchronized void m31769i(float f) {
        if (this.f50357a) {
            return;
        }
        try {
            mo1862j(f);
        } catch (Exception e) {
            m31770k(e);
        }
    }

    /* renamed from: j */
    public abstract void mo1862j(float f);

    /* renamed from: k */
    public final void m31770k(Exception exc) {
        Class<?> cls = getClass();
        if (AbstractC13498v50.f58836a.m7861m(6)) {
            W81.m7859o(cls.getSimpleName(), 6, "unhandled exception", exc);
        }
    }
}
