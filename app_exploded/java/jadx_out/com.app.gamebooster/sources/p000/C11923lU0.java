package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* renamed from: lU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11923lU0 extends C8318vf {

    /* renamed from: q */
    public static final C11271hU0 f51592q = new C11271hU0();

    /* renamed from: d */
    public final C11760kU0 f51593d;

    /* renamed from: e */
    public final C11760kU0 f51594e;

    /* renamed from: f */
    public MU0 f51595f;

    /* renamed from: g */
    public int f51596g;

    /* renamed from: h */
    public final IU0 f51597h;

    /* renamed from: i */
    public String f51598i;

    /* renamed from: j */
    public int f51599j;

    /* renamed from: k */
    public boolean f51600k;

    /* renamed from: l */
    public boolean f51601l;

    /* renamed from: m */
    public boolean f51602m;

    /* renamed from: n */
    public final HashSet f51603n;

    /* renamed from: o */
    public final HashSet f51604o;

    /* renamed from: p */
    public QU0 f51605p;

    public C11923lU0(S92 s92) {
        super(s92);
        String string;
        this.f51593d = new C11760kU0(this, 1);
        this.f51594e = new C11760kU0(this, 0);
        this.f51596g = 0;
        IU0 iu0 = new IU0();
        this.f51597h = iu0;
        this.f51600k = false;
        this.f51601l = false;
        this.f51602m = true;
        HashSet hashSet = new HashSet();
        this.f51603n = hashSet;
        this.f51604o = new HashSet();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC9561Qv1.f12783a, 2130969465, 0);
        this.f51602m = obtainStyledAttributes.getBoolean(4, true);
        boolean hasValue = obtainStyledAttributes.hasValue(16);
        boolean hasValue2 = obtainStyledAttributes.hasValue(11);
        boolean hasValue3 = obtainStyledAttributes.hasValue(21);
        if (hasValue && hasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (hasValue) {
            int resourceId = obtainStyledAttributes.getResourceId(16, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (hasValue2) {
            String string2 = obtainStyledAttributes.getString(11);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (hasValue3 && (string = obtainStyledAttributes.getString(21)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(obtainStyledAttributes.getResourceId(10, 0));
        if (obtainStyledAttributes.getBoolean(3, false)) {
            this.f51601l = true;
        }
        if (obtainStyledAttributes.getBoolean(14, false)) {
            iu0.f6400b.setRepeatCount(-1);
        }
        if (obtainStyledAttributes.hasValue(19)) {
            setRepeatMode(obtainStyledAttributes.getInt(19, 1));
        }
        if (obtainStyledAttributes.hasValue(18)) {
            setRepeatCount(obtainStyledAttributes.getInt(18, -1));
        }
        if (obtainStyledAttributes.hasValue(20)) {
            setSpeed(obtainStyledAttributes.getFloat(20, 1.0f));
        }
        if (obtainStyledAttributes.hasValue(6)) {
            setClipToCompositionBounds(obtainStyledAttributes.getBoolean(6, true));
        }
        if (obtainStyledAttributes.hasValue(5)) {
            setClipTextToBoundingBox(obtainStyledAttributes.getBoolean(5, false));
        }
        if (obtainStyledAttributes.hasValue(8)) {
            setDefaultFontFileExtension(obtainStyledAttributes.getString(8));
        }
        setImageAssetsFolder(obtainStyledAttributes.getString(13));
        boolean hasValue4 = obtainStyledAttributes.hasValue(15);
        float f = obtainStyledAttributes.getFloat(15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (hasValue4) {
            hashSet.add(EnumC11597jU0.f50024b);
        }
        iu0.m3579w(f);
        m32225d(obtainStyledAttributes.getBoolean(9, false));
        setApplyingOpacityToLayersEnabled(obtainStyledAttributes.getBoolean(0, false));
        setApplyingShadowToLayersEnabled(obtainStyledAttributes.getBoolean(1, true));
        if (obtainStyledAttributes.hasValue(7)) {
            iu0.m3559a(new XF0("**"), NU0.f10160I, new C9076Hw0(new C13720wU1(AbstractC6490eM.m29040I(obtainStyledAttributes.getResourceId(7, -1), getContext()).getDefaultColor())));
        }
        if (obtainStyledAttributes.hasValue(17)) {
            int i = obtainStyledAttributes.getInt(17, 0);
            setRenderMode(OG1.values()[i >= OG1.values().length ? 0 : i]);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int i2 = obtainStyledAttributes.getInt(2, 0);
            setAsyncUpdates(EnumC0916Ni.values()[i2 >= OG1.values().length ? 0 : i2]);
        }
        setIgnoreDisabledSystemAnimations(obtainStyledAttributes.getBoolean(12, false));
        if (obtainStyledAttributes.hasValue(22)) {
            setUseCompositionFrameRate(obtainStyledAttributes.getBoolean(22, false));
        }
        obtainStyledAttributes.recycle();
    }

    private void setCompositionTask(QU0 qu0) {
        OU0 ou0 = qu0.f12498d;
        IU0 iu0 = this.f51597h;
        if (ou0 != null && iu0 == getDrawable() && iu0.f6399a == ou0.f10912a) {
            return;
        }
        this.f51603n.add(EnumC11597jU0.f50023a);
        this.f51597h.m3562d();
        m32224b();
        qu0.m6040b(this.f51593d);
        qu0.m6039a(this.f51594e);
        this.f51605p = qu0;
    }

    /* renamed from: b */
    public final void m32224b() {
        QU0 qu0 = this.f51605p;
        if (qu0 != null) {
            C11760kU0 c11760kU0 = this.f51593d;
            synchronized (qu0) {
                qu0.f12495a.remove(c11760kU0);
            }
            QU0 qu02 = this.f51605p;
            C11760kU0 c11760kU02 = this.f51594e;
            synchronized (qu02) {
                qu02.f12496b.remove(c11760kU02);
            }
        }
    }

    /* renamed from: d */
    public final void m32225d(boolean z) {
        IU0 iu0 = this.f51597h;
        HashSet hashSet = (HashSet) iu0.f6412n.f7670b;
        JU0 ju0 = JU0.f7178a;
        boolean add = z ? hashSet.add(ju0) : hashSet.remove(ju0);
        if (iu0.f6399a == null || !add) {
            return;
        }
        iu0.m3561c();
    }

    /* renamed from: e */
    public final void m32226e() {
        this.f51603n.add(EnumC11597jU0.f50028f);
        this.f51597h.m3569m();
    }

    /* renamed from: f */
    public final void m32227f(InputStream inputStream, String str) {
        setCompositionTask(AbstractC14206zU0.m36315a(str, new CallableC6414d9(7, inputStream, str), new RunnableC1027PP(inputStream, 26)));
    }

    /* renamed from: g */
    public final void m32228g(ZipInputStream zipInputStream, String str) {
        setCompositionTask(AbstractC14206zU0.m36315a(str, new CallableC6414d9(8, zipInputStream, str), new RunnableC1027PP(zipInputStream, 27)));
    }

    public EnumC0916Ni getAsyncUpdates() {
        EnumC0916Ni enumC0916Ni = this.f51597h.f6394N;
        return enumC0916Ni != null ? enumC0916Ni : EnumC0916Ni.f10390a;
    }

    public boolean getAsyncUpdatesEnabled() {
        EnumC0916Ni enumC0916Ni = this.f51597h.f6394N;
        if (enumC0916Ni == null) {
            enumC0916Ni = EnumC0916Ni.f10390a;
        }
        return enumC0916Ni == EnumC0916Ni.f10391b;
    }

    public boolean getClipTextToBoundingBox() {
        return this.f51597h.f6421w;
    }

    public boolean getClipToCompositionBounds() {
        return this.f51597h.f6414p;
    }

    public C13393uU0 getComposition() {
        Drawable drawable = getDrawable();
        IU0 iu0 = this.f51597h;
        if (drawable == iu0) {
            return iu0.f6399a;
        }
        return null;
    }

    public long getDuration() {
        C13393uU0 composition = getComposition();
        if (composition != null) {
            return (long) composition.m34908b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f51597h.f6400b.f13917h;
    }

    public String getImageAssetsFolder() {
        return this.f51597h.f6406h;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f51597h.f6413o;
    }

    public float getMaxFrame() {
        return this.f51597h.f6400b.m6728b();
    }

    public float getMinFrame() {
        return this.f51597h.f6400b.m6729c();
    }

    public C9975Ym1 getPerformanceTracker() {
        C13393uU0 c13393uU0 = this.f51597h.f6399a;
        if (c13393uU0 != null) {
            return c13393uU0.f58466a;
        }
        return null;
    }

    public float getProgress() {
        return this.f51597h.f6400b.m6727a();
    }

    public OG1 getRenderMode() {
        return this.f51597h.f6423y ? OG1.f10784c : OG1.f10783b;
    }

    public int getRepeatCount() {
        return this.f51597h.f6400b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f51597h.f6400b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f51597h.f6400b.f13913d;
    }

    /* renamed from: h */
    public final void m32229h(String str, String str2) {
        setCompositionTask(AbstractC14206zU0.m36315a(str2, new CallableC13719wU0(getContext(), str, str2, 0), null));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof IU0) {
            boolean z = ((IU0) drawable).f6423y;
            OG1 og1 = OG1.f10784c;
            if ((z ? og1 : OG1.f10783b) == og1) {
                this.f51597h.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        IU0 iu0 = this.f51597h;
        if (drawable2 == iu0) {
            super.invalidateDrawable(iu0);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f51601l) {
            return;
        }
        this.f51597h.m3569m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof C11434iU0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C11434iU0 c11434iU0 = (C11434iU0) parcelable;
        super.onRestoreInstanceState(c11434iU0.getSuperState());
        this.f51598i = c11434iU0.f47134a;
        HashSet hashSet = this.f51603n;
        EnumC11597jU0 enumC11597jU0 = EnumC11597jU0.f50023a;
        if (!hashSet.contains(enumC11597jU0) && !TextUtils.isEmpty(this.f51598i)) {
            setAnimation(this.f51598i);
        }
        this.f51599j = c11434iU0.f47135b;
        if (!hashSet.contains(enumC11597jU0) && (i = this.f51599j) != 0) {
            setAnimation(i);
        }
        if (!hashSet.contains(EnumC11597jU0.f50024b)) {
            this.f51597h.m3579w(c11434iU0.f47136c);
        }
        if (!hashSet.contains(EnumC11597jU0.f50028f) && c11434iU0.f47137d) {
            m32226e();
        }
        if (!hashSet.contains(EnumC11597jU0.f50027e)) {
            setImageAssetsFolder(c11434iU0.f47138e);
        }
        if (!hashSet.contains(EnumC11597jU0.f50025c)) {
            setRepeatMode(c11434iU0.f47139f);
        }
        if (hashSet.contains(EnumC11597jU0.f50026d)) {
            return;
        }
        setRepeatCount(c11434iU0.f47140g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        C11434iU0 c11434iU0 = new C11434iU0(super.onSaveInstanceState());
        c11434iU0.f47134a = this.f51598i;
        c11434iU0.f47135b = this.f51599j;
        IU0 iu0 = this.f51597h;
        SU0 su0 = iu0.f6400b;
        SU0 su02 = iu0.f6400b;
        c11434iU0.f47136c = su0.m6727a();
        if (iu0.isVisible()) {
            z = su02.f13922m;
        } else {
            int i = iu0.f6398R;
            z = i == 2 || i == 3;
        }
        c11434iU0.f47137d = z;
        c11434iU0.f47138e = iu0.f6406h;
        c11434iU0.f47139f = su02.getRepeatMode();
        c11434iU0.f47140g = su02.getRepeatCount();
        return c11434iU0;
    }

    public void setAnimation(final int i) {
        QU0 m36315a;
        this.f51599j = i;
        final String str = null;
        this.f51598i = null;
        if (isInEditMode()) {
            m36315a = new QU0(new CallableC8956Fq0(this, i, 1), true);
        } else if (this.f51602m) {
            Context context = getContext();
            final String m36325k = AbstractC14206zU0.m36325k(i, context);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            m36315a = AbstractC14206zU0.m36315a(m36325k, new Callable() { // from class: yU0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return AbstractC14206zU0.m36320f(context2, i, m36325k);
                }
            }, null);
        } else {
            Context context2 = getContext();
            HashMap hashMap = AbstractC14206zU0.f61845a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            m36315a = AbstractC14206zU0.m36315a(null, new Callable() { // from class: yU0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context22 = (Context) weakReference2.get();
                    if (context22 == null) {
                        context22 = applicationContext2;
                    }
                    return AbstractC14206zU0.m36320f(context22, i, str);
                }
            }, null);
        }
        setCompositionTask(m36315a);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m32227f(new ByteArrayInputStream(str.getBytes()), null);
    }

    public void setAnimationFromUrl(String str) {
        QU0 m36315a;
        int i = 0;
        String str2 = null;
        if (this.f51602m) {
            Context context = getContext();
            HashMap hashMap = AbstractC14206zU0.f61845a;
            String m35202m = AbstractC8323vk.m35202m("url_", str);
            m36315a = AbstractC14206zU0.m36315a(m35202m, new CallableC13719wU0(context, str, m35202m, i), null);
        } else {
            m36315a = AbstractC14206zU0.m36315a(null, new CallableC13719wU0(getContext(), str, str2, i), null);
        }
        setCompositionTask(m36315a);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.f51597h.f6419u = z;
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.f51597h.f6420v = z;
    }

    public void setAsyncUpdates(EnumC0916Ni enumC0916Ni) {
        this.f51597h.f6394N = enumC0916Ni;
    }

    public void setCacheComposition(boolean z) {
        this.f51602m = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        IU0 iu0 = this.f51597h;
        if (z != iu0.f6421w) {
            iu0.f6421w = z;
            iu0.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        IU0 iu0 = this.f51597h;
        if (z != iu0.f6414p) {
            iu0.f6414p = z;
            C0819MC c0819mc = iu0.f6415q;
            if (c0819mc != null) {
                c0819mc.f9224L = z;
            }
            iu0.invalidateSelf();
        }
    }

    public void setComposition(C13393uU0 c13393uU0) {
        IU0 iu0 = this.f51597h;
        iu0.setCallback(this);
        boolean z = true;
        this.f51600k = true;
        ArrayList arrayList = iu0.f6404f;
        SU0 su0 = iu0.f6400b;
        if (iu0.f6399a == c13393uU0) {
            z = false;
        } else {
            iu0.f6393M = true;
            iu0.m3562d();
            iu0.f6399a = c13393uU0;
            iu0.m3561c();
            boolean z2 = su0.f13921l == null;
            su0.f13921l = c13393uU0;
            if (z2) {
                su0.m6735i(Math.max(su0.f13919j, c13393uU0.f58477l), Math.min(su0.f13920k, c13393uU0.f58478m));
            } else {
                su0.m6735i((int) c13393uU0.f58477l, (int) c13393uU0.f58478m);
            }
            float f = su0.f13917h;
            su0.f13917h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            su0.f13916g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            su0.m6734h((int) f);
            su0.m6732f();
            iu0.m3579w(su0.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                HU0 hu0 = (HU0) it.next();
                if (hu0 != null) {
                    hu0.run();
                }
                it.remove();
            }
            arrayList.clear();
            c13393uU0.f58466a.f18809a = iu0.f6417s;
            iu0.m3563e();
            Drawable.Callback callback = iu0.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(iu0);
            }
        }
        if (this.f51601l) {
            iu0.m3569m();
        }
        this.f51600k = false;
        if (getDrawable() != iu0 || z) {
            if (!z) {
                boolean m3567j = iu0.m3567j();
                setImageDrawable(null);
                setImageDrawable(iu0);
                if (m3567j) {
                    iu0.m3571o();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f51604o.iterator();
            while (it2.hasNext()) {
                LottieAnimationViewManager.createViewInstance$lambda$1(((C12249nU0) it2.next()).f53230a, c13393uU0);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        IU0 iu0 = this.f51597h;
        iu0.f6409k = str;
        Xx2 m3566i = iu0.m3566i();
        if (m3566i != null) {
            m3566i.f18153f = str;
        }
    }

    public void setFailureListener(MU0 mu0) {
        this.f51595f = mu0;
    }

    public void setFallbackResource(int i) {
        this.f51596g = i;
    }

    public void setFontAssetDelegate(AbstractC8763Cb0 abstractC8763Cb0) {
        IU0 iu0 = this.f51597h;
        iu0.f6410l = abstractC8763Cb0;
        Xx2 xx2 = iu0.f6407i;
        if (xx2 != null) {
            xx2.f18152e = abstractC8763Cb0;
        }
    }

    public void setFontMap(Map<String, Typeface> map) {
        IU0 iu0 = this.f51597h;
        if (map == iu0.f6408j) {
            return;
        }
        iu0.f6408j = map;
        iu0.invalidateSelf();
    }

    public void setFrame(int i) {
        this.f51597h.m3572p(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.f51597h.f6402d = z;
    }

    public void setImageAssetDelegate(InterfaceC9874Wq0 interfaceC9874Wq0) {
        C0495HS c0495hs = this.f51597h.f6405g;
    }

    public void setImageAssetsFolder(String str) {
        this.f51597h.f6406h = str;
    }

    @Override // p000.C8318vf, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f51599j = 0;
        this.f51598i = null;
        m32224b();
        super.setImageBitmap(bitmap);
    }

    @Override // p000.C8318vf, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f51599j = 0;
        this.f51598i = null;
        m32224b();
        super.setImageDrawable(drawable);
    }

    @Override // p000.C8318vf, android.widget.ImageView
    public void setImageResource(int i) {
        this.f51599j = 0;
        this.f51598i = null;
        m32224b();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.f51597h.f6413o = z;
    }

    public void setMaxFrame(int i) {
        this.f51597h.m3573q(i);
    }

    public void setMaxProgress(float f) {
        IU0 iu0 = this.f51597h;
        C13393uU0 c13393uU0 = iu0.f6399a;
        if (c13393uU0 == null) {
            iu0.f6404f.add(new FU0(iu0, f, 0));
            return;
        }
        SU0 su0 = iu0.f6400b;
        su0.m6735i(su0.f13919j, AbstractC14135z01.m36263f(c13393uU0.f58477l, c13393uU0.f58478m, f));
    }

    public void setMinAndMaxFrame(String str) {
        this.f51597h.m3576t(str);
    }

    public void setMinFrame(int i) {
        this.f51597h.m3577u(i);
    }

    public void setMinProgress(float f) {
        IU0 iu0 = this.f51597h;
        C13393uU0 c13393uU0 = iu0.f6399a;
        if (c13393uU0 == null) {
            iu0.f6404f.add(new FU0(iu0, f, 1));
        } else {
            iu0.m3577u((int) AbstractC14135z01.m36263f(c13393uU0.f58477l, c13393uU0.f58478m, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        IU0 iu0 = this.f51597h;
        if (iu0.f6418t == z) {
            return;
        }
        iu0.f6418t = z;
        C0819MC c0819mc = iu0.f6415q;
        if (c0819mc != null) {
            c0819mc.mo4677q(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        IU0 iu0 = this.f51597h;
        iu0.f6417s = z;
        C13393uU0 c13393uU0 = iu0.f6399a;
        if (c13393uU0 != null) {
            c13393uU0.f58466a.f18809a = z;
        }
    }

    public void setProgress(float f) {
        this.f51603n.add(EnumC11597jU0.f50024b);
        this.f51597h.m3579w(f);
    }

    public void setRenderMode(OG1 og1) {
        IU0 iu0 = this.f51597h;
        iu0.f6422x = og1;
        iu0.m3563e();
    }

    public void setRepeatCount(int i) {
        this.f51603n.add(EnumC11597jU0.f50026d);
        this.f51597h.f6400b.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.f51603n.add(EnumC11597jU0.f50025c);
        this.f51597h.f6400b.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.f51597h.f6403e = z;
    }

    public void setSpeed(float f) {
        this.f51597h.f6400b.f13913d = f;
    }

    public void setTextDelegate(C13832x72 c13832x72) {
        this.f51597h.f6411m = c13832x72;
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.f51597h.f6400b.f13923n = z;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        IU0 iu0;
        if (!this.f51600k && drawable == (iu0 = this.f51597h) && iu0.m3567j()) {
            this.f51601l = false;
            iu0.m3568l();
        } else if (!this.f51600k && (drawable instanceof IU0)) {
            IU0 iu02 = (IU0) drawable;
            if (iu02.m3567j()) {
                iu02.m3568l();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f51597h.m3574r(str);
    }

    public void setMinFrame(String str) {
        this.f51597h.m3578v(str);
    }

    public void setAnimation(String str) {
        QU0 m36315a;
        this.f51598i = str;
        this.f51599j = 0;
        int i = 1;
        if (isInEditMode()) {
            m36315a = new QU0(new CallableC6414d9(6, this, str), true);
        } else {
            String str2 = null;
            if (this.f51602m) {
                Context context = getContext();
                HashMap hashMap = AbstractC14206zU0.f61845a;
                String m35202m = AbstractC8323vk.m35202m("asset_", str);
                m36315a = AbstractC14206zU0.m36315a(m35202m, new CallableC13719wU0(context.getApplicationContext(), str, m35202m, i), null);
            } else {
                Context context2 = getContext();
                HashMap hashMap2 = AbstractC14206zU0.f61845a;
                m36315a = AbstractC14206zU0.m36315a(null, new CallableC13719wU0(context2.getApplicationContext(), str, str2, i), null);
            }
        }
        setCompositionTask(m36315a);
    }
}
