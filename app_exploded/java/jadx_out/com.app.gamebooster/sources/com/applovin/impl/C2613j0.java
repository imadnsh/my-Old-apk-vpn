package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import p000.GD0;
import p000.RunnableC10088aA2;

/* renamed from: com.applovin.impl.j0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2613j0 {

    /* renamed from: a */
    private final C2782l f24515a;

    /* renamed from: b */
    private final C2803p f24516b;

    /* renamed from: c */
    private final long f24517c;

    /* renamed from: d */
    private final long f24518d;

    /* renamed from: e */
    private final int f24519e;

    /* renamed from: f */
    private final int f24520f;

    /* renamed from: g */
    private final int f24521g;

    /* renamed from: h */
    private final int f24522h;

    /* renamed from: i */
    private final int f24523i;

    /* renamed from: k */
    private int f24525k;

    /* renamed from: l */
    private int f24526l;

    /* renamed from: m */
    private Integer f24527m;

    /* renamed from: n */
    private volatile boolean f24528n;

    /* renamed from: o */
    private volatile boolean f24529o;

    /* renamed from: p */
    private Handler f24530p;

    /* renamed from: q */
    private HandlerThread f24531q;

    /* renamed from: s */
    private c f24533s;

    /* renamed from: j */
    private WeakReference f24524j = new WeakReference(null);

    /* renamed from: r */
    private final Runnable f24532r = new RunnableC10088aA2(this, 2);

    /* renamed from: com.applovin.impl.j0$b */
    public class b implements PixelCopy.OnPixelCopyFinishedListener {

        /* renamed from: a */
        final /* synthetic */ d f24535a;

        /* renamed from: b */
        final /* synthetic */ Bitmap f24536b;

        public b(d dVar, Bitmap bitmap) {
            this.f24535a = dVar;
            this.f24536b = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                this.f24535a.mo12711a(this.f24536b);
                return;
            }
            C2803p unused = C2613j0.this.f24516b;
            if (C2803p.m15039a()) {
                C2613j0.this.f24516b.m15053b("BlackViewDetector", "Failed to capture screenshot with error code: " + i);
            }
            this.f24535a.mo12712a(true);
        }
    }

    /* renamed from: com.applovin.impl.j0$c */
    public interface c {
        /* renamed from: a */
        void mo12713a(int i, int i2);

        /* renamed from: a */
        void mo12714a(int i, int i2, int i3);
    }

    /* renamed from: com.applovin.impl.j0$d */
    public interface d {
        /* renamed from: a */
        void mo12711a(Bitmap bitmap);

        /* renamed from: a */
        void mo12712a(boolean z);
    }

    public C2613j0(C2782l c2782l) {
        this.f24515a = c2782l;
        this.f24516b = c2782l.m14635Q();
        this.f24517c = ((Long) c2782l.m14652a(C2548c5.f23797s6)).longValue();
        this.f24518d = ((Long) c2782l.m14652a(C2548c5.f23788r6)).longValue();
        this.f24521g = ((Integer) c2782l.m14652a(C2548c5.f23806t6)).intValue();
        this.f24522h = ((Integer) c2782l.m14652a(C2548c5.f23815u6)).intValue();
        this.f24523i = ((Integer) c2782l.m14652a(C2548c5.f23824v6)).intValue();
        this.f24519e = ((Integer) c2782l.m14652a(C2548c5.f23437B6)).intValue();
        this.f24520f = ((Integer) c2782l.m14652a(C2548c5.f23445C6)).intValue();
    }

    /* renamed from: a */
    public static /* synthetic */ int m12682a(C2613j0 c2613j0) {
        int i = c2613j0.f24526l;
        c2613j0.f24526l = i + 1;
        return i;
    }

    /* renamed from: f */
    public static /* synthetic */ int m12695f(C2613j0 c2613j0) {
        int i = c2613j0.f24525k;
        c2613j0.f24525k = i + 1;
        return i;
    }

    /* renamed from: c */
    private void m12689c() {
        if (this.f24525k >= this.f24520f && !this.f24529o) {
            this.f24529o = true;
            m12699h();
        }
        if (this.f24525k < this.f24519e || this.f24528n) {
            return;
        }
        this.f24528n = true;
        m12702i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m12691d() {
        c cVar = this.f24533s;
        if (cVar != null) {
            cVar.mo12714a(this.f24519e, this.f24525k, this.f24526l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m12694e() {
        c cVar = this.f24533s;
        if (cVar != null) {
            cVar.mo12713a(this.f24525k, this.f24526l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m12696f() {
        this.f24533s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m12698g() {
        if (this.f24517c <= 0) {
            if (this.f24525k == 1) {
                if (!this.f24529o) {
                    this.f24529o = true;
                    m12699h();
                }
                if (!this.f24528n) {
                    this.f24528n = true;
                    m12702i();
                }
            }
            m12705k();
            return;
        }
        m12689c();
        if (this.f24530p == null) {
            if (C2803p.m15039a()) {
                this.f24516b.m15057k("BlackViewDetector", "Monitoring handler was unexpectedly null");
            }
            m12705k();
        } else if (this.f24528n && this.f24529o) {
            m12705k();
        } else {
            this.f24530p.postDelayed(this.f24532r, this.f24517c);
        }
    }

    /* renamed from: h */
    private void m12699h() {
        View view = (View) this.f24524j.get();
        if (C2803p.m15039a()) {
            this.f24516b.m15057k("BlackViewDetector", "Notifying black view confirmed: " + view);
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC10088aA2(this, 3));
    }

    /* renamed from: i */
    private void m12702i() {
        View view = (View) this.f24524j.get();
        if (C2803p.m15039a()) {
            this.f24516b.m15057k("BlackViewDetector", "Notifying black view detected: " + view);
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC10088aA2(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m12703j() {
        this.f24525k = 0;
        this.f24527m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m12705k() {
        if (this.f24524j.get() != null) {
            if (C2803p.m15039a()) {
                this.f24516b.m15050a("BlackViewDetector", "Stopped monitoring view: " + this.f24524j.get());
            }
            this.f24524j.clear();
        }
        Handler handler = this.f24530p;
        if (handler != null) {
            handler.removeCallbacks(this.f24532r);
            this.f24530p = null;
        }
        if (this.f24533s != null) {
            AppLovinSdkUtils.runOnUiThread(new RunnableC10088aA2(this, 1));
        }
    }

    /* renamed from: b */
    public void m12710b() {
        m12705k();
        HandlerThread handlerThread = this.f24531q;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f24531q = null;
        }
    }

    /* renamed from: a */
    public void m12709a(View view, c cVar) {
        if (((Boolean) this.f24515a.m14652a(C2548c5.f23779q6)).booleanValue()) {
            View view2 = (View) this.f24524j.get();
            if (view2 != null) {
                if (C2803p.m15039a()) {
                    this.f24516b.m15057k("BlackViewDetector", "Monitoring is already in progress for a view: " + view2);
                    return;
                }
                return;
            }
            if (C2803p.m15039a()) {
                this.f24516b.m15050a("BlackViewDetector", "Started monitoring view: " + view);
            }
            try {
                if (this.f24531q == null) {
                    HandlerThread handlerThread = new HandlerThread("AppLovinSdk:black_view_detector");
                    this.f24531q = handlerThread;
                    handlerThread.start();
                } else {
                    this.f24515a.m14617E().m12563a(C2595h2.f24281X0, "BlackViewDetector:maybeStartMonitoring() unexpectedly called multiple times");
                    m12705k();
                }
                this.f24533s = cVar;
                this.f24524j = new WeakReference(view);
                m12703j();
                this.f24528n = false;
                this.f24529o = false;
                Handler handler = new Handler(this.f24531q.getLooper());
                this.f24530p = handler;
                handler.postDelayed(this.f24532r, this.f24518d);
            } catch (Throwable th) {
                m12705k();
                this.f24515a.m14617E().m14049a("BlackViewDetector", "maybeStartMonitoring", th);
            }
        }
    }

    /* renamed from: com.applovin.impl.j0$a */
    public class a implements d {
        public a() {
        }

        @Override // com.applovin.impl.C2613j0.d
        /* renamed from: a */
        public void mo12711a(Bitmap bitmap) {
            try {
                C2613j0.m12682a(C2613j0.this);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i = width / C2613j0.this.f24521g;
                int i2 = height / C2613j0.this.f24521g;
                int i3 = i / 2;
                for (int i4 = i2 / 2; i4 < height; i4 += i2) {
                    for (int i5 = i3; i5 < width; i5 += i) {
                        int pixel = bitmap.getPixel(i5, i4);
                        if (C2613j0.this.m12686a(pixel)) {
                            bitmap.recycle();
                            C2613j0.this.m12703j();
                            C2613j0.this.m12698g();
                            return;
                        }
                        if (C2613j0.this.f24527m == null) {
                            C2613j0.this.f24527m = Integer.valueOf(pixel);
                        }
                    }
                }
                C2613j0.m12695f(C2613j0.this);
                bitmap.recycle();
                C2613j0.this.m12698g();
            } catch (Exception e) {
                C2613j0.this.f24515a.m14617E().m14049a("BlackViewDetector", "onScreenshotCaptured", e);
                C2613j0.this.m12705k();
            }
        }

        @Override // com.applovin.impl.C2613j0.d
        /* renamed from: a */
        public void mo12712a(boolean z) {
            if (z) {
                C2613j0.this.m12705k();
            } else {
                C2613j0.this.m12698g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12684a() {
        ActivityManager.MemoryInfo m15143a;
        View view = (View) this.f24524j.get();
        if (view == null) {
            if (C2803p.m15039a()) {
                this.f24516b.m15057k("BlackViewDetector", "Monitored view no longer exists.");
            }
            m12705k();
            return;
        }
        Long l = (Long) this.f24515a.m14652a(C2548c5.f23859z6);
        if (l.longValue() > 0 && (m15143a = AbstractC2817t7.m15143a((ActivityManager) C2782l.m14609p().getSystemService("activity"))) != null && m15143a.availMem < l.longValue()) {
            if (C2803p.m15039a()) {
                this.f24516b.m15057k("BlackViewDetector", "Cancelling black view detection due to low memory");
                return;
            }
            return;
        }
        if (this.f24515a.m14699o0().isApplicationPaused()) {
            if (C2803p.m15039a()) {
                this.f24516b.m15050a("BlackViewDetector", "App is backgrounded - skipping black view detection");
            }
            m12703j();
            m12698g();
            return;
        }
        if (C2803p.m15039a()) {
            this.f24516b.m15050a("BlackViewDetector", "Checking for black view: " + view);
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth != 0 && measuredHeight != 0) {
            m12685a(view, new a());
            return;
        }
        if (C2803p.m15039a()) {
            this.f24516b.m15057k("BlackViewDetector", GD0.m2525g(measuredWidth, "Monitored view is not visible due to dimensions (width = ", measuredHeight, ", height = ", ")"));
        }
        m12703j();
        m12698g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m12686a(int i) {
        boolean z;
        int red = Color.red(i);
        int green = Color.green(i);
        int blue = Color.blue(i);
        Integer num = this.f24527m;
        if (num != null) {
            int red2 = Color.red(num.intValue());
            int green2 = Color.green(this.f24527m.intValue());
            int blue2 = Color.blue(this.f24527m.intValue());
            if (Math.abs(red - red2) > this.f24523i || Math.abs(green - green2) > this.f24523i || Math.abs(blue - blue2) > this.f24523i) {
                z = true;
                int i2 = this.f24522h;
                return red <= i2 || green > i2 || blue > i2 || z;
            }
        }
        z = false;
        int i22 = this.f24522h;
        if (red <= i22) {
        }
    }

    /* renamed from: a */
    private void m12685a(View view, d dVar) {
        if (AbstractC2710p0.m13662d()) {
            Activity m11862a = this.f24515a.m14679e().m11862a();
            if (m11862a == null) {
                if (C2803p.m15039a()) {
                    this.f24516b.m15053b("BlackViewDetector", "Failed to capture screenshot due to no active activity");
                }
                dVar.mo12712a(false);
                return;
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            Rect rect = new Rect(i, i2, i + measuredWidth, i2 + measuredHeight);
            try {
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                PixelCopy.request(m11862a.getWindow(), rect, createBitmap, new b(dVar, createBitmap), new Handler());
                return;
            } catch (Throwable th) {
                if (C2803p.m15039a()) {
                    this.f24516b.m15053b("BlackViewDetector", "Failed to capture screenshot due to exception: " + th);
                }
                dVar.mo12712a(true);
                return;
            }
        }
        if (C2803p.m15039a()) {
            this.f24516b.m15057k("BlackViewDetector", "Unable to capture screenshots on views below API 26");
        }
        dVar.mo12712a(true);
    }
}
