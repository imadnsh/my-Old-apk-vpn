package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import java.util.ArrayList;

/* renamed from: Ag0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8666Ag0 {

    /* renamed from: a */
    public final DZ1 f417a;

    /* renamed from: b */
    public final Handler f418b;

    /* renamed from: c */
    public final ArrayList f419c;

    /* renamed from: d */
    public final ComponentCallbacks2C13368uH1 f420d;

    /* renamed from: e */
    public final InterfaceC0655Jo f421e;

    /* renamed from: f */
    public boolean f422f;

    /* renamed from: g */
    public boolean f423g;

    /* renamed from: h */
    public C12224nH1 f424h;

    /* renamed from: i */
    public C13912xg0 f425i;

    /* renamed from: j */
    public boolean f426j;

    /* renamed from: k */
    public C13912xg0 f427k;

    /* renamed from: l */
    public Bitmap f428l;

    /* renamed from: m */
    public C13912xg0 f429m;

    /* renamed from: n */
    public int f430n;

    /* renamed from: o */
    public int f431o;

    /* renamed from: p */
    public int f432p;

    public C8666Ag0(ComponentCallbacks2C2920a componentCallbacks2C2920a, DZ1 dz1, int i, int i2, Bitmap bitmap) {
        InterfaceC0655Jo interfaceC0655Jo = componentCallbacks2C2920a.f26585a;
        C13589vh0 c13589vh0 = componentCallbacks2C2920a.f26587c;
        ComponentCallbacks2C13368uH1 m16010c = ComponentCallbacks2C2920a.m16010c(c13589vh0.getBaseContext());
        ComponentCallbacks2C13368uH1 m16010c2 = ComponentCallbacks2C2920a.m16010c(c13589vh0.getBaseContext());
        m16010c2.getClass();
        C12224nH1 mo3889a = new C12224nH1(m16010c2.f58336a, m16010c2, Bitmap.class, m16010c2.f58337b).mo3889a(ComponentCallbacks2C13368uH1.f58335k).mo3889a(((C13857xH1) ((C13857xH1) ((C13857xH1) new C13857xH1().m3892d(C7741nU.f53226b)).m3903p()).m3900m()).m3895h(i, i2));
        this.f419c = new ArrayList();
        this.f420d = m16010c;
        Handler handler = new Handler(Looper.getMainLooper(), new C14236zg0(this, 0));
        this.f421e = interfaceC0655Jo;
        this.f418b = handler;
        this.f424h = mo3889a;
        this.f417a = dz1;
        m266c(Wi2.f17152b, bitmap);
    }

    /* renamed from: a */
    public final void m264a() {
        int i;
        if (!this.f422f || this.f423g) {
            return;
        }
        C13912xg0 c13912xg0 = this.f429m;
        if (c13912xg0 != null) {
            this.f429m = null;
            m265b(c13912xg0);
            return;
        }
        this.f423g = true;
        DZ1 dz1 = this.f417a;
        int i2 = dz1.f2741l.f1200c;
        long uptimeMillis = SystemClock.uptimeMillis() + ((i2 <= 0 || (i = dz1.f2740k) < 0) ? 0 : (i < 0 || i >= i2) ? -1 : ((C13749wg0) r2.f1202e.get(i)).f59873i);
        int i3 = (dz1.f2740k + 1) % dz1.f2741l.f1200c;
        dz1.f2740k = i3;
        this.f427k = new C13912xg0(this.f418b, i3, uptimeMillis);
        C12224nH1 m32674w = this.f424h.mo3889a((C13857xH1) new C13857xH1().m3899l(new C9685Tc1(Double.valueOf(Math.random())))).m32674w(dz1);
        m32674w.m32672u(this.f427k, m32674w);
    }

    /* renamed from: b */
    public final void m265b(C13912xg0 c13912xg0) {
        this.f423g = false;
        boolean z = this.f426j;
        Handler handler = this.f418b;
        if (z) {
            handler.obtainMessage(2, c13912xg0).sendToTarget();
            return;
        }
        if (!this.f422f) {
            this.f429m = c13912xg0;
            return;
        }
        if (c13912xg0.f60517g != null) {
            Bitmap bitmap = this.f428l;
            if (bitmap != null) {
                this.f421e.mo3905b(bitmap);
                this.f428l = null;
            }
            C13912xg0 c13912xg02 = this.f425i;
            this.f425i = c13912xg0;
            ArrayList arrayList = this.f419c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C13260tg0 c13260tg0 = (C13260tg0) ((InterfaceC14074yg0) arrayList.get(size));
                Object callback = c13260tg0.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    c13260tg0.stop();
                    c13260tg0.invalidateSelf();
                } else {
                    c13260tg0.invalidateSelf();
                    C13912xg0 c13912xg03 = ((C8666Ag0) c13260tg0.f57889a.f5867b).f425i;
                    if ((c13912xg03 != null ? c13912xg03.f60515e : -1) == r5.f417a.f2741l.f1200c - 1) {
                        c13260tg0.f57894f++;
                    }
                    int i = c13260tg0.f57895g;
                    if (i != -1 && c13260tg0.f57894f >= i) {
                        c13260tg0.stop();
                    }
                }
            }
            if (c13912xg02 != null) {
                handler.obtainMessage(2, c13912xg02).sendToTarget();
            }
        }
        m264a();
    }

    /* renamed from: c */
    public final void m266c(Id2 id2, Bitmap bitmap) {
        H02.m2941p(id2, "Argument must not be null");
        H02.m2941p(bitmap, "Argument must not be null");
        this.f428l = bitmap;
        this.f424h = this.f424h.mo3889a(new C13857xH1().m3901n(id2, true));
        this.f430n = AbstractC10992fl2.m29625c(bitmap);
        this.f431o = bitmap.getWidth();
        this.f432p = bitmap.getHeight();
    }
}
