package p000;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* renamed from: of */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class LayoutInflaterFactory2C7823of extends AbstractC1966bf implements InterfaceC12259nZ0, LayoutInflater.Factory2 {

    /* renamed from: i0 */
    public static final C10456cU1 f54126i0 = new C10456cU1(0);

    /* renamed from: j0 */
    public static final int[] f54127j0 = {R.attr.windowBackground};

    /* renamed from: k0 */
    public static final boolean f54128k0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A */
    public boolean f54129A;

    /* renamed from: B */
    public ViewGroup f54130B;

    /* renamed from: C */
    public TextView f54131C;

    /* renamed from: D */
    public View f54132D;

    /* renamed from: E */
    public boolean f54133E;

    /* renamed from: F */
    public boolean f54134F;

    /* renamed from: G */
    public boolean f54135G;

    /* renamed from: H */
    public boolean f54136H;

    /* renamed from: I */
    public boolean f54137I;

    /* renamed from: J */
    public boolean f54138J;

    /* renamed from: K */
    public boolean f54139K;

    /* renamed from: L */
    public boolean f54140L;

    /* renamed from: M */
    public C7752nf[] f54141M;

    /* renamed from: N */
    public C7752nf f54142N;

    /* renamed from: O */
    public boolean f54143O;

    /* renamed from: P */
    public boolean f54144P;

    /* renamed from: Q */
    public boolean f54145Q;

    /* renamed from: R */
    public boolean f54146R;

    /* renamed from: S */
    public Configuration f54147S;

    /* renamed from: T */
    public final int f54148T;

    /* renamed from: U */
    public int f54149U;

    /* renamed from: V */
    public int f54150V;

    /* renamed from: W */
    public boolean f54151W;

    /* renamed from: X */
    public C7549kf f54152X;

    /* renamed from: Y */
    public C7549kf f54153Y;

    /* renamed from: Z */
    public boolean f54154Z;

    /* renamed from: a0 */
    public int f54155a0;

    /* renamed from: c0 */
    public boolean f54157c0;

    /* renamed from: d0 */
    public Rect f54158d0;

    /* renamed from: e0 */
    public Rect f54159e0;

    /* renamed from: f0 */
    public C6579fg f54160f0;

    /* renamed from: g0 */
    public OnBackInvokedDispatcher f54161g0;

    /* renamed from: h0 */
    public OnBackInvokedCallback f54162h0;

    /* renamed from: j */
    public final Object f54163j;

    /* renamed from: k */
    public final Context f54164k;

    /* renamed from: l */
    public Window f54165l;

    /* renamed from: m */
    public WindowCallbackC7484jf f54166m;

    /* renamed from: n */
    public final Object f54167n;

    /* renamed from: o */
    public AbstractC0677K8 f54168o;

    /* renamed from: p */
    public C13168t32 f54169p;

    /* renamed from: q */
    public CharSequence f54170q;

    /* renamed from: r */
    public InterfaceC0829MM f54171r;

    /* renamed from: s */
    public C13893xZ1 f54172s;

    /* renamed from: t */
    public C13132sr2 f54173t;

    /* renamed from: u */
    public AbstractC0939O3 f54174u;

    /* renamed from: v */
    public ActionBarContextView f54175v;

    /* renamed from: w */
    public PopupWindow f54176w;

    /* renamed from: x */
    public RunnableC2032cf f54177x;

    /* renamed from: y */
    public Ko2 f54178y = null;

    /* renamed from: z */
    public final boolean f54179z = true;

    /* renamed from: b0 */
    public final RunnableC2032cf f54156b0 = new RunnableC2032cf(this, 0);

    public LayoutInflaterFactory2C7823of(Context context, Window window, InterfaceC1432Ve interfaceC1432Ve, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.f54148T = -100;
        this.f54164k = context;
        this.f54167n = interfaceC1432Ve;
        this.f54163j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AppCompatActivity)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.f54148T = ((LayoutInflaterFactory2C7823of) appCompatActivity.m9374g()).f54148T;
            }
        }
        if (this.f54148T == -100) {
            String name = this.f54163j.getClass().getName();
            C10456cU1 c10456cU1 = f54126i0;
            Integer num = (Integer) c10456cU1.get(name);
            if (num != null) {
                this.f54148T = num.intValue();
                c10456cU1.remove(this.f54163j.getClass().getName());
            }
        }
        if (window != null) {
            m33043p(window);
        }
        C7972qf.m33569d();
    }

    /* renamed from: q */
    public static LQ0 m33030q(Context context) {
        LQ0 lq0;
        LQ0 lq02;
        if (Build.VERSION.SDK_INT >= 33 || (lq0 = AbstractC1966bf.f21910c) == null) {
            return null;
        }
        MQ0 mq0 = lq0.f8684a;
        LQ0 m29502b = AbstractC6578ff.m29502b(context.getApplicationContext().getResources().getConfiguration());
        if (mq0.f9321a.isEmpty()) {
            lq02 = LQ0.f8683b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < m29502b.f8684a.f9321a.size() + mq0.f9321a.size()) {
                Locale locale = i < mq0.f9321a.size() ? mq0.f9321a.get(i) : m29502b.f8684a.f9321a.get(i - mq0.f9321a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            lq02 = new LQ0(new MQ0(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return lq02.f8684a.f9321a.isEmpty() ? m29502b : lq02;
    }

    /* renamed from: u */
    public static Configuration m33031u(Context context, int i, LQ0 lq0, Configuration configuration, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (lq0 != null) {
            AbstractC6578ff.m29504d(configuration2, lq0);
        }
        return configuration2;
    }

    /* renamed from: A */
    public final C7752nf m33032A(int i) {
        C7752nf[] c7752nfArr = this.f54141M;
        if (c7752nfArr == null || c7752nfArr.length <= i) {
            C7752nf[] c7752nfArr2 = new C7752nf[i + 1];
            if (c7752nfArr != null) {
                System.arraycopy(c7752nfArr, 0, c7752nfArr2, 0, c7752nfArr.length);
            }
            this.f54141M = c7752nfArr2;
            c7752nfArr = c7752nfArr2;
        }
        C7752nf c7752nf = c7752nfArr[i];
        if (c7752nf != null) {
            return c7752nf;
        }
        C7752nf c7752nf2 = new C7752nf();
        c7752nf2.f53357a = i;
        c7752nf2.f53370n = false;
        c7752nfArr[i] = c7752nf2;
        return c7752nf2;
    }

    /* renamed from: B */
    public final void m33033B() {
        m33049x();
        if (this.f54135G && this.f54168o == null) {
            Object obj = this.f54163j;
            if (obj instanceof Activity) {
                this.f54168o = new C11342ht2((Activity) obj, this.f54136H);
            } else if (obj instanceof Dialog) {
                this.f54168o = new C11342ht2((Dialog) obj);
            }
            AbstractC0677K8 abstractC0677K8 = this.f54168o;
            if (abstractC0677K8 != null) {
                abstractC0677K8.mo4065l0(this.f54157c0);
            }
        }
    }

    /* renamed from: C */
    public final void m33034C(int i) {
        this.f54155a0 = (1 << i) | this.f54155a0;
        if (this.f54154Z) {
            return;
        }
        View decorView = this.f54165l.getDecorView();
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        decorView.postOnAnimation(this.f54156b0);
        this.f54154Z = true;
    }

    /* renamed from: D */
    public final int m33035D(int i, Context context) {
        if (i != -100) {
            if (i == -1) {
                return i;
            }
            if (i != 0) {
                if (i == 1 || i == 2) {
                    return i;
                }
                if (i != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.f54153Y == null) {
                    this.f54153Y = new C7549kf(this, context);
                }
                return this.f54153Y.mo3728f();
            }
            if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                return m33051z(context).mo3728f();
            }
        }
        return -1;
    }

    /* renamed from: E */
    public final boolean m33036E() {
        boolean z = this.f54143O;
        this.f54143O = false;
        C7752nf m33032A = m33032A(0);
        if (!m33032A.f53369m) {
            AbstractC0939O3 abstractC0939O3 = this.f54174u;
            if (abstractC0939O3 != null) {
                abstractC0939O3.mo5114b();
                return true;
            }
            m33033B();
            AbstractC0677K8 abstractC0677K8 = this.f54168o;
            if (abstractC0677K8 == null || !abstractC0677K8.mo4073w()) {
                return false;
            }
        } else if (!z) {
            m33046t(m33032A, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0176, code lost:
    
        if (r2.f50820f.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0156, code lost:
    
        if (r2 != null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m33037F(p000.C7752nf r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C7823of.m33037F(nf, android.view.KeyEvent):void");
    }

    /* renamed from: G */
    public final boolean m33038G(C7752nf c7752nf, int i, KeyEvent keyEvent) {
        MenuC12588pZ0 menuC12588pZ0;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c7752nf.f53367k || m33039H(c7752nf, keyEvent)) && (menuC12588pZ0 = c7752nf.f53364h) != null) {
            return menuC12588pZ0.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d5, code lost:
    
        if (r13.f53364h == null) goto L81;
     */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m33039H(p000.C7752nf r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C7823of.m33039H(nf, android.view.KeyEvent):boolean");
    }

    /* renamed from: I */
    public final void m33040I() {
        if (this.f54129A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: J */
    public final void m33041J() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.f54161g0 != null && (m33032A(0).f53369m || this.f54174u != null)) {
                z = true;
            }
            if (z && this.f54162h0 == null) {
                this.f54162h0 = AbstractC6708hf.m30091b(this.f54161g0, this);
            } else {
                if (z || (onBackInvokedCallback = this.f54162h0) == null) {
                    return;
                }
                AbstractC6708hf.m30092c(this.f54161g0, onBackInvokedCallback);
                this.f54162h0 = null;
            }
        }
    }

    @Override // p000.AbstractC1966bf
    /* renamed from: a */
    public final void mo10682a() {
        LayoutInflater from = LayoutInflater.from(this.f54164k);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else {
            if (from.getFactory2() instanceof LayoutInflaterFactory2C7823of) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // p000.AbstractC1966bf
    /* renamed from: b */
    public final void mo10683b() {
        if (this.f54168o != null) {
            m33033B();
            if (this.f54168o.mo4055R()) {
                return;
            }
            m33034C(0);
        }
    }

    @Override // p000.AbstractC1966bf
    /* renamed from: d */
    public final void mo10684d() {
        String str;
        this.f54144P = true;
        m33042o(false, true);
        m33050y();
        Object obj = this.f54163j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = AbstractC11188gw2.m29872D(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                AbstractC0677K8 abstractC0677K8 = this.f54168o;
                if (abstractC0677K8 == null) {
                    this.f54157c0 = true;
                } else {
                    abstractC0677K8.mo4065l0(true);
                }
            }
            synchronized (AbstractC1966bf.f21915h) {
                AbstractC1966bf.m10680f(this);
                AbstractC1966bf.f21914g.add(new WeakReference(this));
            }
        }
        this.f54147S = new Configuration(this.f54164k.getResources().getConfiguration());
        this.f54145Q = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // p000.AbstractC1966bf
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo10685e() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f54163j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = p000.AbstractC1966bf.f21915h
            monitor-enter(r0)
            p000.AbstractC1966bf.m10680f(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
        L11:
            boolean r0 = r3.f54154Z
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.f54165l
            android.view.View r0 = r0.getDecorView()
            cf r1 = r3.f54156b0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.f54146R = r0
            int r0 = r3.f54148T
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.f54163j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            cU1 r0 = p000.LayoutInflaterFactory2C7823of.f54126i0
            java.lang.Object r1 = r3.f54163j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f54148T
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            cU1 r0 = p000.LayoutInflaterFactory2C7823of.f54126i0
            java.lang.Object r1 = r3.f54163j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            K8 r0 = r3.f54168o
            if (r0 == 0) goto L63
            r0.mo4060Z()
        L63:
            kf r0 = r3.f54152X
            if (r0 == 0) goto L6a
            r0.m3725c()
        L6a:
            kf r0 = r3.f54153Y
            if (r0 == 0) goto L71
            r0.m3725c()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C7823of.mo10685e():void");
    }

    @Override // p000.AbstractC1966bf
    /* renamed from: g */
    public final boolean mo10686g(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.f54139K && i == 108) {
            return false;
        }
        if (this.f54135G && i == 1) {
            this.f54135G = false;
        }
        if (i == 1) {
            m33040I();
            this.f54139K = true;
            return true;
        }
        if (i == 2) {
            m33040I();
            this.f54133E = true;
            return true;
        }
        if (i == 5) {
            m33040I();
            this.f54134F = true;
            return true;
        }
        if (i == 10) {
            m33040I();
            this.f54137I = true;
            return true;
        }
        if (i == 108) {
            m33040I();
            this.f54135G = true;
            return true;
        }
        if (i != 109) {
            return this.f54165l.requestFeature(i);
        }
        m33040I();
        this.f54136H = true;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r6.m3957m() != false) goto L20;
     */
    @Override // p000.InterfaceC12259nZ0
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo1244h(p000.MenuC12588pZ0 r6) {
        /*
            r5 = this;
            MM r6 = r5.f54171r
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Ld3
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.m9392k()
            NM r6 = r6.f20454e
            vc2 r6 = (p000.C13576vc2) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f59204a
            int r2 = r6.getVisibility()
            if (r2 != 0) goto Ld3
            androidx.appcompat.widget.ActionMenuView r6 = r6.f20524a
            if (r6 == 0) goto Ld3
            boolean r6 = r6.f20480s
            if (r6 == 0) goto Ld3
            android.content.Context r6 = r5.f54164k
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L4a
            MM r6 = r5.f54171r
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.m9392k()
            NM r6 = r6.f20454e
            vc2 r6 = (p000.C13576vc2) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f59204a
            androidx.appcompat.widget.ActionMenuView r6 = r6.f20524a
            if (r6 == 0) goto Ld3
            K3 r6 = r6.f20481t
            if (r6 == 0) goto Ld3
            pf0 r2 = r6.f7589v
            if (r2 != 0) goto L4a
            boolean r6 = r6.m3957m()
            if (r6 == 0) goto Ld3
        L4a:
            android.view.Window r6 = r5.f54165l
            android.view.Window$Callback r6 = r6.getCallback()
            MM r2 = r5.f54171r
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.m9392k()
            NM r2 = r2.f20454e
            vc2 r2 = (p000.C13576vc2) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f59204a
            boolean r2 = r2.m9413o()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L8c
            MM r0 = r5.f54171r
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.m9392k()
            NM r0 = r0.f20454e
            vc2 r0 = (p000.C13576vc2) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f59204a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f20524a
            if (r0 == 0) goto L7e
            K3 r0 = r0.f20481t
            if (r0 == 0) goto L7e
            boolean r0 = r0.m3956l()
        L7e:
            boolean r0 = r5.f54146R
            if (r0 != 0) goto Ld2
            nf r0 = r5.m33032A(r1)
            pZ0 r0 = r0.f53364h
            r6.onPanelClosed(r3, r0)
            return
        L8c:
            if (r6 == 0) goto Ld2
            boolean r2 = r5.f54146R
            if (r2 != 0) goto Ld2
            boolean r2 = r5.f54154Z
            if (r2 == 0) goto La9
            int r2 = r5.f54155a0
            r0 = r0 & r2
            if (r0 == 0) goto La9
            android.view.Window r0 = r5.f54165l
            android.view.View r0 = r0.getDecorView()
            cf r2 = r5.f54156b0
            r0.removeCallbacks(r2)
            r2.run()
        La9:
            nf r0 = r5.m33032A(r1)
            pZ0 r2 = r0.f53364h
            if (r2 == 0) goto Ld2
            boolean r4 = r0.f53371o
            if (r4 != 0) goto Ld2
            android.view.View r4 = r0.f53363g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Ld2
            pZ0 r0 = r0.f53364h
            r6.onMenuOpened(r3, r0)
            MM r6 = r5.f54171r
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.m9392k()
            NM r6 = r6.f20454e
            vc2 r6 = (p000.C13576vc2) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f59204a
            r6.m9419u()
        Ld2:
            return
        Ld3:
            nf r6 = r5.m33032A(r1)
            r6.f53370n = r0
            r5.m33046t(r6, r1)
            r0 = 0
            r5.m33037F(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C7823of.mo1244h(pZ0):void");
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: i */
    public final boolean mo1245i(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        C7752nf c7752nf;
        Window.Callback callback = this.f54165l.getCallback();
        if (callback != null && !this.f54146R) {
            MenuC12588pZ0 mo6900k = menuC12588pZ0.mo6900k();
            C7752nf[] c7752nfArr = this.f54141M;
            int length = c7752nfArr != null ? c7752nfArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    c7752nf = c7752nfArr[i];
                    if (c7752nf != null && c7752nf.f53364h == mo6900k) {
                        break;
                    }
                    i++;
                } else {
                    c7752nf = null;
                    break;
                }
            }
            if (c7752nf != null) {
                return callback.onMenuItemSelected(c7752nf.f53357a, menuItem);
            }
        }
        return false;
    }

    @Override // p000.AbstractC1966bf
    /* renamed from: j */
    public final void mo10687j(int i) {
        m33049x();
        ViewGroup viewGroup = (ViewGroup) this.f54130B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f54164k).inflate(i, viewGroup);
        this.f54166m.m31701a(this.f54165l.getCallback());
    }

    @Override // p000.AbstractC1966bf
    /* renamed from: k */
    public final void mo10688k(View view) {
        m33049x();
        ViewGroup viewGroup = (ViewGroup) this.f54130B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f54166m.m31701a(this.f54165l.getCallback());
    }

    @Override // p000.AbstractC1966bf
    /* renamed from: l */
    public final void mo10689l(View view, ViewGroup.LayoutParams layoutParams) {
        m33049x();
        ViewGroup viewGroup = (ViewGroup) this.f54130B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f54166m.m31701a(this.f54165l.getCallback());
    }

    @Override // p000.AbstractC1966bf
    /* renamed from: n */
    public final void mo10690n(CharSequence charSequence) {
        this.f54170q = charSequence;
        InterfaceC0829MM interfaceC0829MM = this.f54171r;
        if (interfaceC0829MM != null) {
            interfaceC0829MM.setWindowTitle(charSequence);
            return;
        }
        AbstractC0677K8 abstractC0677K8 = this.f54168o;
        if (abstractC0677K8 != null) {
            abstractC0677K8.mo4072v0(charSequence);
            return;
        }
        TextView textView = this.f54131C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m33042o(boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C7823of.m33042o(boolean, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:68:0x01e3
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.LayoutInflater.Factory2
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C7823of.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    /* renamed from: p */
    public final void m33043p(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f54165l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof WindowCallbackC7484jf) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        WindowCallbackC7484jf windowCallbackC7484jf = new WindowCallbackC7484jf(this, callback);
        this.f54166m = windowCallbackC7484jf;
        window.setCallback(windowCallbackC7484jf);
        Context context = this.f54164k;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, f54127j0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            C7972qf m33567a = C7972qf.m33567a();
            synchronized (m33567a) {
                drawable = m33567a.f55706a.m8182d(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f54165l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f54161g0) != null) {
            return;
        }
        Object obj = this.f54163j;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f54162h0) != null) {
            AbstractC6708hf.m30092c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f54162h0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f54161g0 = AbstractC6708hf.m30090a(activity);
                m33041J();
            }
        }
        this.f54161g0 = null;
        m33041J();
    }

    /* renamed from: r */
    public final void m33044r(int i, C7752nf c7752nf, MenuC12588pZ0 menuC12588pZ0) {
        if (menuC12588pZ0 == null) {
            if (c7752nf == null && i >= 0) {
                C7752nf[] c7752nfArr = this.f54141M;
                if (i < c7752nfArr.length) {
                    c7752nf = c7752nfArr[i];
                }
            }
            if (c7752nf != null) {
                menuC12588pZ0 = c7752nf.f53364h;
            }
        }
        if ((c7752nf == null || c7752nf.f53369m) && !this.f54146R) {
            WindowCallbackC7484jf windowCallbackC7484jf = this.f54166m;
            Window.Callback callback = this.f54165l.getCallback();
            windowCallbackC7484jf.getClass();
            try {
                windowCallbackC7484jf.f50181e = true;
                callback.onPanelClosed(i, menuC12588pZ0);
            } finally {
                windowCallbackC7484jf.f50181e = false;
            }
        }
    }

    /* renamed from: s */
    public final void m33045s(MenuC12588pZ0 menuC12588pZ0) {
        C0672K3 c0672k3;
        if (this.f54140L) {
            return;
        }
        this.f54140L = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f54171r;
        actionBarOverlayLayout.m9392k();
        ActionMenuView actionMenuView = ((C13576vc2) actionBarOverlayLayout.f20454e).f59204a.f20524a;
        if (actionMenuView != null && (c0672k3 = actionMenuView.f20481t) != null) {
            c0672k3.m3956l();
            C0331F3 c0331f3 = c0672k3.f7588u;
            if (c0331f3 != null && c0331f3.m1254b()) {
                c0331f3.f2040j.dismiss();
            }
        }
        Window.Callback callback = this.f54165l.getCallback();
        if (callback != null && !this.f54146R) {
            callback.onPanelClosed(108, menuC12588pZ0);
        }
        this.f54140L = false;
    }

    /* renamed from: t */
    public final void m33046t(C7752nf c7752nf, boolean z) {
        C7689mf c7689mf;
        InterfaceC0829MM interfaceC0829MM;
        if (z && c7752nf.f53357a == 0 && (interfaceC0829MM = this.f54171r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0829MM;
            actionBarOverlayLayout.m9392k();
            if (((C13576vc2) actionBarOverlayLayout.f20454e).f59204a.m9413o()) {
                m33045s(c7752nf.f53364h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f54164k.getSystemService("window");
        if (windowManager != null && c7752nf.f53369m && (c7689mf = c7752nf.f53361e) != null) {
            windowManager.removeView(c7689mf);
            if (z) {
                m33044r(c7752nf.f53357a, c7752nf, null);
            }
        }
        c7752nf.f53367k = false;
        c7752nf.f53368l = false;
        c7752nf.f53369m = false;
        c7752nf.f53362f = null;
        c7752nf.f53370n = true;
        if (this.f54142N == c7752nf) {
            this.f54142N = null;
        }
        if (c7752nf.f53357a == 0) {
            m33041J();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f0, code lost:
    
        if (r7.m3956l() != false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m33047v(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LayoutInflaterFactory2C7823of.m33047v(android.view.KeyEvent):boolean");
    }

    /* renamed from: w */
    public final void m33048w(int i) {
        C7752nf m33032A = m33032A(i);
        if (m33032A.f53364h != null) {
            Bundle bundle = new Bundle();
            m33032A.f53364h.m33309t(bundle);
            if (bundle.size() > 0) {
                m33032A.f53372p = bundle;
            }
            m33032A.f53364h.m33312w();
            m33032A.f53364h.clear();
        }
        m33032A.f53371o = true;
        m33032A.f53370n = true;
        if ((i == 108 || i == 0) && this.f54171r != null) {
            C7752nf m33032A2 = m33032A(0);
            m33032A2.f53367k = false;
            m33039H(m33032A2, null);
        }
    }

    /* renamed from: x */
    public final void m33049x() {
        ViewGroup viewGroup;
        if (this.f54129A) {
            return;
        }
        Context context = this.f54164k;
        int[] iArr = AbstractC10535cw1.f42928j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        int i = 1;
        if (obtainStyledAttributes.getBoolean(126, false)) {
            mo10686g(1);
        } else if (obtainStyledAttributes.getBoolean(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, false)) {
            mo10686g(108);
        }
        if (obtainStyledAttributes.getBoolean(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, false)) {
            mo10686g(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            mo10686g(10);
        }
        this.f54138J = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        m33050y();
        this.f54165l.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.f54139K) {
            viewGroup = this.f54137I ? (ViewGroup) from.inflate(2131558422, (ViewGroup) null) : (ViewGroup) from.inflate(2131558421, (ViewGroup) null);
        } else if (this.f54138J) {
            viewGroup = (ViewGroup) from.inflate(2131558412, (ViewGroup) null);
            this.f54136H = false;
            this.f54135G = false;
        } else if (this.f54135G) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(2130968587, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C8290vF(context, typedValue.resourceId) : context).inflate(2131558423, (ViewGroup) null);
            InterfaceC0829MM interfaceC0829MM = (InterfaceC0829MM) viewGroup.findViewById(2131362103);
            this.f54171r = interfaceC0829MM;
            interfaceC0829MM.setWindowCallback(this.f54165l.getCallback());
            if (this.f54136H) {
                ((ActionBarOverlayLayout) this.f54171r).m9391j(109);
            }
            if (this.f54133E) {
                ((ActionBarOverlayLayout) this.f54171r).m9391j(2);
            }
            if (this.f54134F) {
                ((ActionBarOverlayLayout) this.f54171r).m9391j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f54135G + ", windowActionBarOverlay: " + this.f54136H + ", android:windowIsFloating: " + this.f54138J + ", windowActionModeOverlay: " + this.f54137I + ", windowNoTitle: " + this.f54139K + " }");
        }
        C0716Ke c0716Ke = new C0716Ke(this, i);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(viewGroup, c0716Ke);
        if (this.f54171r == null) {
            this.f54131C = (TextView) viewGroup.findViewById(2131362615);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(2131361858);
        ViewGroup viewGroup2 = (ViewGroup) this.f54165l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f54165l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new Q71(this));
        this.f54130B = viewGroup;
        Object obj = this.f54163j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f54170q;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC0829MM interfaceC0829MM2 = this.f54171r;
            if (interfaceC0829MM2 != null) {
                interfaceC0829MM2.setWindowTitle(title);
            } else {
                AbstractC0677K8 abstractC0677K8 = this.f54168o;
                if (abstractC0677K8 != null) {
                    abstractC0677K8.mo4072v0(title);
                } else {
                    TextView textView = this.f54131C;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f54130B.findViewById(R.id.content);
        View decorView = this.f54165l.getDecorView();
        contentFrameLayout2.f20498g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)) {
            obtainStyledAttributes2.getValue(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(Sdk.SDKError.Reason.TPAT_ERROR_VALUE)) {
            obtainStyledAttributes2.getValue(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f54129A = true;
        C7752nf m33032A = m33032A(0);
        if (this.f54146R || m33032A.f53364h != null) {
            return;
        }
        m33034C(108);
    }

    /* renamed from: y */
    public final void m33050y() {
        if (this.f54165l == null) {
            Object obj = this.f54163j;
            if (obj instanceof Activity) {
                m33043p(((Activity) obj).getWindow());
            }
        }
        if (this.f54165l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: z */
    public final AbstractC0595J2 m33051z(Context context) {
        if (this.f54152X == null) {
            if (C12555pI1.f54704e == null) {
                Context applicationContext = context.getApplicationContext();
                C12555pI1.f54704e = new C12555pI1(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
            }
            this.f54152X = new C7549kf(this, C12555pI1.f54704e);
        }
        return this.f54152X;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
