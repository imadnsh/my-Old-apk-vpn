package p000;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: Ic */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0568Ic extends Xl2 implements Animatable {

    /* renamed from: c */
    public final Context f6485c;

    /* renamed from: d */
    public C8277v3 f6486d = null;

    /* renamed from: e */
    public ArrayList f6487e = null;

    /* renamed from: f */
    public final C0368Fc f6488f = new C0368Fc(this);

    /* renamed from: b */
    public final C0439Gc f6484b = new C0439Gc();

    public C0568Ic(Context context, int i) {
        this.f6485c = context;
    }

    @Override // p000.Xl2, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C0439Gc c0439Gc = this.f6484b;
        c0439Gc.f5129a.draw(canvas);
        if (c0439Gc.f5130b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getAlpha() : this.f6484b.f5129a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f6484b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getColorFilter() : this.f6484b.f5129a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f17976a != null) {
            return new C0505Hc(this.f17976a.getConstantState(), 0);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f6484b.f5129a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f6484b.f5129a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.getOpacity() : this.f6484b.f5129a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C0439Gc c0439Gc;
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            c0439Gc = this.f6484b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray m36012P = AbstractC14007yB2.m36012P(resources, theme, attributeSet, AbstractC0492HP.f5745e);
                    int resourceId = m36012P.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C11158gm2 c11158gm2 = new C11158gm2();
                        ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
                        c11158gm2.f17976a = resources.getDrawable(resourceId, theme);
                        new C10995fm2(c11158gm2.f17976a.getConstantState());
                        c11158gm2.f45824f = false;
                        c11158gm2.setCallback(this.f6488f);
                        C11158gm2 c11158gm22 = c0439Gc.f5129a;
                        if (c11158gm22 != null) {
                            c11158gm22.setCallback(null);
                        }
                        c0439Gc.f5129a = c11158gm2;
                    }
                    m36012P.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, AbstractC0492HP.f5746f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f6485c;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        loadAnimator.setTarget(c0439Gc.f5129a.f45820b.f44390b.f43620o.get(string));
                        if (c0439Gc.f5131c == null) {
                            c0439Gc.f5131c = new ArrayList();
                            c0439Gc.f5132d = new C1969bi(0);
                        }
                        c0439Gc.f5131c.add(loadAnimator);
                        c0439Gc.f5132d.put(loadAnimator, string);
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (c0439Gc.f5130b == null) {
            c0439Gc.f5130b = new AnimatorSet();
        }
        c0439Gc.f5130b.playTogether(c0439Gc.f5131c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.isAutoMirrored() : this.f6484b.f5129a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f17976a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f6484b.f5130b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.isStateful() : this.f6484b.f5129a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f6484b.f5129a.setBounds(rect);
        }
    }

    @Override // p000.Xl2, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.setLevel(i) : this.f6484b.f5129a.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f17976a;
        return drawable != null ? drawable.setState(iArr) : this.f6484b.f5129a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f6484b.f5129a.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f6484b.f5129a.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6484b.f5129a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            AbstractC10379bz0.m10842Y(i, drawable);
        } else {
            this.f6484b.f5129a.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            AbstractC10379bz0.m10843Z(drawable, colorStateList);
        } else {
            this.f6484b.f5129a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            AbstractC10379bz0.m10845a0(drawable, mode);
        } else {
            this.f6484b.f5129a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f6484b.f5129a.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C0439Gc c0439Gc = this.f6484b;
        if (c0439Gc.f5130b.isStarted()) {
            return;
        }
        c0439Gc.f5130b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f17976a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f6484b.f5130b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
