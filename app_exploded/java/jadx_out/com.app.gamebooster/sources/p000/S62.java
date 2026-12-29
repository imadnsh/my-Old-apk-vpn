package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class S62 {

    /* renamed from: a */
    public final ColorStateList f13649a;

    /* renamed from: b */
    public final String f13650b;

    /* renamed from: c */
    public String f13651c;

    /* renamed from: d */
    public final int f13652d;

    /* renamed from: e */
    public final int f13653e;

    /* renamed from: f */
    public final float f13654f;

    /* renamed from: g */
    public final float f13655g;

    /* renamed from: h */
    public final float f13656h;

    /* renamed from: i */
    public final boolean f13657i;

    /* renamed from: j */
    public final float f13658j;

    /* renamed from: k */
    public final ColorStateList f13659k;

    /* renamed from: l */
    public float f13660l;

    /* renamed from: m */
    public final int f13661m;

    /* renamed from: n */
    public boolean f13662n = false;

    /* renamed from: o */
    public boolean f13663o = false;

    /* renamed from: p */
    public Typeface f13664p;

    public S62(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC10535cw1.f42942x);
        this.f13660l = obtainStyledAttributes.getDimension(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f13659k = AbstractC1609YI.m8529k(context, obtainStyledAttributes, 3);
        AbstractC1609YI.m8529k(context, obtainStyledAttributes, 4);
        AbstractC1609YI.m8529k(context, obtainStyledAttributes, 5);
        this.f13652d = obtainStyledAttributes.getInt(2, 0);
        this.f13653e = obtainStyledAttributes.getInt(1, 1);
        int i2 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f13661m = obtainStyledAttributes.getResourceId(i2, 0);
        this.f13650b = obtainStyledAttributes.getString(i2);
        obtainStyledAttributes.getBoolean(14, false);
        this.f13649a = AbstractC1609YI.m8529k(context, obtainStyledAttributes, 6);
        this.f13654f = obtainStyledAttributes.getFloat(7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f13655g = obtainStyledAttributes.getFloat(8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f13656h = obtainStyledAttributes.getFloat(9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, AbstractC9615Rv1.f13504y);
        this.f13657i = obtainStyledAttributes2.hasValue(0);
        this.f13658j = obtainStyledAttributes2.getFloat(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f13651c = obtainStyledAttributes2.getString(obtainStyledAttributes2.hasValue(3) ? 3 : 1);
        obtainStyledAttributes2.recycle();
    }

    /* renamed from: a */
    public final void m6639a() {
        String str;
        Typeface typeface = this.f13664p;
        int i = this.f13652d;
        if (typeface == null && (str = this.f13650b) != null) {
            this.f13664p = Typeface.create(str, i);
        }
        if (this.f13664p == null) {
            int i2 = this.f13653e;
            if (i2 == 1) {
                this.f13664p = Typeface.SANS_SERIF;
            } else if (i2 == 2) {
                this.f13664p = Typeface.SERIF;
            } else if (i2 != 3) {
                this.f13664p = Typeface.DEFAULT;
            } else {
                this.f13664p = Typeface.MONOSPACE;
            }
            this.f13664p = Typeface.create(this.f13664p, i);
        }
    }

    /* renamed from: b */
    public final void m6640b(Context context, AbstractC10216az0 abstractC10216az0) {
        if (!m6641c(context)) {
            m6639a();
        }
        int i = this.f13661m;
        if (i == 0) {
            this.f13662n = true;
        }
        if (this.f13662n) {
            abstractC10216az0.mo6201z(this.f13664p, true);
            return;
        }
        try {
            Q62 q62 = new Q62(this, abstractC10216az0);
            ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
            if (context.isRestricted()) {
                q62.m34378s(-4);
            } else {
                AbstractC10432cI1.m11020a(context, i, new TypedValue(), 0, q62, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f13662n = true;
            abstractC10216az0.mo6200y(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.f13650b, e);
            this.f13662n = true;
            abstractC10216az0.mo6200y(-3);
        }
    }

    /* renamed from: c */
    public final boolean m6641c(Context context) {
        Context context2;
        Typeface m11020a;
        String str;
        Typeface create;
        if (this.f13662n) {
            return true;
        }
        int i = this.f13661m;
        if (i != 0) {
            ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
            Typeface typeface = null;
            if (context.isRestricted()) {
                context2 = context;
                m11020a = null;
            } else {
                context2 = context;
                m11020a = AbstractC10432cI1.m11020a(context2, i, new TypedValue(), 0, null, false, true);
            }
            if (m11020a != null) {
                this.f13664p = m11020a;
                this.f13662n = true;
                return true;
            }
            if (!this.f13663o) {
                this.f13663o = true;
                Resources resources = context2.getResources();
                int i2 = this.f13661m;
                if (i2 != 0 && resources.getResourceTypeName(i2).equals("font")) {
                    try {
                        XmlResourceParser xml = resources.getXml(i2);
                        while (xml.getEventType() != 1) {
                            if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                                TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), AbstractC9885Wv1.f17288b);
                                str = obtainAttributes.getString(7);
                                obtainAttributes.recycle();
                                break;
                            }
                            xml.next();
                        }
                    } catch (Throwable unused) {
                    }
                }
                str = null;
                if (str != null && (create = Typeface.create(str, 0)) != Typeface.DEFAULT) {
                    typeface = Typeface.create(create, this.f13652d);
                }
            }
            if (typeface != null) {
                this.f13664p = typeface;
                this.f13662n = true;
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final void m6642d(Context context, TextPaint textPaint, AbstractC10216az0 abstractC10216az0) {
        m6643e(context, textPaint, abstractC10216az0);
        ColorStateList colorStateList = this.f13659k;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f13649a;
        textPaint.setShadowLayer(this.f13656h, this.f13654f, this.f13655g, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: e */
    public final void m6643e(Context context, TextPaint textPaint, AbstractC10216az0 abstractC10216az0) {
        Typeface typeface;
        if (m6641c(context) && this.f13662n && (typeface = this.f13664p) != null) {
            m6644f(context, textPaint, typeface);
            return;
        }
        m6639a();
        m6644f(context, textPaint, this.f13664p);
        m6640b(context, new R62(this, context, textPaint, abstractC10216az0));
    }

    /* renamed from: f */
    public final void m6644f(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface m4021S = AbstractC0677K8.m4021S(context.getResources().getConfiguration(), typeface);
        if (m4021S != null) {
            typeface = m4021S;
        }
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f13652d;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        textPaint.setTextSize(this.f13660l);
        textPaint.setFontVariationSettings(null);
        textPaint.setFontVariationSettings(this.f13651c);
        if (this.f13657i) {
            textPaint.setLetterSpacing(this.f13658j);
        }
    }
}
