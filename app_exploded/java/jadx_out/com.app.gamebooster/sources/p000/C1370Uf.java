package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;

/* renamed from: Uf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1370Uf {

    /* renamed from: a */
    public final TextView f15618a;

    /* renamed from: b */
    public C7923pu f15619b;

    /* renamed from: c */
    public C7923pu f15620c;

    /* renamed from: d */
    public C7923pu f15621d;

    /* renamed from: e */
    public C7923pu f15622e;

    /* renamed from: f */
    public C7923pu f15623f;

    /* renamed from: g */
    public C7923pu f15624g;

    /* renamed from: h */
    public C7923pu f15625h;

    /* renamed from: i */
    public final C2033cg f15626i;

    /* renamed from: j */
    public int f15627j = 0;

    /* renamed from: k */
    public int f15628k = -1;

    /* renamed from: l */
    public Typeface f15629l;

    /* renamed from: m */
    public boolean f15630m;

    public C1370Uf(TextView textView) {
        this.f15618a = textView;
        this.f15626i = new C2033cg(textView);
    }

    /* renamed from: c */
    public static C7923pu m7376c(Context context, C7972qf c7972qf, int i) {
        ColorStateList m8183f;
        synchronized (c7972qf) {
            m8183f = c7972qf.f55706a.m8183f(i, context);
        }
        if (m8183f == null) {
            return null;
        }
        C7923pu c7923pu = new C7923pu();
        c7923pu.f55171b = true;
        c7923pu.f55172c = m8183f;
        return c7923pu;
    }

    /* renamed from: a */
    public final void m7377a(Drawable drawable, C7923pu c7923pu) {
        if (drawable == null || c7923pu == null) {
            return;
        }
        C7972qf.m33570e(drawable, c7923pu, this.f15618a.getDrawableState());
    }

    /* renamed from: b */
    public final void m7378b() {
        C7923pu c7923pu = this.f15619b;
        TextView textView = this.f15618a;
        if (c7923pu != null || this.f15620c != null || this.f15621d != null || this.f15622e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m7377a(compoundDrawables[0], this.f15619b);
            m7377a(compoundDrawables[1], this.f15620c);
            m7377a(compoundDrawables[2], this.f15621d);
            m7377a(compoundDrawables[3], this.f15622e);
        }
        if (this.f15623f == null && this.f15624g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m7377a(compoundDrawablesRelative[0], this.f15623f);
        m7377a(compoundDrawablesRelative[2], this.f15624g);
    }

    /* renamed from: d */
    public final ColorStateList m7379d() {
        C7923pu c7923pu = this.f15625h;
        if (c7923pu != null) {
            return (ColorStateList) c7923pu.f55172c;
        }
        return null;
    }

    /* renamed from: e */
    public final PorterDuff.Mode m7380e() {
        C7923pu c7923pu = this.f15625h;
        if (c7923pu != null) {
            return (PorterDuff.Mode) c7923pu.f55173d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final void m7381f(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String str;
        String str2;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        ColorStateList colorStateList;
        int resourceId;
        int i6;
        int resourceId2;
        TextView textView = this.f15618a;
        Context context = textView.getContext();
        C7972qf m33567a = C7972qf.m33567a();
        int[] iArr = AbstractC10535cw1.f42926h;
        C12555pI1 m33194n = C12555pI1.m33194n(i, 0, context, attributeSet, iArr);
        AbstractC13935xn2.m35856p(textView, textView.getContext(), iArr, attributeSet, (TypedArray) m33194n.f54707c, i, 0);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f15619b = m7376c(context, m33567a, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f15620c = m7376c(context, m33567a, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f15621d = m7376c(context, m33567a, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f15622e = m7376c(context, m33567a, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f15623f = m7376c(context, m33567a, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f15624g = m7376c(context, m33567a, typedArray.getResourceId(6, 0));
        }
        m33194n.m33204p();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = AbstractC10535cw1.f42942x;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C12555pI1 c12555pI1 = new C12555pI1(context, obtainStyledAttributes);
            if (z3 || !obtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z2 = obtainStyledAttributes.getBoolean(14, false);
                z = true;
            }
            m7385j(context, c12555pI1);
            str2 = obtainStyledAttributes.hasValue(15) ? obtainStyledAttributes.getString(15) : null;
            str = obtainStyledAttributes.hasValue(13) ? obtainStyledAttributes.getString(13) : null;
            c12555pI1.m33204p();
        } else {
            z = false;
            z2 = false;
            str = null;
            str2 = null;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        C12555pI1 c12555pI12 = new C12555pI1(context, obtainStyledAttributes2);
        if (!z3 && obtainStyledAttributes2.hasValue(14)) {
            z2 = obtainStyledAttributes2.getBoolean(14, false);
            z = true;
        }
        boolean z4 = z2;
        int i7 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes2.hasValue(15)) {
            str2 = obtainStyledAttributes2.getString(15);
        }
        if (obtainStyledAttributes2.hasValue(13)) {
            str = obtainStyledAttributes2.getString(13);
        }
        if (i7 >= 28 && obtainStyledAttributes2.hasValue(0) && obtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        m7385j(context, c12555pI12);
        c12555pI12.m33204p();
        if (!z3 && z) {
            textView.setAllCaps(z4);
        }
        Typeface typeface = this.f15629l;
        if (typeface != null) {
            if (this.f15628k == -1) {
                textView.setTypeface(typeface, this.f15627j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            AbstractC1243Sf.m6769d(textView, str);
        }
        if (str2 != null) {
            AbstractC1179Rf.m6454b(textView, AbstractC1179Rf.m6453a(str2));
        }
        C2033cg c2033cg = this.f15626i;
        Context context2 = c2033cg.f22705h;
        int[] iArr3 = AbstractC10535cw1.f42927i;
        TypedArray obtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = c2033cg.f22704g;
        AbstractC13935xn2.m35856p(textView2, textView2.getContext(), iArr3, attributeSet, obtainStyledAttributes3, i, 0);
        if (obtainStyledAttributes3.hasValue(5)) {
            c2033cg.f22698a = obtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = obtainStyledAttributes3.hasValue(4) ? obtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes3.hasValue(2) ? obtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes3.hasValue(1) ? obtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (!obtainStyledAttributes3.hasValue(3) || (resourceId2 = obtainStyledAttributes3.getResourceId(3, 0)) <= 0) {
            i2 = 0;
        } else {
            TypedArray obtainTypedArray = obtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = obtainTypedArray.length();
            i2 = 0;
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i8 = 0; i8 < length; i8++) {
                    iArr4[i8] = obtainTypedArray.getDimensionPixelSize(i8, -1);
                }
                int[] m11120a = C2033cg.m11120a(iArr4);
                c2033cg.f22702e = m11120a;
                boolean z5 = m11120a.length > 0;
                c2033cg.f22703f = z5;
                if (z5) {
                    c2033cg.f22698a = 1;
                    c2033cg.f22700c = m11120a[0];
                    c2033cg.f22701d = m11120a[r6 - 1];
                    c2033cg.f22699b = -1.0f;
                }
            }
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes3.recycle();
        if (!c2033cg.m11121b()) {
            c2033cg.f22698a = i2;
        } else if (c2033cg.f22698a == 1) {
            if (!c2033cg.f22703f) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i6 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i6 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i6, 112.0f, displayMetrics);
                }
                float f2 = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                if (dimension2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) is less or equal to (0px)");
                }
                if (f2 <= dimension2) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + dimension2 + "px)");
                }
                if (dimension <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) is less or equal to (0px)");
                }
                c2033cg.f22698a = 1;
                c2033cg.f22700c = dimension2;
                c2033cg.f22701d = f2;
                c2033cg.f22699b = dimension;
                c2033cg.f22703f = i2;
            }
            if (c2033cg.m11121b() && c2033cg.f22698a == 1 && (!c2033cg.f22703f || c2033cg.f22702e.length == 0)) {
                int floor = ((int) Math.floor((c2033cg.f22701d - c2033cg.f22700c) / c2033cg.f22699b)) + 1;
                int[] iArr5 = new int[floor];
                for (int i9 = 0; i9 < floor; i9++) {
                    iArr5[i9] = Math.round((i9 * c2033cg.f22699b) + c2033cg.f22700c);
                }
                c2033cg.f22702e = C2033cg.m11120a(iArr5);
            }
        }
        if (c2033cg.f22698a != 0) {
            int[] iArr6 = c2033cg.f22702e;
            if (iArr6.length > 0) {
                if (AbstractC1243Sf.m6766a(textView) != -1.0f) {
                    AbstractC1243Sf.m6767b(textView, Math.round(c2033cg.f22700c), Math.round(c2033cg.f22701d), Math.round(c2033cg.f22699b), 0);
                } else {
                    AbstractC1243Sf.m6768c(textView, iArr6, 0);
                }
            }
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = obtainStyledAttributes4.getResourceId(8, -1);
        Drawable m33571b = resourceId4 != -1 ? m33567a.m33571b(resourceId4, context) : null;
        int resourceId5 = obtainStyledAttributes4.getResourceId(13, -1);
        Drawable m33571b2 = resourceId5 != -1 ? m33567a.m33571b(resourceId5, context) : null;
        int resourceId6 = obtainStyledAttributes4.getResourceId(9, -1);
        Drawable m33571b3 = resourceId6 != -1 ? m33567a.m33571b(resourceId6, context) : null;
        int resourceId7 = obtainStyledAttributes4.getResourceId(6, -1);
        Drawable m33571b4 = resourceId7 != -1 ? m33567a.m33571b(resourceId7, context) : null;
        int resourceId8 = obtainStyledAttributes4.getResourceId(10, -1);
        Drawable m33571b5 = resourceId8 != -1 ? m33567a.m33571b(resourceId8, context) : null;
        int resourceId9 = obtainStyledAttributes4.getResourceId(7, -1);
        Drawable m33571b6 = resourceId9 != -1 ? m33567a.m33571b(resourceId9, context) : null;
        if (m33571b5 != null || m33571b6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (m33571b5 == null) {
                m33571b5 = compoundDrawablesRelative[0];
            }
            if (m33571b2 == null) {
                m33571b2 = compoundDrawablesRelative[1];
            }
            if (m33571b6 == null) {
                m33571b6 = compoundDrawablesRelative[2];
            }
            if (m33571b4 == null) {
                m33571b4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(m33571b5, m33571b2, m33571b6, m33571b4);
        } else if (m33571b != null || m33571b2 != null || m33571b3 != null || m33571b4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (m33571b == null) {
                    m33571b = compoundDrawables[0];
                }
                if (m33571b2 == null) {
                    m33571b2 = compoundDrawables[1];
                }
                if (m33571b3 == null) {
                    m33571b3 = compoundDrawables[2];
                }
                if (m33571b4 == null) {
                    m33571b4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(m33571b, m33571b2, m33571b3, m33571b4);
            } else {
                if (m33571b2 == null) {
                    m33571b2 = compoundDrawablesRelative2[1];
                }
                if (m33571b4 == null) {
                    m33571b4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, m33571b2, compoundDrawablesRelative2[2], m33571b4);
            }
        }
        if (obtainStyledAttributes4.hasValue(11)) {
            if (!obtainStyledAttributes4.hasValue(11) || (resourceId = obtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = AbstractC6490eM.m29040I(resourceId, context)) == null) {
                colorStateList = obtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (obtainStyledAttributes4.hasValue(12)) {
            i3 = -1;
            textView.setCompoundDrawableTintMode(AbstractC1493WW.m7954c(obtainStyledAttributes4.getInt(12, -1), null));
        } else {
            i3 = -1;
        }
        int dimensionPixelSize = obtainStyledAttributes4.getDimensionPixelSize(15, i3);
        int dimensionPixelSize2 = obtainStyledAttributes4.getDimensionPixelSize(18, i3);
        if (obtainStyledAttributes4.hasValue(19)) {
            TypedValue peekValue = obtainStyledAttributes4.peekValue(19);
            if (peekValue == null || peekValue.type != 5) {
                i4 = -1;
                f = obtainStyledAttributes4.getDimensionPixelSize(19, -1);
                i5 = -1;
            } else {
                int i10 = peekValue.data;
                int i11 = i10 & 15;
                f = TypedValue.complexToFloat(i10);
                i5 = i11;
                i4 = -1;
            }
        } else {
            i4 = -1;
            i5 = -1;
            f = -1.0f;
        }
        obtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i4) {
            AbstractC13032sC2.m34163Q(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i4) {
            AbstractC13032sC2.m34164R(textView, dimensionPixelSize2);
        }
        if (f != -1.0f) {
            if (i5 == i4) {
                AbstractC13032sC2.m34165S(textView, (int) f);
            } else if (Build.VERSION.SDK_INT >= 34) {
                AbstractC0201D2.m1450k(textView, i5, f);
            } else {
                AbstractC13032sC2.m34165S(textView, Math.round(TypedValue.applyDimension(i5, f, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    /* renamed from: g */
    public final void m7382g(int i, Context context) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC10535cw1.f42942x);
        C12555pI1 c12555pI1 = new C12555pI1(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f15618a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        m7385j(context, c12555pI1);
        if (obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            AbstractC1243Sf.m6769d(textView, string);
        }
        c12555pI1.m33204p();
        Typeface typeface = this.f15629l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f15627j);
        }
    }

    /* renamed from: h */
    public final void m7383h(ColorStateList colorStateList) {
        if (this.f15625h == null) {
            this.f15625h = new C7923pu();
        }
        C7923pu c7923pu = this.f15625h;
        c7923pu.f55172c = colorStateList;
        c7923pu.f55171b = colorStateList != null;
        this.f15619b = c7923pu;
        this.f15620c = c7923pu;
        this.f15621d = c7923pu;
        this.f15622e = c7923pu;
        this.f15623f = c7923pu;
        this.f15624g = c7923pu;
    }

    /* renamed from: i */
    public final void m7384i(PorterDuff.Mode mode) {
        if (this.f15625h == null) {
            this.f15625h = new C7923pu();
        }
        C7923pu c7923pu = this.f15625h;
        c7923pu.f55173d = mode;
        c7923pu.f55170a = mode != null;
        this.f15619b = c7923pu;
        this.f15620c = c7923pu;
        this.f15621d = c7923pu;
        this.f15622e = c7923pu;
        this.f15623f = c7923pu;
        this.f15624g = c7923pu;
    }

    /* renamed from: j */
    public final void m7385j(Context context, C12555pI1 c12555pI1) {
        String string;
        int i = this.f15627j;
        TypedArray typedArray = (TypedArray) c12555pI1.f54707c;
        this.f15627j = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.f15628k = i3;
            if (i3 != -1) {
                this.f15627j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f15630m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.f15629l = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.f15629l = Typeface.SERIF;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.f15629l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f15629l = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.f15628k;
        int i7 = this.f15627j;
        if (!context.isRestricted()) {
            try {
                Typeface m33199j = c12555pI1.m33199j(i5, this.f15627j, new C1044Pf(this, i6, i7, new WeakReference(this.f15618a)));
                if (m33199j != null) {
                    if (i2 < 28 || this.f15628k == -1) {
                        this.f15629l = m33199j;
                    } else {
                        this.f15629l = AbstractC1307Tf.m7056a(Typeface.create(m33199j, 0), this.f15628k, (this.f15627j & 2) != 0);
                    }
                }
                this.f15630m = this.f15629l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f15629l != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f15628k == -1) {
            this.f15629l = Typeface.create(string, this.f15627j);
        } else {
            this.f15629l = AbstractC1307Tf.m7056a(Typeface.create(string, 0), this.f15628k, (this.f15627j & 2) != 0);
        }
    }
}
