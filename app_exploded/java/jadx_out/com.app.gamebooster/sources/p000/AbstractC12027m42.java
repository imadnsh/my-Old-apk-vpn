package p000;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.IBinder;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* renamed from: m42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12027m42 extends CompoundButton {

    /* renamed from: R */
    public static final C7435iv f52076R = new C7435iv("thumbPos", 5, Float.class);

    /* renamed from: S */
    public static final int[] f52077S = {R.attr.state_checked};

    /* renamed from: A */
    public int f52078A;

    /* renamed from: B */
    public int f52079B;

    /* renamed from: C */
    public int f52080C;

    /* renamed from: D */
    public int f52081D;

    /* renamed from: E */
    public int f52082E;

    /* renamed from: F */
    public int f52083F;

    /* renamed from: G */
    public int f52084G;

    /* renamed from: H */
    public boolean f52085H;

    /* renamed from: I */
    public final TextPaint f52086I;

    /* renamed from: J */
    public final ColorStateList f52087J;

    /* renamed from: K */
    public StaticLayout f52088K;

    /* renamed from: L */
    public StaticLayout f52089L;

    /* renamed from: M */
    public final C8348w7 f52090M;

    /* renamed from: N */
    public ObjectAnimator f52091N;

    /* renamed from: O */
    public C8186tf f52092O;

    /* renamed from: P */
    public C11864l42 f52093P;

    /* renamed from: Q */
    public final Rect f52094Q;

    /* renamed from: a */
    public Drawable f52095a;

    /* renamed from: b */
    public ColorStateList f52096b;

    /* renamed from: c */
    public PorterDuff.Mode f52097c;

    /* renamed from: d */
    public boolean f52098d;

    /* renamed from: e */
    public boolean f52099e;

    /* renamed from: f */
    public Drawable f52100f;

    /* renamed from: g */
    public ColorStateList f52101g;

    /* renamed from: h */
    public PorterDuff.Mode f52102h;

    /* renamed from: i */
    public boolean f52103i;

    /* renamed from: j */
    public boolean f52104j;

    /* renamed from: k */
    public int f52105k;

    /* renamed from: l */
    public int f52106l;

    /* renamed from: m */
    public int f52107m;

    /* renamed from: n */
    public boolean f52108n;

    /* renamed from: o */
    public CharSequence f52109o;

    /* renamed from: p */
    public CharSequence f52110p;

    /* renamed from: q */
    public CharSequence f52111q;

    /* renamed from: r */
    public CharSequence f52112r;

    /* renamed from: s */
    public boolean f52113s;

    /* renamed from: t */
    public int f52114t;

    /* renamed from: u */
    public final int f52115u;

    /* renamed from: v */
    public float f52116v;

    /* renamed from: w */
    public float f52117w;

    /* renamed from: x */
    public final VelocityTracker f52118x;

    /* renamed from: y */
    public final int f52119y;

    /* renamed from: z */
    public float f52120z;

    public AbstractC12027m42(Context context) {
        super(context, null, 2130969947);
        int resourceId;
        this.f52096b = null;
        this.f52097c = null;
        this.f52098d = false;
        this.f52099e = false;
        this.f52101g = null;
        this.f52102h = null;
        this.f52103i = false;
        this.f52104j = false;
        this.f52118x = VelocityTracker.obtain();
        this.f52085H = true;
        this.f52094Q = new Rect();
        R92.m6255a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f52086I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = AbstractC10535cw1.f42941w;
        C12555pI1 m33194n = C12555pI1.m33194n(2130969947, 0, context, null, iArr);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        AbstractC13935xn2.m35856p(this, context, iArr, null, typedArray, 2130969947, 0);
        Drawable m33197h = m33194n.m33197h(2);
        this.f52095a = m33197h;
        if (m33197h != null) {
            m33197h.setCallback(this);
        }
        Drawable m33197h2 = m33194n.m33197h(11);
        this.f52100f = m33197h2;
        if (m33197h2 != null) {
            m33197h2.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f52113s = typedArray.getBoolean(3, true);
        this.f52105k = typedArray.getDimensionPixelSize(8, 0);
        this.f52106l = typedArray.getDimensionPixelSize(5, 0);
        this.f52107m = typedArray.getDimensionPixelSize(6, 0);
        this.f52108n = typedArray.getBoolean(4, false);
        ColorStateList m33196f = m33194n.m33196f(9);
        if (m33196f != null) {
            this.f52096b = m33196f;
            this.f52098d = true;
        }
        PorterDuff.Mode m7954c = AbstractC1493WW.m7954c(typedArray.getInt(10, -1), null);
        if (this.f52097c != m7954c) {
            this.f52097c = m7954c;
            this.f52099e = true;
        }
        if (this.f52098d || this.f52099e) {
            m32352a();
        }
        ColorStateList m33196f2 = m33194n.m33196f(12);
        if (m33196f2 != null) {
            this.f52101g = m33196f2;
            this.f52103i = true;
        }
        PorterDuff.Mode m7954c2 = AbstractC1493WW.m7954c(typedArray.getInt(13, -1), null);
        if (this.f52102h != m7954c2) {
            this.f52102h = m7954c2;
            this.f52104j = true;
        }
        if (this.f52103i || this.f52104j) {
            m32353b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId2, AbstractC10535cw1.f42942x);
            ColorStateList colorStateList = (!obtainStyledAttributes.hasValue(3) || (resourceId = obtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = AbstractC6490eM.m29040I(resourceId, context)) == null) ? obtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f52087J = colorStateList;
            } else {
                this.f52087J = getTextColors();
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i = obtainStyledAttributes.getInt(1, -1);
            int i2 = obtainStyledAttributes.getInt(2, -1);
            Typeface typeface = i != 1 ? i != 2 ? i != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (i2 > 0) {
                Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i2) : Typeface.create(typeface, i2);
                setSwitchTypeface(defaultFromStyle);
                int i3 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i2;
                textPaint.setFakeBoldText((i3 & 1) != 0);
                textPaint.setTextSkewX((2 & i3) != 0 ? -0.25f : f2);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                setSwitchTypeface(typeface);
            }
            if (obtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                C8348w7 c8348w7 = new C8348w7();
                c8348w7.f59535a = context2.getResources().getConfiguration().locale;
                this.f52090M = c8348w7;
            } else {
                this.f52090M = null;
            }
            setTextOnInternal(this.f52109o);
            setTextOffInternal(this.f52111q);
            obtainStyledAttributes.recycle();
        }
        new C1370Uf(this).m7381f(null, 2130969947);
        m33194n.m33204p();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f52115u = viewConfiguration.getScaledTouchSlop();
        this.f52119y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m34676b(null, 2130969947);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private C8186tf getEmojiTextViewHelper() {
        if (this.f52092O == null) {
            this.f52092O = new C8186tf(this);
        }
        return this.f52092O;
    }

    private boolean getTargetCheckedState() {
        return this.f52120z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f52120z : this.f52120z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f52100f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f52094Q;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f52095a;
        Rect m7953b = drawable2 != null ? AbstractC1493WW.m7953b(drawable2) : AbstractC1493WW.f16995c;
        return ((((this.f52078A - this.f52080C) - rect.left) - rect.right) - m7953b.left) - m7953b.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f52111q = charSequence;
        TransformationMethod mo28629j0 = ((AbstractC11188gw2) getEmojiTextViewHelper().f57879b.f11278a).mo28629j0(this.f52090M);
        if (mo28629j0 != null) {
            charSequence = mo28629j0.getTransformation(charSequence, this);
        }
        this.f52112r = charSequence;
        this.f52089L = null;
        if (this.f52113s) {
            m32355d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f52109o = charSequence;
        TransformationMethod mo28629j0 = ((AbstractC11188gw2) getEmojiTextViewHelper().f57879b.f11278a).mo28629j0(this.f52090M);
        if (mo28629j0 != null) {
            charSequence = mo28629j0.getTransformation(charSequence, this);
        }
        this.f52110p = charSequence;
        this.f52088K = null;
        if (this.f52113s) {
            m32355d();
        }
    }

    /* renamed from: a */
    public final void m32352a() {
        Drawable drawable = this.f52095a;
        if (drawable != null) {
            if (this.f52098d || this.f52099e) {
                Drawable mutate = drawable.mutate();
                this.f52095a = mutate;
                if (this.f52098d) {
                    mutate.setTintList(this.f52096b);
                }
                if (this.f52099e) {
                    this.f52095a.setTintMode(this.f52097c);
                }
                if (this.f52095a.isStateful()) {
                    this.f52095a.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: b */
    public final void m32353b() {
        Drawable drawable = this.f52100f;
        if (drawable != null) {
            if (this.f52103i || this.f52104j) {
                Drawable mutate = drawable.mutate();
                this.f52100f = mutate;
                if (this.f52103i) {
                    mutate.setTintList(this.f52101g);
                }
                if (this.f52104j) {
                    this.f52100f.setTintMode(this.f52102h);
                }
                if (this.f52100f.isStateful()) {
                    this.f52100f.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: c */
    public final void m32354c() {
        setTextOnInternal(this.f52109o);
        setTextOffInternal(this.f52111q);
        requestLayout();
    }

    /* renamed from: d */
    public final void m32355d() {
        if (this.f52093P == null && ((AbstractC11188gw2) this.f52092O.f57879b.f11278a).mo28626J() && C0972OZ.m5262d()) {
            C0972OZ m5261a = C0972OZ.m5261a();
            int m5264c = m5261a.m5264c();
            if (m5264c == 3 || m5264c == 0) {
                C11864l42 c11864l42 = new C11864l42(this);
                this.f52093P = c11864l42;
                m5261a.m5268h(c11864l42);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        int i3 = this.f52081D;
        int i4 = this.f52082E;
        int i5 = this.f52083F;
        int i6 = this.f52084G;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.f52095a;
        Rect m7953b = drawable != null ? AbstractC1493WW.m7953b(drawable) : AbstractC1493WW.f16995c;
        Drawable drawable2 = this.f52100f;
        Rect rect = this.f52094Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (m7953b != null) {
                int i8 = m7953b.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = m7953b.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = m7953b.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = m7953b.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                    this.f52100f.setBounds(i3, i, i5, i2);
                }
            } else {
                i = i4;
            }
            i2 = i6;
            this.f52100f.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.f52095a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.f52080C + rect.right;
            this.f52095a.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f52095a;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
        Drawable drawable2 = this.f52100f;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f52095a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f52100f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f52078A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f52107m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f52078A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f52107m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC13032sC2.m34171Y(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f52113s;
    }

    public boolean getSplitTrack() {
        return this.f52108n;
    }

    public int getSwitchMinWidth() {
        return this.f52106l;
    }

    public int getSwitchPadding() {
        return this.f52107m;
    }

    public CharSequence getTextOff() {
        return this.f52111q;
    }

    public CharSequence getTextOn() {
        return this.f52109o;
    }

    public Drawable getThumbDrawable() {
        return this.f52095a;
    }

    public final float getThumbPosition() {
        return this.f52120z;
    }

    public int getThumbTextPadding() {
        return this.f52105k;
    }

    public ColorStateList getThumbTintList() {
        return this.f52096b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f52097c;
    }

    public Drawable getTrackDrawable() {
        return this.f52100f;
    }

    public ColorStateList getTrackTintList() {
        return this.f52101g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f52102h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f52095a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f52100f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f52091N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f52091N.end();
        this.f52091N = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f52077S);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f52100f;
        Rect rect = this.f52094Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.f52082E;
        int i2 = this.f52084G;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.f52095a;
        if (drawable != null) {
            if (!this.f52108n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect m7953b = AbstractC1493WW.m7953b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += m7953b.left;
                rect.right -= m7953b.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f52088K : this.f52089L;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.f52086I;
            ColorStateList colorStateList = this.f52087J;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i3 + i4) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f52109o : this.f52111q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int width;
        int i6;
        int i7;
        int i8;
        super.onLayout(z, i, i2, i3, i4);
        int i9 = 0;
        if (this.f52095a != null) {
            Drawable drawable = this.f52100f;
            Rect rect = this.f52094Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect m7953b = AbstractC1493WW.m7953b(this.f52095a);
            i5 = Math.max(0, m7953b.left - rect.left);
            i9 = Math.max(0, m7953b.right - rect.right);
        } else {
            i5 = 0;
        }
        if (getLayoutDirection() == 1) {
            i6 = getPaddingLeft() + i5;
            width = ((this.f52078A + i6) - i5) - i9;
        } else {
            width = (getWidth() - getPaddingRight()) - i9;
            i6 = (width - this.f52078A) + i5 + i9;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i10 = this.f52079B;
            int i11 = height - (i10 / 2);
            i7 = i10 + i11;
            i8 = i11;
        } else if (gravity != 80) {
            i8 = getPaddingTop();
            i7 = this.f52079B + i8;
        } else {
            i7 = getHeight() - getPaddingBottom();
            i8 = i7 - this.f52079B;
        }
        this.f52081D = i6;
        this.f52082E = i8;
        this.f52084G = i7;
        this.f52083F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        if (this.f52113s) {
            StaticLayout staticLayout = this.f52088K;
            TextPaint textPaint = this.f52086I;
            if (staticLayout == null) {
                CharSequence charSequence = this.f52110p;
                this.f52088K = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true);
            }
            if (this.f52089L == null) {
                CharSequence charSequence2 = this.f52112r;
                this.f52089L = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true);
            }
        }
        Drawable drawable = this.f52095a;
        Rect rect = this.f52094Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            i3 = (this.f52095a.getIntrinsicWidth() - rect.left) - rect.right;
            i4 = this.f52095a.getIntrinsicHeight();
        } else {
            i3 = 0;
            i4 = 0;
        }
        this.f52080C = Math.max(this.f52113s ? (this.f52105k * 2) + Math.max(this.f52088K.getWidth(), this.f52089L.getWidth()) : 0, i3);
        Drawable drawable2 = this.f52100f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i5 = this.f52100f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i6 = rect.left;
        int i7 = rect.right;
        Drawable drawable3 = this.f52095a;
        if (drawable3 != null) {
            Rect m7953b = AbstractC1493WW.m7953b(drawable3);
            i6 = Math.max(i6, m7953b.left);
            i7 = Math.max(i7, m7953b.right);
        }
        int max = this.f52085H ? Math.max(this.f52106l, (this.f52080C * 2) + i6 + i7) : this.f52106l;
        int max2 = Math.max(i5, i4);
        this.f52078A = max;
        this.f52079B = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f52109o : this.f52111q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r1 != 3) goto L82;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12027m42.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m34677c(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object obj = this.f52109o;
                if (obj == null) {
                    obj = getResources().getString(2131951653);
                }
                Object obj2 = obj;
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                new C11976ln2(2131362590, CharSequence.class, 64, 30, 2).m2298f(this, obj2);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object obj3 = this.f52111q;
            if (obj3 == null) {
                obj3 = getResources().getString(2131951652);
            }
            Object obj4 = obj3;
            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
            new C11976ln2(2131362590, CharSequence.class, 64, 30, 2).m2298f(this, obj4);
        }
        IBinder windowToken = getWindowToken();
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (windowToken == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f52091N;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (isChecked) {
                f = 1.0f;
            }
            setThumbPosition(f);
            return;
        }
        if (isChecked) {
            f = 1.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f52076R, f);
        this.f52091N = ofFloat;
        ofFloat.setDuration(250L);
        this.f52091N.setAutoCancel(true);
        this.f52091N.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC13032sC2.m34172Z(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m34678d(z);
        setTextOnInternal(this.f52109o);
        setTextOffInternal(this.f52111q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.f52085H = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m34675a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.f52113s != z) {
            this.f52113s = z;
            requestLayout();
            if (z) {
                m32355d();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.f52108n = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.f52106l = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.f52107m = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f52086I;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object obj = this.f52111q;
        if (obj == null) {
            obj = getResources().getString(2131951652);
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        new C11976ln2(2131362590, CharSequence.class, 64, 30, 2).m2298f(this, obj);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object obj = this.f52109o;
        if (obj == null) {
            obj = getResources().getString(2131951653);
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        new C11976ln2(2131362590, CharSequence.class, 64, 30, 2).m2298f(this, obj);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f52095a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f52095a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.f52120z = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(AbstractC12602pe0.m33386y(i, getContext()));
    }

    public void setThumbTextPadding(int i) {
        this.f52105k = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f52096b = colorStateList;
        this.f52098d = true;
        m32352a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f52097c = mode;
        this.f52099e = true;
        m32352a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f52100f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f52100f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(AbstractC12602pe0.m33386y(i, getContext()));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f52101g = colorStateList;
        this.f52103i = true;
        m32353b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f52102h = mode;
        this.f52104j = true;
        m32353b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f52095a || drawable == this.f52100f;
    }
}
