package p000;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IU0 extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: S */
    public static final List f6379S = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");

    /* renamed from: T */
    public static final ThreadPoolExecutor f6380T = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new RU0());

    /* renamed from: A */
    public Bitmap f6381A;

    /* renamed from: B */
    public Canvas f6382B;

    /* renamed from: C */
    public Rect f6383C;

    /* renamed from: D */
    public RectF f6384D;

    /* renamed from: E */
    public CI0 f6385E;

    /* renamed from: F */
    public Rect f6386F;

    /* renamed from: G */
    public Rect f6387G;

    /* renamed from: H */
    public RectF f6388H;

    /* renamed from: I */
    public RectF f6389I;

    /* renamed from: J */
    public Matrix f6390J;

    /* renamed from: K */
    public final float[] f6391K;

    /* renamed from: L */
    public Matrix f6392L;

    /* renamed from: M */
    public boolean f6393M;

    /* renamed from: N */
    public EnumC0916Ni f6394N;

    /* renamed from: O */
    public final Semaphore f6395O;

    /* renamed from: P */
    public final RunnableC1027PP f6396P;

    /* renamed from: Q */
    public float f6397Q;

    /* renamed from: R */
    public int f6398R;

    /* renamed from: a */
    public C13393uU0 f6399a;

    /* renamed from: b */
    public final SU0 f6400b;

    /* renamed from: c */
    public final boolean f6401c;

    /* renamed from: d */
    public boolean f6402d;

    /* renamed from: e */
    public boolean f6403e;

    /* renamed from: f */
    public final ArrayList f6404f;

    /* renamed from: g */
    public C0495HS f6405g;

    /* renamed from: h */
    public String f6406h;

    /* renamed from: i */
    public Xx2 f6407i;

    /* renamed from: j */
    public Map f6408j;

    /* renamed from: k */
    public String f6409k;

    /* renamed from: l */
    public AbstractC8763Cb0 f6410l;

    /* renamed from: m */
    public C13832x72 f6411m;

    /* renamed from: n */
    public final K71 f6412n;

    /* renamed from: o */
    public boolean f6413o;

    /* renamed from: p */
    public boolean f6414p;

    /* renamed from: q */
    public C0819MC f6415q;

    /* renamed from: r */
    public int f6416r;

    /* renamed from: s */
    public boolean f6417s;

    /* renamed from: t */
    public boolean f6418t;

    /* renamed from: u */
    public boolean f6419u;

    /* renamed from: v */
    public boolean f6420v;

    /* renamed from: w */
    public boolean f6421w;

    /* renamed from: x */
    public OG1 f6422x;

    /* renamed from: y */
    public boolean f6423y;

    /* renamed from: z */
    public final Matrix f6424z;

    public IU0() {
        SU0 su0 = new SU0();
        this.f6400b = su0;
        this.f6401c = true;
        this.f6402d = false;
        this.f6403e = false;
        this.f6398R = 1;
        this.f6404f = new ArrayList();
        this.f6412n = new K71(20);
        this.f6413o = false;
        this.f6414p = true;
        this.f6416r = 255;
        this.f6421w = false;
        this.f6422x = OG1.f10782a;
        this.f6423y = false;
        this.f6424z = new Matrix();
        this.f6391K = new float[9];
        this.f6393M = false;
        C1551XP c1551xp = new C1551XP(this, 3);
        this.f6395O = new Semaphore(1);
        this.f6396P = new RunnableC1027PP(this, 28);
        this.f6397Q = -3.4028235E38f;
        su0.addUpdateListener(c1551xp);
    }

    /* renamed from: f */
    public static void m3557f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* renamed from: k */
    public static boolean m3558k(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    /* renamed from: a */
    public final void m3559a(final XF0 xf0, final Object obj, final C9076Hw0 c9076Hw0) {
        C0819MC c0819mc = this.f6415q;
        if (c0819mc == null) {
            this.f6404f.add(new HU0() { // from class: EU0
                @Override // p000.HU0
                public final void run() {
                    IU0.this.m3559a(xf0, obj, c9076Hw0);
                }
            });
            return;
        }
        boolean z = true;
        if (xf0 == XF0.f17536c) {
            c0819mc.mo665g(c9076Hw0, obj);
        } else {
            YF0 yf0 = xf0.f17538b;
            if (yf0 != null) {
                yf0.mo665g(c9076Hw0, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f6415q.mo2628c(xf0, 0, arrayList, new XF0(new String[0]));
                for (int i = 0; i < arrayList.size(); i++) {
                    ((XF0) arrayList.get(i)).f17538b.mo665g(c9076Hw0, obj);
                }
                z = true ^ arrayList.isEmpty();
            }
        }
        if (z) {
            invalidateSelf();
            if (obj == NU0.f10154C) {
                m3579w(this.f6400b.m6727a());
            }
        }
    }

    /* renamed from: b */
    public final boolean m3560b(Context context) {
        if (this.f6402d) {
            return true;
        }
        if (!this.f6401c) {
            return false;
        }
        if (context == null) {
            return true;
        }
        Matrix matrix = AbstractC11644jl2.f50351a;
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: c */
    public final void m3561c() {
        C13393uU0 c13393uU0 = this.f6399a;
        if (c13393uU0 == null) {
            return;
        }
        C9568Qz0 c9568Qz0 = LI0.f8607a;
        Rect rect = c13393uU0.f58476k;
        List list = Collections.EMPTY_LIST;
        C0819MC c0819mc = new C0819MC(this, new KI0(list, c13393uU0, "__container", -1L, 1, -1L, null, list, new C1302Tb(), 0, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.width(), rect.height(), null, null, list, 1, null, false, null, null, 1), c13393uU0.f58475j, c13393uU0);
        this.f6415q = c0819mc;
        if (this.f6418t) {
            c0819mc.mo4677q(true);
        }
        this.f6415q.f9224L = this.f6414p;
    }

    /* renamed from: d */
    public final void m3562d() {
        SU0 su0 = this.f6400b;
        if (su0.f13922m) {
            su0.cancel();
            if (!isVisible()) {
                this.f6398R = 1;
            }
        }
        this.f6399a = null;
        this.f6415q = null;
        this.f6405g = null;
        this.f6397Q = -3.4028235E38f;
        su0.f13921l = null;
        su0.f13919j = -2.14748365E9f;
        su0.f13920k = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C13393uU0 c13393uU0;
        C0819MC c0819mc = this.f6415q;
        if (c0819mc == null) {
            return;
        }
        EnumC0916Ni enumC0916Ni = this.f6394N;
        if (enumC0916Ni == null) {
            enumC0916Ni = EnumC0916Ni.f10390a;
        }
        boolean z = enumC0916Ni == EnumC0916Ni.f10391b;
        RunnableC1027PP runnableC1027PP = this.f6396P;
        ThreadPoolExecutor threadPoolExecutor = f6380T;
        Semaphore semaphore = this.f6395O;
        SU0 su0 = this.f6400b;
        if (z) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                if (!z) {
                    return;
                }
                semaphore.release();
                if (c0819mc.f9223K == su0.m6727a()) {
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    semaphore.release();
                    if (c0819mc.f9223K != su0.m6727a()) {
                        threadPoolExecutor.execute(runnableC1027PP);
                    }
                }
                throw th;
            }
        }
        if (z && (c13393uU0 = this.f6399a) != null) {
            float f = this.f6397Q;
            float m6727a = su0.m6727a();
            this.f6397Q = m6727a;
            if (Math.abs(m6727a - f) * c13393uU0.m34908b() >= 50.0f) {
                m3579w(su0.m6727a());
            }
        }
        if (this.f6403e) {
            try {
                if (this.f6423y) {
                    m3570n(canvas, c0819mc);
                } else {
                    m3564g(canvas);
                }
            } catch (Throwable unused2) {
                AS0.f222a.getClass();
            }
        } else if (this.f6423y) {
            m3570n(canvas, c0819mc);
        } else {
            m3564g(canvas);
        }
        this.f6393M = false;
        if (z) {
            semaphore.release();
            if (c0819mc.f9223K == su0.m6727a()) {
                return;
            }
            threadPoolExecutor.execute(runnableC1027PP);
        }
    }

    /* renamed from: e */
    public final void m3563e() {
        C13393uU0 c13393uU0 = this.f6399a;
        if (c13393uU0 == null) {
            return;
        }
        OG1 og1 = this.f6422x;
        int i = Build.VERSION.SDK_INT;
        boolean z = c13393uU0.f58480o;
        int i2 = c13393uU0.f58481p;
        int ordinal = og1.ordinal();
        boolean z2 = false;
        if (ordinal != 1 && (ordinal == 2 || ((z && i < 28) || i2 > 4))) {
            z2 = true;
        }
        this.f6423y = z2;
    }

    /* renamed from: g */
    public final void m3564g(Canvas canvas) {
        C0819MC c0819mc = this.f6415q;
        C13393uU0 c13393uU0 = this.f6399a;
        if (c0819mc == null || c13393uU0 == null) {
            return;
        }
        Matrix matrix = this.f6424z;
        matrix.reset();
        if (!getBounds().isEmpty()) {
            matrix.preTranslate(r3.left, r3.top);
            matrix.preScale(r3.width() / c13393uU0.f58476k.width(), r3.height() / c13393uU0.f58476k.height());
        }
        c0819mc.mo2476h(canvas, matrix, this.f6416r, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f6416r;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        C13393uU0 c13393uU0 = this.f6399a;
        if (c13393uU0 == null) {
            return -1;
        }
        return c13393uU0.f58476k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        C13393uU0 c13393uU0 = this.f6399a;
        if (c13393uU0 == null) {
            return -1;
        }
        return c13393uU0.f58476k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public final Context m3565h() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* renamed from: i */
    public final Xx2 m3566i() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f6407i == null) {
            Drawable.Callback callback = getCallback();
            AbstractC8763Cb0 abstractC8763Cb0 = this.f6410l;
            Xx2 xx2 = new Xx2();
            xx2.f18148a = new C9076Hw0(24, false);
            xx2.f18149b = new HashMap();
            xx2.f18150c = new HashMap();
            xx2.f18153f = ".ttf";
            xx2.f18152e = abstractC8763Cb0;
            if (callback instanceof View) {
                xx2.f18151d = ((View) callback).getContext().getAssets();
            } else {
                AS0.m177b("LottieDrawable must be inside of a view for images to work.");
                xx2.f18151d = null;
            }
            this.f6407i = xx2;
            String str = this.f6409k;
            if (str != null) {
                xx2.f18153f = str;
            }
        }
        return this.f6407i;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.f6393M) {
            return;
        }
        this.f6393M = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return m3567j();
    }

    /* renamed from: j */
    public final boolean m3567j() {
        SU0 su0 = this.f6400b;
        if (su0 == null) {
            return false;
        }
        return su0.f13922m;
    }

    /* renamed from: l */
    public final void m3568l() {
        this.f6404f.clear();
        SU0 su0 = this.f6400b;
        su0.m6733g(true);
        Iterator it = su0.f13912c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(su0);
        }
        if (isVisible()) {
            return;
        }
        this.f6398R = 1;
    }

    /* renamed from: m */
    public final void m3569m() {
        if (this.f6415q == null) {
            this.f6404f.add(new GU0(this, 1));
            return;
        }
        m3563e();
        boolean m3560b = m3560b(m3565h());
        SU0 su0 = this.f6400b;
        if (m3560b || su0.getRepeatCount() == 0) {
            if (isVisible()) {
                su0.f13922m = true;
                boolean m6730d = su0.m6730d();
                Iterator it = su0.f13911b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(su0, m6730d);
                }
                su0.m6734h((int) (su0.m6730d() ? su0.m6728b() : su0.m6729c()));
                su0.f13915f = 0L;
                su0.f13918i = 0;
                if (su0.f13922m) {
                    su0.m6733g(false);
                    Choreographer.getInstance().postFrameCallback(su0);
                }
                this.f6398R = 1;
            } else {
                this.f6398R = 2;
            }
        }
        if (m3560b(m3565h())) {
            return;
        }
        Iterator it2 = f6379S.iterator();
        C11275hW0 c11275hW0 = null;
        while (it2.hasNext()) {
            c11275hW0 = this.f6399a.m34910d((String) it2.next());
            if (c11275hW0 != null) {
                break;
            }
        }
        if (c11275hW0 != null) {
            m3572p((int) c11275hW0.f46329b);
        } else {
            m3572p((int) (su0.f13913d < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? su0.m6729c() : su0.m6728b()));
        }
        su0.m6733g(true);
        su0.m6731e(su0.m6730d());
        if (isVisible()) {
            return;
        }
        this.f6398R = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012a  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3570n(android.graphics.Canvas r12, p000.C0819MC r13) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.IU0.m3570n(android.graphics.Canvas, MC):void");
    }

    /* renamed from: o */
    public final void m3571o() {
        if (this.f6415q == null) {
            this.f6404f.add(new GU0(this, 0));
            return;
        }
        m3563e();
        boolean m3560b = m3560b(m3565h());
        SU0 su0 = this.f6400b;
        if (m3560b || su0.getRepeatCount() == 0) {
            if (isVisible()) {
                su0.f13922m = true;
                su0.m6733g(false);
                Choreographer.getInstance().postFrameCallback(su0);
                su0.f13915f = 0L;
                if (su0.m6730d() && su0.f13917h == su0.m6729c()) {
                    su0.m6734h(su0.m6728b());
                } else if (!su0.m6730d() && su0.f13917h == su0.m6728b()) {
                    su0.m6734h(su0.m6729c());
                }
                Iterator it = su0.f13912c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(su0);
                }
                this.f6398R = 1;
            } else {
                this.f6398R = 3;
            }
        }
        if (m3560b(m3565h())) {
            return;
        }
        m3572p((int) (su0.f13913d < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? su0.m6729c() : su0.m6728b()));
        su0.m6733g(true);
        su0.m6731e(su0.m6730d());
        if (isVisible()) {
            return;
        }
        this.f6398R = 1;
    }

    /* renamed from: p */
    public final void m3572p(int i) {
        if (this.f6399a != null) {
            this.f6400b.m6734h(i);
        } else {
            this.f6404f.add(new DU0(this, i, 2));
        }
    }

    /* renamed from: q */
    public final void m3573q(int i) {
        if (this.f6399a == null) {
            this.f6404f.add(new DU0(this, i, 0));
        } else {
            SU0 su0 = this.f6400b;
            su0.m6735i(su0.f13919j, i + 0.99f);
        }
    }

    /* renamed from: r */
    public final void m3574r(String str) {
        C13393uU0 c13393uU0 = this.f6399a;
        if (c13393uU0 == null) {
            this.f6404f.add(new BU0(this, str, 1));
        } else {
            C11275hW0 m34910d = c13393uU0.m34910d(str);
            if (m34910d == null) {
                throw new IllegalArgumentException(AbstractC8323vk.m35203n("Cannot find marker with name ", str, "."));
            }
            m3573q((int) (m34910d.f46329b + m34910d.f46330c));
        }
    }

    /* renamed from: s */
    public final void m3575s(final int i, final int i2) {
        if (this.f6399a == null) {
            this.f6404f.add(new HU0() { // from class: CU0
                @Override // p000.HU0
                public final void run() {
                    IU0.this.m3575s(i, i2);
                }
            });
        } else {
            this.f6400b.m6735i(i, i2 + 0.99f);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f6416r = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        AS0.m177b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean isVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            int i = this.f6398R;
            if (i == 2) {
                m3569m();
                return visible;
            }
            if (i == 3) {
                m3571o();
                return visible;
            }
        } else {
            if (this.f6400b.f13922m) {
                m3568l();
                this.f6398R = 3;
                return visible;
            }
            if (isVisible) {
                this.f6398R = 1;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m3569m();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f6404f.clear();
        SU0 su0 = this.f6400b;
        su0.m6733g(true);
        su0.m6731e(su0.m6730d());
        if (isVisible()) {
            return;
        }
        this.f6398R = 1;
    }

    /* renamed from: t */
    public final void m3576t(String str) {
        C13393uU0 c13393uU0 = this.f6399a;
        if (c13393uU0 == null) {
            this.f6404f.add(new BU0(this, str, 0));
            return;
        }
        C11275hW0 m34910d = c13393uU0.m34910d(str);
        if (m34910d == null) {
            throw new IllegalArgumentException(AbstractC8323vk.m35203n("Cannot find marker with name ", str, "."));
        }
        int i = (int) m34910d.f46329b;
        m3575s(i, ((int) m34910d.f46330c) + i);
    }

    /* renamed from: u */
    public final void m3577u(int i) {
        if (this.f6399a == null) {
            this.f6404f.add(new DU0(this, i, 1));
        } else {
            this.f6400b.m6735i(i, (int) r0.f13920k);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* renamed from: v */
    public final void m3578v(String str) {
        C13393uU0 c13393uU0 = this.f6399a;
        if (c13393uU0 == null) {
            this.f6404f.add(new BU0(this, str, 2));
        } else {
            C11275hW0 m34910d = c13393uU0.m34910d(str);
            if (m34910d == null) {
                throw new IllegalArgumentException(AbstractC8323vk.m35203n("Cannot find marker with name ", str, "."));
            }
            m3577u((int) m34910d.f46329b);
        }
    }

    /* renamed from: w */
    public final void m3579w(float f) {
        C13393uU0 c13393uU0 = this.f6399a;
        if (c13393uU0 == null) {
            this.f6404f.add(new FU0(this, f, 2));
        } else {
            this.f6400b.m6734h(AbstractC14135z01.m36263f(c13393uU0.f58477l, c13393uU0.f58478m, f));
        }
    }
}
