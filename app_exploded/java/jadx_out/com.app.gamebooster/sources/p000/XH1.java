package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class XH1 {

    /* renamed from: g */
    public static XH1 f17549g;

    /* renamed from: a */
    public WeakHashMap f17551a;

    /* renamed from: b */
    public final WeakHashMap f17552b = new WeakHashMap(0);

    /* renamed from: c */
    public TypedValue f17553c;

    /* renamed from: d */
    public boolean f17554d;

    /* renamed from: e */
    public Xx2 f17555e;

    /* renamed from: f */
    public static final PorterDuff.Mode f17548f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h */
    public static final WH1 f17550h = new WH1(6);

    /* renamed from: b */
    public static synchronized XH1 m8178b() {
        XH1 xh1;
        synchronized (XH1.class) {
            try {
                if (f17549g == null) {
                    f17549g = new XH1();
                }
                xh1 = f17549g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xh1;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m8179e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (XH1.class) {
            WH1 wh1 = f17550h;
            wh1.getClass();
            int i2 = (31 + i) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) wh1.get(Integer.valueOf(mode.hashCode() + i2));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            }
        }
        return porterDuffColorFilter;
    }

    /* renamed from: a */
    public final Drawable m8180a(int i, Context context) {
        Drawable drawable;
        if (this.f17553c == null) {
            this.f17553c = new TypedValue();
        }
        TypedValue typedValue = this.f17553c;
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            ST0 st0 = (ST0) this.f17552b.get(context);
            drawable = null;
            if (st0 != null) {
                WeakReference weakReference = (WeakReference) st0.m6720b(j);
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawable = constantState.newDrawable(context.getResources());
                    } else {
                        st0.m6724f(j);
                    }
                }
            }
        }
        if (drawable != null) {
            return drawable;
        }
        LayerDrawable layerDrawable = null;
        if (this.f17555e != null) {
            if (i == 2131230800) {
                layerDrawable = new LayerDrawable(new Drawable[]{m8181c(2131230799, context), m8181c(2131230801, context)});
            } else if (i == 2131230835) {
                layerDrawable = Xx2.m8318M(this, context, 2131165243);
            } else if (i == 2131230834) {
                layerDrawable = Xx2.m8318M(this, context, 2131165244);
            } else if (i == 2131230836) {
                layerDrawable = Xx2.m8318M(this, context, 2131165245);
            }
        }
        if (layerDrawable == null) {
            return layerDrawable;
        }
        layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                if (constantState2 != null) {
                    ST0 st02 = (ST0) this.f17552b.get(context);
                    if (st02 == null) {
                        st02 = new ST0((Object) null);
                        this.f17552b.put(context, st02);
                    }
                    st02.m6723e(j, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawable;
    }

    /* renamed from: c */
    public final synchronized Drawable m8181c(int i, Context context) {
        return m8182d(context, i, false);
    }

    /* renamed from: d */
    public final synchronized Drawable m8182d(Context context, int i, boolean z) {
        Drawable m8180a;
        try {
            if (!this.f17554d) {
                this.f17554d = true;
                Drawable m8181c = m8181c(2131230862, context);
                if (m8181c == null || (!(m8181c instanceof C11158gm2) && !"android.graphics.drawable.VectorDrawable".equals(m8181c.getClass().getName()))) {
                    this.f17554d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            m8180a = m8180a(i, context);
            if (m8180a == null) {
                m8180a = context.getDrawable(i);
            }
            if (m8180a != null) {
                m8180a = m8184g(context, i, z, m8180a);
            }
            if (m8180a != null) {
                AbstractC1493WW.m7952a(m8180a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m8180a;
    }

    /* renamed from: f */
    public final synchronized ColorStateList m8183f(int i, Context context) {
        ColorStateList colorStateList;
        WX1 wx1;
        WeakHashMap weakHashMap = this.f17551a;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (wx1 = (WX1) weakHashMap.get(context)) == null) ? null : (ColorStateList) wx1.m7962c(i);
        if (colorStateList == null) {
            Xx2 xx2 = this.f17555e;
            if (xx2 != null) {
                colorStateList2 = xx2.m8333N(i, context);
            }
            if (colorStateList2 != null) {
                if (this.f17551a == null) {
                    this.f17551a = new WeakHashMap();
                }
                WX1 wx12 = (WX1) this.f17551a.get(context);
                if (wx12 == null) {
                    wx12 = new WX1(0);
                    this.f17551a.put(context, wx12);
                }
                wx12.m7960a(i, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable m8184g(android.content.Context r8, int r9, boolean r10, android.graphics.drawable.Drawable r11) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.XH1.m8184g(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
