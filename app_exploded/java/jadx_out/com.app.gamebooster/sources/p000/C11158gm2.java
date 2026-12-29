package p000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: gm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11158gm2 extends Xl2 {

    /* renamed from: j */
    public static final PorterDuff.Mode f45819j = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public C10832em2 f45820b;

    /* renamed from: c */
    public PorterDuffColorFilter f45821c;

    /* renamed from: d */
    public ColorFilter f45822d;

    /* renamed from: e */
    public boolean f45823e;

    /* renamed from: f */
    public boolean f45824f;

    /* renamed from: g */
    public final float[] f45825g;

    /* renamed from: h */
    public final Matrix f45826h;

    /* renamed from: i */
    public final Rect f45827i;

    public C11158gm2() {
        this.f45824f = true;
        this.f45825g = new float[9];
        this.f45826h = new Matrix();
        this.f45827i = new Rect();
        C10832em2 c10832em2 = new C10832em2();
        c10832em2.f44391c = null;
        c10832em2.f44392d = f45819j;
        c10832em2.f44390b = new C10669dm2();
        this.f45820b = c10832em2;
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m29838a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f17976a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f45827i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f45822d;
        if (colorFilter == null) {
            colorFilter = this.f45821c;
        }
        Matrix matrix = this.f45826h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f45825g;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || abs4 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        C10832em2 c10832em2 = this.f45820b;
        Bitmap bitmap = c10832em2.f44394f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != c10832em2.f44394f.getHeight()) {
            c10832em2.f44394f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            c10832em2.f44399k = true;
        }
        if (this.f45824f) {
            C10832em2 c10832em22 = this.f45820b;
            if (c10832em22.f44399k || c10832em22.f44395g != c10832em22.f44391c || c10832em22.f44396h != c10832em22.f44392d || c10832em22.f44398j != c10832em22.f44393e || c10832em22.f44397i != c10832em22.f44390b.getRootAlpha()) {
                C10832em2 c10832em23 = this.f45820b;
                c10832em23.f44394f.eraseColor(0);
                Canvas canvas2 = new Canvas(c10832em23.f44394f);
                C10669dm2 c10669dm2 = c10832em23.f44390b;
                c10669dm2.m28909a(c10669dm2.f43612g, C10669dm2.f43605p, canvas2, min, min2);
                C10832em2 c10832em24 = this.f45820b;
                c10832em24.f44395g = c10832em24.f44391c;
                c10832em24.f44396h = c10832em24.f44392d;
                c10832em24.f44397i = c10832em24.f44390b.getRootAlpha();
                c10832em24.f44398j = c10832em24.f44393e;
                c10832em24.f44399k = false;
            }
        } else {
            C10832em2 c10832em25 = this.f45820b;
            c10832em25.f44394f.eraseColor(0);
            Canvas canvas3 = new Canvas(c10832em25.f44394f);
            C10669dm2 c10669dm22 = c10832em25.f44390b;
            c10669dm22.m28909a(c10669dm22.f43612g, C10669dm2.f43605p, canvas3, min, min2);
        }
        C10832em2 c10832em26 = this.f45820b;
        if (c10832em26.f44390b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (c10832em26.f44400l == null) {
                Paint paint2 = new Paint();
                c10832em26.f44400l = paint2;
                paint2.setFilterBitmap(true);
            }
            c10832em26.f44400l.setAlpha(c10832em26.f44390b.getRootAlpha());
            c10832em26.f44400l.setColorFilter(colorFilter);
            paint = c10832em26.f44400l;
        }
        canvas.drawBitmap(c10832em26.f44394f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getAlpha() : this.f45820b.f44390b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f45820b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getColorFilter() : this.f45822d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f17976a != null) {
            return new C10995fm2(this.f17976a.getConstantState());
        }
        this.f45820b.f44389a = getChangingConfigurations();
        return this.f45820b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f45820b.f44390b.f43614i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f45820b.f44390b.f43613h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.isAutoMirrored() : this.f45820b.f44393e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C10832em2 c10832em2 = this.f45820b;
        if (c10832em2 == null) {
            return false;
        }
        C10669dm2 c10669dm2 = c10832em2.f44390b;
        if (c10669dm2.f43619n == null) {
            c10669dm2.f43619n = Boolean.valueOf(c10669dm2.f43612g.mo9048a());
        }
        if (c10669dm2.f43619n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f45820b.f44391c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f45823e && super.mutate() == this) {
            C10832em2 c10832em2 = this.f45820b;
            C10832em2 c10832em22 = new C10832em2();
            c10832em22.f44391c = null;
            c10832em22.f44392d = f45819j;
            if (c10832em2 != null) {
                c10832em22.f44389a = c10832em2.f44389a;
                C10669dm2 c10669dm2 = new C10669dm2(c10832em2.f44390b);
                c10832em22.f44390b = c10669dm2;
                if (c10832em2.f44390b.f43610e != null) {
                    c10669dm2.f43610e = new Paint(c10832em2.f44390b.f43610e);
                }
                if (c10832em2.f44390b.f43609d != null) {
                    c10832em22.f44390b.f43609d = new Paint(c10832em2.f44390b.f43609d);
                }
                c10832em22.f44391c = c10832em2.f44391c;
                c10832em22.f44392d = c10832em2.f44392d;
                c10832em22.f44393e = c10832em2.f44393e;
            }
            this.f45820b = c10832em22;
            this.f45823e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C10832em2 c10832em2 = this.f45820b;
        ColorStateList colorStateList = c10832em2.f44391c;
        if (colorStateList == null || (mode = c10832em2.f44392d) == null) {
            z = false;
        } else {
            this.f45821c = m29838a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        C10669dm2 c10669dm2 = c10832em2.f44390b;
        if (c10669dm2.f43619n == null) {
            c10669dm2.f43619n = Boolean.valueOf(c10669dm2.f43612g.mo9048a());
        }
        if (c10669dm2.f43619n.booleanValue()) {
            boolean mo9049b = c10832em2.f44390b.f43612g.mo9049b(iArr);
            c10832em2.f44399k |= mo9049b;
            if (mo9049b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f45820b.f44390b.getRootAlpha() != i) {
            this.f45820b.f44390b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f45820b.f44393e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f45822d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            AbstractC10379bz0.m10842Y(i, drawable);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        C10832em2 c10832em2 = this.f45820b;
        if (c10832em2.f44391c != colorStateList) {
            c10832em2.f44391c = colorStateList;
            this.f45821c = m29838a(colorStateList, c10832em2.f44392d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        C10832em2 c10832em2 = this.f45820b;
        if (c10832em2.f44392d != mode) {
            c10832em2.f44392d = mode;
            this.f45821c = m29838a(c10832em2.f44391c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        int i3;
        int i4;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C10832em2 c10832em2 = this.f45820b;
        c10832em2.f44390b = new C10669dm2();
        TypedArray m36012P = AbstractC14007yB2.m36012P(resources, theme, attributeSet, AbstractC0492HP.f5741a);
        C10832em2 c10832em22 = this.f45820b;
        C10669dm2 c10669dm2 = c10832em22.f44390b;
        int i5 = !AbstractC14007yB2.m36004H(xmlPullParser, "tintMode") ? -1 : m36012P.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (i5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i5 != 5) {
            if (i5 != 9) {
                switch (i5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c10832em22.f44392d = mode;
        ColorStateList m35997A = AbstractC14007yB2.m35997A(m36012P, xmlPullParser, theme);
        if (m35997A != null) {
            c10832em22.f44391c = m35997A;
        }
        boolean z = c10832em22.f44393e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = m36012P.getBoolean(5, z);
        }
        c10832em22.f44393e = z;
        float f = c10669dm2.f43615j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = m36012P.getFloat(7, f);
        }
        c10669dm2.f43615j = f;
        float f2 = c10669dm2.f43616k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = m36012P.getFloat(8, f2);
        }
        c10669dm2.f43616k = f2;
        if (c10669dm2.f43615j <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new XmlPullParserException(m36012P.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            c10669dm2.f43613h = m36012P.getDimension(3, c10669dm2.f43613h);
            int i7 = 2;
            float dimension = m36012P.getDimension(2, c10669dm2.f43614i);
            c10669dm2.f43614i = dimension;
            if (c10669dm2.f43613h <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                throw new XmlPullParserException(m36012P.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float alpha = c10669dm2.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = m36012P.getFloat(4, alpha);
                }
                c10669dm2.setAlpha(alpha);
                String string = m36012P.getString(0);
                if (string != null) {
                    c10669dm2.f43618m = string;
                    c10669dm2.f43620o.put(string, c10669dm2);
                }
                m36012P.recycle();
                c10832em2.f44389a = getChangingConfigurations();
                int i8 = 1;
                c10832em2.f44399k = true;
                C10832em2 c10832em23 = this.f45820b;
                C10669dm2 c10669dm22 = c10832em23.f44390b;
                ArrayDeque arrayDeque = new ArrayDeque();
                C10179am2 c10179am2 = c10669dm22.f43612g;
                C1969bi c1969bi = c10669dm22.f43620o;
                arrayDeque.push(c10179am2);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z2 = true;
                while (eventType != i8 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
                    if (eventType == i7) {
                        String name = xmlPullParser.getName();
                        C10179am2 c10179am22 = (C10179am2) arrayDeque.peek();
                        i = depth;
                        if ("path".equals(name)) {
                            Zl2 zl2 = new Zl2();
                            zl2.f19565e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            zl2.f19567g = 1.0f;
                            zl2.f19568h = 1.0f;
                            zl2.f19569i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            zl2.f19570j = 1.0f;
                            zl2.f19571k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            zl2.f19572l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            zl2.f19573m = join2;
                            zl2.f19574n = 4.0f;
                            TypedArray m36012P2 = AbstractC14007yB2.m36012P(resources, theme, attributeSet, AbstractC0492HP.f5743c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = m36012P2.getString(0);
                                if (string2 != null) {
                                    zl2.f22768b = string2;
                                }
                                String string3 = m36012P2.getString(2);
                                if (string3 != null) {
                                    zl2.f22767a = AbstractC6490eM.m29096x(string3);
                                }
                                zl2.f19566f = AbstractC14007yB2.m35998B(m36012P2, xmlPullParser, theme, "fillColor", 1);
                                float f3 = zl2.f19568h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f3 = m36012P2.getFloat(12, f3);
                                }
                                zl2.f19568h = f3;
                                int i9 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? m36012P2.getInt(8, -1) : -1;
                                Paint.Cap cap3 = zl2.f19572l;
                                if (i9 == 0) {
                                    cap = cap2;
                                } else if (i9 != 1) {
                                    cap = i9 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                zl2.f19572l = cap;
                                int i10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? m36012P2.getInt(9, -1) : -1;
                                Paint.Join join3 = zl2.f19573m;
                                if (i10 == 0) {
                                    join = join2;
                                } else if (i10 != 1) {
                                    join = i10 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                zl2.f19573m = join;
                                float f4 = zl2.f19574n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f4 = m36012P2.getFloat(10, f4);
                                }
                                zl2.f19574n = f4;
                                zl2.f19564d = AbstractC14007yB2.m35998B(m36012P2, xmlPullParser, theme, "strokeColor", 3);
                                float f5 = zl2.f19567g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f5 = m36012P2.getFloat(11, f5);
                                }
                                zl2.f19567g = f5;
                                float f6 = zl2.f19565e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f6 = m36012P2.getFloat(4, f6);
                                }
                                zl2.f19565e = f6;
                                float f7 = zl2.f19570j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f7 = m36012P2.getFloat(6, f7);
                                }
                                zl2.f19570j = f7;
                                float f8 = zl2.f19571k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f8 = m36012P2.getFloat(7, f8);
                                }
                                zl2.f19571k = f8;
                                float f9 = zl2.f19569i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f9 = m36012P2.getFloat(5, f9);
                                }
                                zl2.f19569i = f9;
                                int i11 = zl2.f22769c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i11 = m36012P2.getInt(13, i11);
                                }
                                zl2.f22769c = i11;
                            }
                            m36012P2.recycle();
                            c10179am22.f20320b.add(zl2);
                            if (zl2.getPathName() != null) {
                                c1969bi.put(zl2.getPathName(), zl2);
                            }
                            c10832em23.f44389a = c10832em23.f44389a;
                            i4 = 1;
                            z2 = false;
                        } else {
                            if ("clip-path".equals(name)) {
                                Yl2 yl2 = new Yl2();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray m36012P3 = AbstractC14007yB2.m36012P(resources, theme, attributeSet, AbstractC0492HP.f5744d);
                                    String string4 = m36012P3.getString(0);
                                    if (string4 != null) {
                                        yl2.f22768b = string4;
                                    }
                                    String string5 = m36012P3.getString(1);
                                    if (string5 != null) {
                                        yl2.f22767a = AbstractC6490eM.m29096x(string5);
                                    }
                                    yl2.f22769c = !AbstractC14007yB2.m36004H(xmlPullParser, "fillType") ? 0 : m36012P3.getInt(2, 0);
                                    m36012P3.recycle();
                                }
                                c10179am22.f20320b.add(yl2);
                                if (yl2.getPathName() != null) {
                                    c1969bi.put(yl2.getPathName(), yl2);
                                }
                                c10832em23.f44389a = c10832em23.f44389a;
                            } else if ("group".equals(name)) {
                                C10179am2 c10179am23 = new C10179am2();
                                TypedArray m36012P4 = AbstractC14007yB2.m36012P(resources, theme, attributeSet, AbstractC0492HP.f5742b);
                                float f10 = c10179am23.f20321c;
                                if (AbstractC14007yB2.m36004H(xmlPullParser, "rotation")) {
                                    f10 = m36012P4.getFloat(5, f10);
                                }
                                c10179am23.f20321c = f10;
                                i4 = 1;
                                c10179am23.f20322d = m36012P4.getFloat(1, c10179am23.f20322d);
                                c10179am23.f20323e = m36012P4.getFloat(2, c10179am23.f20323e);
                                float f11 = c10179am23.f20324f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f11 = m36012P4.getFloat(3, f11);
                                }
                                c10179am23.f20324f = f11;
                                float f12 = c10179am23.f20325g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f12 = m36012P4.getFloat(4, f12);
                                }
                                c10179am23.f20325g = f12;
                                float f13 = c10179am23.f20326h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f13 = m36012P4.getFloat(6, f13);
                                }
                                c10179am23.f20326h = f13;
                                float f14 = c10179am23.f20327i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f14 = m36012P4.getFloat(7, f14);
                                }
                                c10179am23.f20327i = f14;
                                String string6 = m36012P4.getString(0);
                                if (string6 != null) {
                                    c10179am23.f20329k = string6;
                                }
                                c10179am23.m9366c();
                                m36012P4.recycle();
                                c10179am22.f20320b.add(c10179am23);
                                arrayDeque.push(c10179am23);
                                if (c10179am23.getGroupName() != null) {
                                    c1969bi.put(c10179am23.getGroupName(), c10179am23);
                                }
                                c10832em23.f44389a = c10832em23.f44389a;
                            }
                            i4 = 1;
                        }
                        i3 = i4;
                        i2 = 3;
                    } else {
                        i = depth;
                        i2 = i6;
                        i3 = 1;
                        if (eventType == i2 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i6 = i2;
                    i8 = i3;
                    depth = i;
                    i7 = 2;
                }
                if (!z2) {
                    this.f45821c = m29838a(c10832em2.f44391c, c10832em2.f44392d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(m36012P.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(m36012P.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public C11158gm2(C10832em2 c10832em2) {
        this.f45824f = true;
        this.f45825g = new float[9];
        this.f45826h = new Matrix();
        this.f45827i = new Rect();
        this.f45820b = c10832em2;
        this.f45821c = m29838a(c10832em2.f44391c, c10832em2.f44392d);
    }
}
