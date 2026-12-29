package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: dA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10577dA1 extends AbstractC10322bg0 {

    /* renamed from: B */
    public static final Matrix f43184B = new Matrix();

    /* renamed from: A */
    public EnumC9228Kr0 f43185A;

    /* renamed from: h */
    public final AbstractC8541z0 f43186h;

    /* renamed from: i */
    public final Object f43187i;

    /* renamed from: j */
    public final ArrayList f43188j;

    /* renamed from: k */
    public C9336Mr0 f43189k;

    /* renamed from: l */
    public C9336Mr0 f43190l;

    /* renamed from: m */
    public Drawable f43191m;

    /* renamed from: n */
    public RunnableC0247Dk f43192n;

    /* renamed from: o */
    public int f43193o;

    /* renamed from: p */
    public WL1 f43194p;

    /* renamed from: q */
    public Shader.TileMode f43195q;

    /* renamed from: r */
    public boolean f43196r;

    /* renamed from: s */
    public C10087aA1 f43197s;

    /* renamed from: t */
    public C14131yz0 f43198t;

    /* renamed from: u */
    public C10413cA1 f43199u;

    /* renamed from: v */
    public InterfaceC0545IF f43200v;

    /* renamed from: w */
    public int f43201w;

    /* renamed from: x */
    public boolean f43202x;

    /* renamed from: y */
    public ReadableMap f43203y;

    /* renamed from: z */
    public float f43204z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10577dA1(S92 s92, AbstractC8541z0 abstractC8541z0, Object obj) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        C10159ag0 c10159ag0 = new C10159ag0(s92.getResources());
        C10273bK1 c10273bK1 = new C10273bK1();
        c10273bK1.f21754a = 2;
        c10273bK1.f21756c = 0;
        c10273bK1.f21757d = false;
        float[] fArr = new float[8];
        c10273bK1.f21755b = fArr;
        Arrays.fill(fArr, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        c10273bK1.f21757d = true;
        c10159ag0.f20232g = c10273bK1;
        C10014Zf0 c10014Zf0 = new C10014Zf0(c10159ag0);
        setHierarchy(c10014Zf0);
        this.f43186h = abstractC8541z0;
        this.f43187i = obj;
        this.f43188j = new ArrayList();
        this.f43194p = UL1.f15348j;
        this.f43195q = Shader.TileMode.CLAMP;
        this.f43201w = -1;
        this.f43204z = 1.0f;
        this.f43185A = EnumC9228Kr0.f8231a;
        setLegacyVisibilityHandlingEnabled(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r1.equals(com.unity3d.ads.BuildConfig.FLAVOR) == false) goto L21;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.EnumC10036Zq0 m28787c(java.lang.String r1) {
        /*
            if (r1 == 0) goto L39
            int r0 = r1.hashCode()
            switch(r0) {
                case -1564134880: goto L2b;
                case -934641255: goto L1f;
                case 706834161: goto L13;
                case 1544803905: goto La;
                default: goto L9;
            }
        L9:
            goto L33
        La:
            java.lang.String r0 = "default"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L39
            goto L33
        L13:
            java.lang.String r0 = "only-if-cached"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L1c
            goto L33
        L1c:
            Zq0 r1 = p000.EnumC10036Zq0.f19624d
            return r1
        L1f:
            java.lang.String r0 = "reload"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L28
            goto L33
        L28:
            Zq0 r1 = p000.EnumC10036Zq0.f19622b
            return r1
        L2b:
            java.lang.String r0 = "force-cache"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L36
        L33:
            Zq0 r1 = p000.EnumC10036Zq0.f19621a
            return r1
        L36:
            Zq0 r1 = p000.EnumC10036Zq0.f19623c
            return r1
        L39:
            Zq0 r1 = p000.EnumC10036Zq0.f19621a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10577dA1.m28787c(java.lang.String):Zq0");
    }

    private final FH1 getResizeOptions() {
        int round = Math.round(getWidth() * this.f43204z);
        int round2 = Math.round(getHeight() * this.f43204z);
        if (round <= 0 || round2 <= 0) {
            return null;
        }
        return new FH1(round, round2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0133  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28788d() {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10577dA1.m28788d():void");
    }

    public final C9336Mr0 getImageSource$ReactAndroid_release() {
        return this.f43189k;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        AbstractC8978Ga2.m2712p(this, canvas);
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e) {
            if (this.f43199u != null) {
                Context context = getContext();
                AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher m4412z = LV1.m4412z((ReactContext) context, getId());
                if (m4412z != null) {
                    m4412z.mo85g(new C12804qr0(LV1.m4350F(this), getId(), 1, e.getMessage(), null, 0, 0, 0, 0));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        boolean z = true;
        if (!this.f43196r && this.f43188j.size() <= 1 && this.f43195q == Shader.TileMode.CLAMP) {
            z = false;
        }
        this.f43196r = z;
        m28788d();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        AbstractC8978Ga2.m2699h0(this, Integer.valueOf(i));
    }

    public final void setBlurRadius(float f) {
        int m34703X = ((int) AbstractC13263th0.m34703X(f)) / 2;
        this.f43198t = m34703X == 0 ? null : new C14131yz0(m34703X);
        this.f43196r = true;
    }

    public final void setBorderColor(int i) {
        AbstractC8978Ga2.m2701j0(this, EnumC10453cT0.f22516b, Integer.valueOf(i));
    }

    public final void setBorderRadius(float f) {
        AbstractC8978Ga2.m2703k0(this, EnumC0252Dp.f2938a, Float.isNaN(f) ? null : new C11257hN0(AbstractC13263th0.m34702W(f), EnumC11420iN0.f47086a));
    }

    public final void setBorderWidth(float f) {
        AbstractC8978Ga2.m2707m0(this, EnumC10453cT0.f22516b, Float.valueOf(f));
    }

    public final void setControllerListener(InterfaceC0545IF interfaceC0545IF) {
        this.f43200v = interfaceC0545IF;
        this.f43196r = true;
        m28788d();
    }

    public final void setDefaultSource(String str) {
        Context context = getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        int m6321a = RH1.m6321a(context, str);
        Drawable drawable = null;
        if (m6321a > 0) {
            Resources resources = context.getResources();
            ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
            drawable = resources.getDrawable(m6321a, null);
        }
        if (AbstractC10379bz0.m10859k(this.f43191m, drawable)) {
            return;
        }
        this.f43191m = drawable;
        this.f43196r = true;
    }

    public final void setFadeDuration(int i) {
        this.f43201w = i;
    }

    public final void setHeaders(ReadableMap readableMap) {
        this.f43203y = readableMap;
    }

    public final void setImageSource$ReactAndroid_release(C9336Mr0 c9336Mr0) {
        this.f43189k = c9336Mr0;
    }

    public final void setLoadingIndicatorSource(String str) {
        Drawable drawable;
        Context context = getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        int m6321a = RH1.m6321a(context, str);
        RunnableC0247Dk runnableC0247Dk = null;
        if (m6321a > 0) {
            Resources resources = context.getResources();
            ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
            drawable = resources.getDrawable(m6321a, null);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            runnableC0247Dk = new RunnableC0247Dk(drawable);
            runnableC0247Dk.f2868f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            runnableC0247Dk.f2869g = false;
            runnableC0247Dk.f2866d = 1000;
            runnableC0247Dk.f2867e = true;
        }
        if (AbstractC10379bz0.m10859k(this.f43192n, runnableC0247Dk)) {
            return;
        }
        this.f43192n = runnableC0247Dk;
        this.f43196r = true;
    }

    public final void setOverlayColor(int i) {
        if (this.f43193o != i) {
            this.f43193o = i;
            this.f43196r = true;
        }
    }

    public final void setProgressiveRenderingEnabled(boolean z) {
        this.f43202x = z;
    }

    public final void setResizeMethod(EnumC9228Kr0 enumC9228Kr0) {
        AbstractC10379bz0.m10865q(enumC9228Kr0, "resizeMethod");
        if (this.f43185A != enumC9228Kr0) {
            this.f43185A = enumC9228Kr0;
            this.f43196r = true;
        }
    }

    public final void setResizeMultiplier(float f) {
        if (Math.abs(this.f43204z - f) > 9.999999747378752E-5d) {
            this.f43204z = f;
            this.f43196r = true;
        }
    }

    public final void setScaleType(WL1 wl1) {
        AbstractC10379bz0.m10865q(wl1, "scaleType");
        if (this.f43194p != wl1) {
            this.f43194p = wl1;
            this.f43196r = true;
        }
    }

    public final void setShouldNotifyLoadEvents(boolean z) {
        if (z == (this.f43199u != null)) {
            return;
        }
        if (z) {
            Context context = getContext();
            AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            this.f43199u = new C10413cA1(LV1.m4412z((ReactContext) context, getId()), this);
        } else {
            this.f43199u = null;
        }
        this.f43196r = true;
    }

    public final void setSource(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        String str = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=";
        int i = 12;
        if (readableArray == null || readableArray.size() == 0) {
            Context context = getContext();
            AbstractC10379bz0.m10864p(context, "getContext(...)");
            arrayList.add(new C9336Mr0(context, str, EnumC10036Zq0.f19621a, i));
        } else {
            if (readableArray.size() == 1) {
                ReadableMap map = readableArray.getMap(0);
                if (map == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                EnumC10036Zq0 m28787c = m28787c(map.getString("cache"));
                Context context2 = getContext();
                AbstractC10379bz0.m10864p(context2, "getContext(...)");
                C9336Mr0 c9336Mr0 = new C9336Mr0(context2, map.getString("uri"), m28787c, i);
                if (AbstractC10379bz0.m10859k(Uri.EMPTY, c9336Mr0.f9692c)) {
                    map.getString("uri");
                    Context context3 = getContext();
                    AbstractC10379bz0.m10864p(context3, "getContext(...)");
                    c9336Mr0 = new C9336Mr0(context3, str, EnumC10036Zq0.f19621a, i);
                }
                arrayList.add(c9336Mr0);
            } else {
                int size = readableArray.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ReadableMap map2 = readableArray.getMap(i2);
                    if (map2 != null) {
                        EnumC10036Zq0 m28787c2 = m28787c(map2.getString("cache"));
                        Context context4 = getContext();
                        AbstractC10379bz0.m10864p(context4, "getContext(...)");
                        C9336Mr0 c9336Mr02 = new C9336Mr0(context4, map2.getString("uri"), map2.getDouble("width"), map2.getDouble("height"), m28787c2);
                        if (AbstractC10379bz0.m10859k(Uri.EMPTY, c9336Mr02.f9692c)) {
                            map2.getString("uri");
                            Context context5 = getContext();
                            AbstractC10379bz0.m10864p(context5, "getContext(...)");
                            c9336Mr02 = new C9336Mr0(context5, str, EnumC10036Zq0.f19621a, i);
                        }
                        arrayList.add(c9336Mr02);
                    }
                }
            }
        }
        ArrayList arrayList2 = this.f43188j;
        if (AbstractC10379bz0.m10859k(arrayList2, arrayList)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.f43196r = true;
    }

    public final void setTileMode(Shader.TileMode tileMode) {
        AbstractC10379bz0.m10865q(tileMode, "tileMode");
        if (this.f43195q != tileMode) {
            this.f43195q = tileMode;
            this.f43197s = tileMode != Shader.TileMode.CLAMP ? new C10087aA1(this) : null;
            this.f43196r = true;
        }
    }
}
