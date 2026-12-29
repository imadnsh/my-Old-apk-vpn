package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import p000.A72;
import p000.AbstractC0677K8;
import p000.AbstractC0804Lz;
import p000.AbstractC11623je2;
import p000.AbstractC12602pe0;
import p000.AbstractC13426uh0;
import p000.AbstractC13935xn2;
import p000.AbstractC14007yB2;
import p000.AbstractC1459Vz;
import p000.AbstractC1493WW;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC6490eM;
import p000.AbstractC7547kd;
import p000.AbstractC8101sR;
import p000.AbstractC8978Ga2;
import p000.AbstractC9615Rv1;
import p000.B02;
import p000.C0379Fn;
import p000.C0923Np;
import p000.C0990Op;
import p000.C1102QX;
import p000.C12555pI1;
import p000.C12732qP1;
import p000.C13132sr2;
import p000.C13397uW0;
import p000.C1479WI;
import p000.C1544XI;
import p000.C1634Yf;
import p000.C6505eZ;
import p000.C6570fX;
import p000.C7499ju;
import p000.C7860oz;
import p000.C7972qf;
import p000.C8340w;
import p000.C9504Pu0;
import p000.CS1;
import p000.DS1;
import p000.H02;
import p000.I50;
import p000.InterfaceC0149CG;
import p000.J82;
import p000.K82;
import p000.L82;
import p000.LV1;
import p000.LZ1;
import p000.M82;
import p000.N82;
import p000.P00;
import p000.PW0;
import p000.Q00;
import p000.RW0;
import p000.RunnableC10740eA1;
import p000.S62;
import p000.UJ1;
import p000.Uv2;
import p000.WX0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: D0 */
    public static final int[][] f27172D0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A */
    public ColorStateList f27173A;

    /* renamed from: A0 */
    public boolean f27174A0;

    /* renamed from: B */
    public ColorStateList f27175B;

    /* renamed from: B0 */
    public boolean f27176B0;

    /* renamed from: C */
    public ColorStateList f27177C;

    /* renamed from: C0 */
    public boolean f27178C0;

    /* renamed from: D */
    public boolean f27179D;

    /* renamed from: E */
    public CharSequence f27180E;

    /* renamed from: F */
    public boolean f27181F;

    /* renamed from: G */
    public RW0 f27182G;

    /* renamed from: H */
    public RW0 f27183H;

    /* renamed from: I */
    public StateListDrawable f27184I;

    /* renamed from: J */
    public boolean f27185J;

    /* renamed from: K */
    public RW0 f27186K;

    /* renamed from: L */
    public RW0 f27187L;

    /* renamed from: M */
    public DS1 f27188M;

    /* renamed from: N */
    public boolean f27189N;

    /* renamed from: O */
    public final int f27190O;

    /* renamed from: P */
    public int f27191P;

    /* renamed from: Q */
    public int f27192Q;

    /* renamed from: R */
    public int f27193R;

    /* renamed from: S */
    public int f27194S;

    /* renamed from: T */
    public int f27195T;

    /* renamed from: U */
    public int f27196U;

    /* renamed from: V */
    public int f27197V;

    /* renamed from: W */
    public final Rect f27198W;

    /* renamed from: a */
    public final FrameLayout f27199a;

    /* renamed from: a0 */
    public final Rect f27200a0;

    /* renamed from: b */
    public final LZ1 f27201b;

    /* renamed from: b0 */
    public final RectF f27202b0;

    /* renamed from: c */
    public final Q00 f27203c;

    /* renamed from: c0 */
    public Typeface f27204c0;

    /* renamed from: d */
    public final int f27205d;

    /* renamed from: d0 */
    public ColorDrawable f27206d0;

    /* renamed from: e */
    public EditText f27207e;

    /* renamed from: e0 */
    public int f27208e0;

    /* renamed from: f */
    public CharSequence f27209f;

    /* renamed from: f0 */
    public final LinkedHashSet f27210f0;

    /* renamed from: g */
    public int f27211g;

    /* renamed from: g0 */
    public ColorDrawable f27212g0;

    /* renamed from: h */
    public int f27213h;

    /* renamed from: h0 */
    public int f27214h0;

    /* renamed from: i */
    public int f27215i;

    /* renamed from: i0 */
    public Drawable f27216i0;

    /* renamed from: j */
    public int f27217j;

    /* renamed from: j0 */
    public ColorStateList f27218j0;

    /* renamed from: k */
    public final C9504Pu0 f27219k;

    /* renamed from: k0 */
    public ColorStateList f27220k0;

    /* renamed from: l */
    public boolean f27221l;

    /* renamed from: l0 */
    public int f27222l0;

    /* renamed from: m */
    public int f27223m;

    /* renamed from: m0 */
    public int f27224m0;

    /* renamed from: n */
    public boolean f27225n;

    /* renamed from: n0 */
    public int f27226n0;

    /* renamed from: o */
    public M82 f27227o;

    /* renamed from: o0 */
    public ColorStateList f27228o0;

    /* renamed from: p */
    public C1634Yf f27229p;

    /* renamed from: p0 */
    public int f27230p0;

    /* renamed from: q */
    public int f27231q;

    /* renamed from: q0 */
    public int f27232q0;

    /* renamed from: r */
    public int f27233r;

    /* renamed from: r0 */
    public int f27234r0;

    /* renamed from: s */
    public CharSequence f27235s;

    /* renamed from: s0 */
    public int f27236s0;

    /* renamed from: t */
    public boolean f27237t;

    /* renamed from: t0 */
    public int f27238t0;

    /* renamed from: u */
    public C1634Yf f27239u;

    /* renamed from: u0 */
    public int f27240u0;

    /* renamed from: v */
    public ColorStateList f27241v;

    /* renamed from: v0 */
    public boolean f27242v0;

    /* renamed from: w */
    public int f27243w;

    /* renamed from: w0 */
    public final C7860oz f27244w0;

    /* renamed from: x */
    public I50 f27245x;

    /* renamed from: x0 */
    public boolean f27246x0;

    /* renamed from: y */
    public I50 f27247y;

    /* renamed from: y0 */
    public boolean f27248y0;

    /* renamed from: z */
    public ColorStateList f27249z;

    /* renamed from: z0 */
    public ValueAnimator f27250z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 2130970053, 2132018312), attributeSet, 2130970053);
        this.f27211g = -1;
        this.f27213h = -1;
        this.f27215i = -1;
        this.f27217j = -1;
        this.f27219k = new C9504Pu0(this);
        this.f27227o = new C12732qP1(8);
        this.f27198W = new Rect();
        this.f27200a0 = new Rect();
        this.f27202b0 = new RectF();
        this.f27210f0 = new LinkedHashSet();
        C7860oz c7860oz = new C7860oz(this);
        this.f27244w0 = c7860oz;
        this.f27178C0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f27199a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = AbstractC7547kd.f51027a;
        c7860oz.f54466R = linearInterpolator;
        c7860oz.m33117j(false);
        c7860oz.f54465Q = linearInterpolator;
        c7860oz.m33117j(false);
        if (c7860oz.f54487g != 8388659) {
            c7860oz.f54487g = 8388659;
            c7860oz.m33117j(false);
        }
        C12555pI1 m29066h0 = AbstractC6490eM.m29066h0(context2, attributeSet, AbstractC9615Rv1.f13478K, 2130970053, 2132018312, 22, 20, 40, 45, 50);
        LZ1 lz1 = new LZ1(this, m29066h0);
        this.f27201b = lz1;
        TypedArray typedArray = (TypedArray) m29066h0.f54707c;
        this.f27179D = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.f27248y0 = typedArray.getBoolean(47, true);
        this.f27246x0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.f27188M = DS1.m1516g(context2, attributeSet, 2130970053, 2132018312).m1190a();
        this.f27190O = context2.getResources().getDimensionPixelOffset(2131166254);
        this.f27192Q = typedArray.getDimensionPixelOffset(9, 0);
        this.f27205d = getResources().getDimensionPixelSize(2131165880);
        this.f27194S = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(2131166255));
        this.f27195T = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(2131166256));
        this.f27193R = this.f27194S;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        CS1 m1519k = this.f27188M.m1519k();
        if (dimension >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m1519k.f1904e = new C8340w(dimension);
        }
        if (dimension2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m1519k.f1905f = new C8340w(dimension2);
        }
        if (dimension3 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m1519k.f1906g = new C8340w(dimension3);
        }
        if (dimension4 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m1519k.f1907h = new C8340w(dimension4);
        }
        this.f27188M = m1519k.m1190a();
        ColorStateList m8528j = AbstractC1609YI.m8528j(context2, m29066h0, 7);
        if (m8528j != null) {
            int defaultColor = m8528j.getDefaultColor();
            this.f27230p0 = defaultColor;
            this.f27197V = defaultColor;
            if (m8528j.isStateful()) {
                this.f27232q0 = m8528j.getColorForState(new int[]{-16842910}, -1);
                this.f27234r0 = m8528j.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f27236s0 = m8528j.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f27234r0 = this.f27230p0;
                ColorStateList m29040I = AbstractC6490eM.m29040I(2131100736, context2);
                this.f27232q0 = m29040I.getColorForState(new int[]{-16842910}, -1);
                this.f27236s0 = m29040I.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f27197V = 0;
            this.f27230p0 = 0;
            this.f27232q0 = 0;
            this.f27234r0 = 0;
            this.f27236s0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList m33196f = m29066h0.m33196f(1);
            this.f27220k0 = m33196f;
            this.f27218j0 = m33196f;
        }
        ColorStateList m8528j2 = AbstractC1609YI.m8528j(context2, m29066h0, 14);
        this.f27226n0 = typedArray.getColor(14, 0);
        this.f27222l0 = context2.getColor(2131100763);
        this.f27238t0 = context2.getColor(2131100764);
        this.f27224m0 = context2.getColor(2131100767);
        if (m8528j2 != null) {
            setBoxStrokeColorStateList(m8528j2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(AbstractC1609YI.m8528j(context2, m29066h0, 15));
        }
        if (typedArray.getResourceId(50, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(50, 0));
        }
        this.f27175B = m29066h0.m33196f(24);
        this.f27177C = m29066h0.m33196f(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i = typedArray.getInt(34, 1);
        boolean z = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z2 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(58, 0);
        CharSequence text3 = typedArray.getText(57);
        boolean z3 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.f27233r = typedArray.getResourceId(22, 0);
        this.f27231q = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i);
        setCounterOverflowTextAppearance(this.f27231q);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f27233r);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(m29066h0.m33196f(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(m29066h0.m33196f(46));
        }
        if (typedArray.hasValue(51)) {
            setHintTextColor(m29066h0.m33196f(51));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(m29066h0.m33196f(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(m29066h0.m33196f(21));
        }
        if (typedArray.hasValue(59)) {
            setPlaceholderTextColor(m29066h0.m33196f(59));
        }
        Q00 q00 = new Q00(this, m29066h0);
        this.f27203c = q00;
        boolean z4 = typedArray.getBoolean(0, true);
        setHintMaxLines(typedArray.getInt(49, 1));
        m29066h0.m33204p();
        setImportantForAccessibility(2);
        setImportantForAutofill(1);
        frameLayout.addView(lz1);
        frameLayout.addView(q00);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f27207e;
        if (!(editText instanceof AutoCompleteTextView) || H02.m2904C(editText)) {
            return this.f27182G;
        }
        EditText editText2 = this.f27207e;
        int m4369Y = LV1.m4369Y(editText2.getContext(), AbstractC0677K8.m4033j0(2130968880, editText2));
        int i = this.f27191P;
        int[][] iArr = f27172D0;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            RW0 rw0 = this.f27182G;
            int i2 = this.f27197V;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{LV1.m4357M(0.1f, m4369Y, i2), i2}), rw0, rw0);
        }
        Context context = getContext();
        RW0 rw02 = this.f27182G;
        int m4369Y2 = LV1.m4369Y(context, AbstractC0677K8.m4035k0(context, 2130968922, "TextInputLayout"));
        RW0 rw03 = new RW0(rw02.m6409i());
        int m4357M = LV1.m4357M(0.1f, m4369Y, m4369Y2);
        rw03.m6417q(new ColorStateList(iArr, new int[]{m4357M, 0}));
        rw03.setTint(m4369Y2);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{m4357M, m4369Y2});
        RW0 rw04 = new RW0(rw02.m6409i());
        rw04.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, rw03, rw04), rw02});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f27184I == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f27184I = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f27184I.addState(new int[0], m16461h(false));
        }
        return this.f27184I;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f27183H == null) {
            this.f27183H = m16461h(true);
        }
        return this.f27183H;
    }

    /* renamed from: m */
    public static void m16453m(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m16453m((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f27207e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f27207e = editText;
        int i = this.f27211g;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.f27215i);
        }
        int i2 = this.f27213h;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.f27217j);
        }
        this.f27185J = false;
        m16464k();
        setTextInputAccessibilityDelegate(new L82(this));
        Typeface typeface = this.f27207e.getTypeface();
        C7860oz c7860oz = this.f27244w0;
        c7860oz.m33121n(typeface);
        float textSize = this.f27207e.getTextSize();
        if (c7860oz.f54489h != textSize) {
            c7860oz.f54489h = textSize;
            c7860oz.m33117j(false);
        }
        float letterSpacing = this.f27207e.getLetterSpacing();
        if (c7860oz.f54472X != letterSpacing) {
            c7860oz.f54472X = letterSpacing;
            c7860oz.m33117j(false);
        }
        int gravity = this.f27207e.getGravity();
        int i3 = (gravity & (-113)) | 48;
        if (c7860oz.f54487g != i3) {
            c7860oz.f54487g = i3;
            c7860oz.m33117j(false);
        }
        if (c7860oz.f54485f != gravity) {
            c7860oz.f54485f = gravity;
            c7860oz.m33117j(false);
        }
        this.f27240u0 = editText.getMinimumHeight();
        this.f27207e.addTextChangedListener(new J82(this, editText));
        if (this.f27218j0 == null) {
            this.f27218j0 = this.f27207e.getHintTextColors();
        }
        if (this.f27179D) {
            if (TextUtils.isEmpty(this.f27180E)) {
                CharSequence hint = this.f27207e.getHint();
                this.f27209f = hint;
                setHint(hint);
                this.f27207e.setHint((CharSequence) null);
            }
            this.f27181F = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m16470r();
        }
        if (this.f27229p != null) {
            m16468p(this.f27207e.getText());
        }
        m16472t();
        this.f27219k.m5747b();
        this.f27201b.bringToFront();
        Q00 q00 = this.f27203c;
        q00.bringToFront();
        Iterator it = this.f27210f0.iterator();
        while (it.hasNext()) {
            ((P00) it.next()).m5484a(this);
        }
        q00.m5811n();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m16475w(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f27180E)) {
            return;
        }
        this.f27180E = charSequence;
        C7860oz c7860oz = this.f27244w0;
        if (charSequence == null || !TextUtils.equals(c7860oz.f54450B, charSequence)) {
            c7860oz.f54450B = charSequence;
            c7860oz.f54451C = null;
            c7860oz.m33117j(false);
        }
        if (this.f27242v0) {
            return;
        }
        m16465l();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f27237t == z) {
            return;
        }
        if (z) {
            C1634Yf c1634Yf = this.f27239u;
            if (c1634Yf != null) {
                this.f27199a.addView(c1634Yf);
                this.f27239u.setVisibility(0);
            }
        } else {
            C1634Yf c1634Yf2 = this.f27239u;
            if (c1634Yf2 != null) {
                c1634Yf2.setVisibility(8);
            }
            this.f27239u = null;
        }
        this.f27237t = z;
    }

    /* renamed from: a */
    public final void m16454a() {
        if (this.f27207e == null || this.f27191P != 1) {
            return;
        }
        if (getHintMaxLines() != 1) {
            EditText editText = this.f27207e;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.f27244w0.m33114f() + this.f27205d), this.f27207e.getPaddingEnd(), getResources().getDimensionPixelSize(2131166055));
        } else if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
            EditText editText2 = this.f27207e;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(2131166058), this.f27207e.getPaddingEnd(), getResources().getDimensionPixelSize(2131166057));
        } else if (AbstractC1609YI.m8539u(getContext())) {
            EditText editText3 = this.f27207e;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(2131166056), this.f27207e.getPaddingEnd(), getResources().getDimensionPixelSize(2131166055));
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f27199a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        m16474v();
        setEditText((EditText) view);
    }

    /* renamed from: b */
    public final void m16455b(float f) {
        C7860oz c7860oz = this.f27244w0;
        if (c7860oz.f54477b == f) {
            return;
        }
        int i = 2;
        if (this.f27250z0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f27250z0 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC8978Ga2.m2693e0(getContext(), 2130969606, AbstractC7547kd.f51028b));
            this.f27250z0.setDuration(AbstractC8978Ga2.m2691d0(getContext(), 2130969596, 167));
            this.f27250z0.addUpdateListener(new C0923Np(this, i));
        }
        this.f27250z0.setFloatValues(c7860oz.f54477b, f);
        this.f27250z0.start();
    }

    /* renamed from: c */
    public final void m16456c() {
        int i;
        int i2;
        RW0 rw0 = this.f27182G;
        if (rw0 == null) {
            return;
        }
        DS1 m6409i = rw0.m6409i();
        DS1 ds1 = this.f27188M;
        if (m6409i != ds1) {
            this.f27182G.setShapeAppearanceModel(ds1);
        }
        if (this.f27191P == 2 && (i = this.f27193R) > -1 && (i2 = this.f27196U) != 0) {
            RW0 rw02 = this.f27182G;
            rw02.f13172b.f11622j = i;
            rw02.invalidateSelf();
            ColorStateList valueOf = ColorStateList.valueOf(i2);
            PW0 pw0 = rw02.f13172b;
            if (pw0.f11616d != valueOf) {
                pw0.f11616d = valueOf;
                rw02.onStateChange(rw02.getState());
            }
        }
        int i3 = this.f27197V;
        if (this.f27191P == 1) {
            Context context = getContext();
            TypedValue m4026f0 = AbstractC0677K8.m4026f0(2130968922, context);
            Integer valueOf2 = m4026f0 != null ? Integer.valueOf(LV1.m4369Y(context, m4026f0)) : null;
            i3 = AbstractC1459Vz.m7802c(this.f27197V, valueOf2 != null ? valueOf2.intValue() : 0);
        }
        this.f27197V = i3;
        this.f27182G.m6417q(ColorStateList.valueOf(i3));
        RW0 rw03 = this.f27186K;
        if (rw03 != null && this.f27187L != null) {
            if (this.f27193R > -1 && this.f27196U != 0) {
                rw03.m6417q(this.f27207e.isFocused() ? ColorStateList.valueOf(this.f27222l0) : ColorStateList.valueOf(this.f27196U));
                this.f27187L.m6417q(ColorStateList.valueOf(this.f27196U));
            }
            invalidate();
        }
        m16473u();
    }

    /* renamed from: d */
    public final Rect m16457d(Rect rect) {
        if (this.f27207e == null) {
            throw new IllegalStateException();
        }
        boolean z = getLayoutDirection() == 1;
        int i = rect.bottom;
        Rect rect2 = this.f27200a0;
        rect2.bottom = i;
        int i2 = this.f27191P;
        if (i2 == 1) {
            rect2.left = m16462i(rect.left, z);
            rect2.top = rect.top + this.f27192Q;
            rect2.right = m16463j(rect.right, z);
            return rect2;
        }
        if (i2 != 2) {
            rect2.left = m16462i(rect.left, z);
            rect2.top = getPaddingTop();
            rect2.right = m16463j(rect.right, z);
            return rect2;
        }
        rect2.left = this.f27207e.getPaddingLeft() + rect.left;
        rect2.top = rect.top - m16458e();
        rect2.right = rect.right - this.f27207e.getPaddingRight();
        return rect2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f27207e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f27209f != null) {
            boolean z = this.f27181F;
            this.f27181F = false;
            CharSequence hint = editText.getHint();
            this.f27207e.setHint(this.f27209f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f27207e.setHint(hint);
                this.f27181F = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.f27199a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.f27207e) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f27176B0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f27176B0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        RW0 rw0;
        Canvas canvas2 = canvas;
        super.draw(canvas);
        boolean z = this.f27179D;
        C7860oz c7860oz = this.f27244w0;
        if (z) {
            TextPaint textPaint = c7860oz.f54463O;
            RectF rectF = c7860oz.f54483e;
            int save = canvas2.save();
            if (c7860oz.f54451C != null && rectF.width() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && rectF.height() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                textPaint.setTextSize(c7860oz.f54455G);
                float f = c7860oz.f54502q;
                float f2 = c7860oz.f54503r;
                float f3 = c7860oz.f54454F;
                if (f3 != 1.0f) {
                    canvas2.scale(f3, f3, f, f2);
                }
                if ((c7860oz.f54484e0 > 1 || c7860oz.f54486f0 > 1) && !c7860oz.f54452D && c7860oz.m33122o()) {
                    float lineStart = c7860oz.f54502q - c7860oz.f54474Z.getLineStart(0);
                    int alpha = textPaint.getAlpha();
                    canvas2.translate(lineStart, f2);
                    float f4 = alpha;
                    textPaint.setAlpha((int) (c7860oz.f54480c0 * f4));
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 31) {
                        float f5 = c7860oz.f54456H;
                        float f6 = c7860oz.f54457I;
                        float f7 = c7860oz.f54458J;
                        int i2 = c7860oz.f54459K;
                        textPaint.setShadowLayer(f5, f6, f7, AbstractC1459Vz.m7804e(i2, (textPaint.getAlpha() * Color.alpha(i2)) / 255));
                    }
                    c7860oz.f54474Z.draw(canvas2);
                    textPaint.setAlpha((int) (c7860oz.f54478b0 * f4));
                    if (i >= 31) {
                        float f8 = c7860oz.f54456H;
                        float f9 = c7860oz.f54457I;
                        float f10 = c7860oz.f54458J;
                        int i3 = c7860oz.f54459K;
                        textPaint.setShadowLayer(f8, f9, f10, AbstractC1459Vz.m7804e(i3, (Color.alpha(i3) * textPaint.getAlpha()) / 255));
                    }
                    int lineBaseline = c7860oz.f54474Z.getLineBaseline(0);
                    CharSequence charSequence = c7860oz.f54482d0;
                    float f11 = lineBaseline;
                    canvas2.drawText(charSequence, 0, charSequence.length(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, textPaint);
                    if (i >= 31) {
                        textPaint.setShadowLayer(c7860oz.f54456H, c7860oz.f54457I, c7860oz.f54458J, c7860oz.f54459K);
                    }
                    String trim = c7860oz.f54482d0.toString().trim();
                    if (trim.endsWith("…")) {
                        trim = trim.substring(0, trim.length() - 1);
                    }
                    String str = trim;
                    textPaint.setAlpha(alpha);
                    canvas2 = canvas;
                    canvas2.drawText(str, 0, Math.min(c7860oz.f54474Z.getLineEnd(0), str.length()), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, (Paint) textPaint);
                } else {
                    canvas2.translate(f, f2);
                    c7860oz.f54474Z.draw(canvas2);
                }
                canvas2.restoreToCount(save);
            }
        }
        if (this.f27187L == null || (rw0 = this.f27186K) == null) {
            return;
        }
        rw0.draw(canvas2);
        if (this.f27207e.isFocused()) {
            Rect bounds = this.f27187L.getBounds();
            Rect bounds2 = this.f27186K.getBounds();
            float f12 = c7860oz.f54477b;
            int centerX = bounds2.centerX();
            bounds.left = AbstractC7547kd.m32017c(f12, centerX, bounds2.left);
            bounds.right = AbstractC7547kd.m32017c(f12, centerX, bounds2.right);
            this.f27187L.draw(canvas2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.f27174A0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f27174A0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            oz r3 = r4.f27244w0
            if (r3 == 0) goto L2f
            r3.f54461M = r1
            android.content.res.ColorStateList r1 = r3.f54495k
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.f54493j
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.m33117j(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.f27207e
            if (r3 == 0) goto L45
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L41
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L41
            goto L42
        L41:
            r0 = r2
        L42:
            r4.m16475w(r0, r2)
        L45:
            r4.m16472t()
            r4.m16478z()
            if (r1 == 0) goto L50
            r4.invalidate()
        L50:
            r4.f27174A0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    /* renamed from: e */
    public final int m16458e() {
        if (this.f27179D) {
            int i = this.f27191P;
            C7860oz c7860oz = this.f27244w0;
            if (i == 0) {
                return (int) c7860oz.m33114f();
            }
            if (i == 2) {
                if (getHintMaxLines() == 1) {
                    return (int) (c7860oz.m33114f() / 2.0f);
                }
                float m33114f = c7860oz.m33114f();
                TextPaint textPaint = c7860oz.f54464P;
                textPaint.setTextSize(c7860oz.f54491i);
                textPaint.setTypeface(c7860oz.f54504s);
                textPaint.setLetterSpacing(c7860oz.f54471W);
                return Math.max(0, (int) (m33114f - ((-textPaint.ascent()) / 2.0f)));
            }
        }
        return 0;
    }

    /* renamed from: f */
    public final I50 m16459f() {
        I50 i50 = new I50();
        i50.f22669c = AbstractC8978Ga2.m2691d0(getContext(), 2130969598, 87);
        i50.f22670d = AbstractC8978Ga2.m2693e0(getContext(), 2130969608, AbstractC7547kd.f51027a);
        return i50;
    }

    /* renamed from: g */
    public final boolean m16460g() {
        return this.f27179D && !TextUtils.isEmpty(this.f27180E) && (this.f27182G instanceof C1544XI);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f27207e;
        if (editText == null) {
            return super.getBaseline();
        }
        return m16458e() + getPaddingTop() + editText.getBaseline();
    }

    public RW0 getBoxBackground() {
        int i = this.f27191P;
        if (i == 1 || i == 2) {
            return this.f27182G;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f27197V;
    }

    public int getBoxBackgroundMode() {
        return this.f27191P;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f27192Q;
    }

    public float getBoxCornerRadiusBottomEnd() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f27202b0;
        return layoutDirection == 1 ? this.f27188M.f2685h.mo1136a(rectF) : this.f27188M.f2684g.mo1136a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f27202b0;
        return layoutDirection == 1 ? this.f27188M.f2684g.mo1136a(rectF) : this.f27188M.f2685h.mo1136a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f27202b0;
        return layoutDirection == 1 ? this.f27188M.f2682e.mo1136a(rectF) : this.f27188M.f2683f.mo1136a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f27202b0;
        return layoutDirection == 1 ? this.f27188M.f2683f.mo1136a(rectF) : this.f27188M.f2682e.mo1136a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f27226n0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f27228o0;
    }

    public int getBoxStrokeWidth() {
        return this.f27194S;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f27195T;
    }

    public int getCounterMaxLength() {
        return this.f27223m;
    }

    public CharSequence getCounterOverflowDescription() {
        C1634Yf c1634Yf;
        if (this.f27221l && this.f27225n && (c1634Yf = this.f27229p) != null) {
            return c1634Yf.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f27173A;
    }

    public ColorStateList getCounterTextColor() {
        return this.f27249z;
    }

    public ColorStateList getCursorColor() {
        return this.f27175B;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f27177C;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f27218j0;
    }

    public EditText getEditText() {
        return this.f27207e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f27203c.f12128g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f27203c.f12128g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f27203c.f12134m;
    }

    public int getEndIconMode() {
        return this.f27203c.f12130i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f27203c.f12135n;
    }

    public CheckableImageButton getEndIconView() {
        return this.f27203c.f12128g;
    }

    public CharSequence getError() {
        C9504Pu0 c9504Pu0 = this.f27219k;
        if (c9504Pu0.f12019q) {
            return c9504Pu0.f12018p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f27219k.f12022t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f27219k.f12021s;
    }

    public int getErrorCurrentTextColors() {
        C1634Yf c1634Yf = this.f27219k.f12020r;
        if (c1634Yf != null) {
            return c1634Yf.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f27203c.f12124c.getDrawable();
    }

    public CharSequence getHelperText() {
        C9504Pu0 c9504Pu0 = this.f27219k;
        if (c9504Pu0.f12026x) {
            return c9504Pu0.f12025w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        C1634Yf c1634Yf = this.f27219k.f12027y;
        if (c1634Yf != null) {
            return c1634Yf.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f27179D) {
            return this.f27180E;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f27244w0.m33114f();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C7860oz c7860oz = this.f27244w0;
        return c7860oz.m33115g(c7860oz.f54495k);
    }

    public int getHintMaxLines() {
        return this.f27244w0.f54484e0;
    }

    public ColorStateList getHintTextColor() {
        return this.f27220k0;
    }

    public M82 getLengthCounter() {
        return this.f27227o;
    }

    public int getMaxEms() {
        return this.f27213h;
    }

    public int getMaxWidth() {
        return this.f27217j;
    }

    public int getMinEms() {
        return this.f27211g;
    }

    public int getMinWidth() {
        return this.f27215i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f27203c.f12128g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f27203c.f12128g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f27237t) {
            return this.f27235s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f27243w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f27241v;
    }

    public CharSequence getPrefixText() {
        return this.f27201b.f8752c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f27201b.f8751b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f27201b.f8751b;
    }

    public DS1 getShapeAppearanceModel() {
        return this.f27188M;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f27201b.f8753d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f27201b.f8753d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f27201b.f8756g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f27201b.f8757h;
    }

    public CharSequence getSuffixText() {
        return this.f27203c.f12137p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f27203c.f12138q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f27203c.f12138q;
    }

    public Typeface getTypeface() {
        return this.f27204c0;
    }

    /* renamed from: h */
    public final RW0 m16461h(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(2131166228);
        float f = z ? dimensionPixelOffset : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        EditText editText = this.f27207e;
        float popupElevation = editText instanceof C13397uW0 ? ((C13397uW0) editText).getPopupElevation() : getResources().getDimensionPixelOffset(2131165692);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(2131166165);
        UJ1 uj1 = new UJ1();
        UJ1 uj12 = new UJ1();
        UJ1 uj13 = new UJ1();
        UJ1 uj14 = new UJ1();
        int i = 0;
        C6505eZ c6505eZ = new C6505eZ(i);
        C6505eZ c6505eZ2 = new C6505eZ(i);
        C6505eZ c6505eZ3 = new C6505eZ(i);
        C6505eZ c6505eZ4 = new C6505eZ(i);
        C8340w c8340w = new C8340w(f);
        C8340w c8340w2 = new C8340w(f);
        C8340w c8340w3 = new C8340w(dimensionPixelOffset);
        C8340w c8340w4 = new C8340w(dimensionPixelOffset);
        DS1 ds1 = new DS1();
        ds1.f2678a = uj1;
        ds1.f2679b = uj12;
        ds1.f2680c = uj13;
        ds1.f2681d = uj14;
        ds1.f2682e = c8340w;
        ds1.f2683f = c8340w2;
        ds1.f2684g = c8340w4;
        ds1.f2685h = c8340w3;
        ds1.f2686i = c6505eZ;
        ds1.f2687j = c6505eZ2;
        ds1.f2688k = c6505eZ3;
        ds1.f2689l = c6505eZ4;
        EditText editText2 = this.f27207e;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof C13397uW0 ? ((C13397uW0) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = RW0.f13164F;
            dropDownBackgroundTintList = ColorStateList.valueOf(LV1.m4369Y(context, AbstractC0677K8.m4035k0(context, 2130968922, RW0.class.getSimpleName())));
        }
        RW0 rw0 = new RW0();
        rw0.m6413m(context);
        rw0.m6417q(dropDownBackgroundTintList);
        rw0.m6416p(popupElevation);
        rw0.setShapeAppearanceModel(ds1);
        PW0 pw0 = rw0.f13172b;
        if (pw0.f11619g == null) {
            pw0.f11619g = new Rect();
        }
        rw0.f13172b.f11619g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        rw0.invalidateSelf();
        return rw0;
    }

    /* renamed from: i */
    public final int m16462i(int i, boolean z) {
        return ((z || getPrefixText() == null) ? (!z || getSuffixText() == null) ? this.f27207e.getCompoundPaddingLeft() : this.f27203c.m5800c() : this.f27201b.m4442a()) + i;
    }

    /* renamed from: j */
    public final int m16463j(int i, boolean z) {
        return i - ((z || getSuffixText() == null) ? (!z || getPrefixText() == null) ? this.f27207e.getCompoundPaddingRight() : this.f27201b.m4442a() : this.f27203c.m5800c());
    }

    /* renamed from: k */
    public final void m16464k() {
        int i = this.f27191P;
        if (i == 0) {
            this.f27182G = null;
            this.f27186K = null;
            this.f27187L = null;
        } else if (i == 1) {
            this.f27182G = new RW0(this.f27188M);
            this.f27186K = new RW0();
            this.f27187L = new RW0();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(AbstractC0804Lz.m4590g(this.f27191P, " is illegal; only @BoxBackgroundMode constants are supported.", new StringBuilder()));
            }
            if (!this.f27179D || (this.f27182G instanceof C1544XI)) {
                this.f27182G = new RW0(this.f27188M);
            } else {
                DS1 ds1 = this.f27188M;
                int i2 = C1544XI.f17556I;
                if (ds1 == null) {
                    ds1 = new DS1();
                }
                C1479WI c1479wi = new C1479WI(ds1, new RectF());
                C1544XI c1544xi = new C1544XI(c1479wi);
                c1544xi.f17557H = c1479wi;
                this.f27182G = c1544xi;
            }
            this.f27186K = null;
            this.f27187L = null;
        }
        m16473u();
        m16478z();
        if (this.f27191P == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f27192Q = getResources().getDimensionPixelSize(2131166060);
            } else if (AbstractC1609YI.m8539u(getContext())) {
                this.f27192Q = getResources().getDimensionPixelSize(2131166059);
            }
        }
        m16454a();
        if (this.f27191P != 0) {
            m16474v();
        }
        EditText editText = this.f27207e;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.f27191P;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m16465l() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m16465l():void");
    }

    /* renamed from: n */
    public final void m16466n(C1634Yf c1634Yf, int i) {
        try {
            c1634Yf.setTextAppearance(i);
            if (c1634Yf.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        c1634Yf.setTextAppearance(2132017748);
        c1634Yf.setTextColor(getContext().getColor(2131099804));
    }

    /* renamed from: o */
    public final boolean m16467o() {
        C9504Pu0 c9504Pu0 = this.f27219k;
        return (c9504Pu0.f12017o != 1 || c9504Pu0.f12020r == null || TextUtils.isEmpty(c9504Pu0.f12018p)) ? false : true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f27244w0.m33116i(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int max;
        Q00 q00 = this.f27203c;
        q00.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.f27178C0 = false;
        if (this.f27207e != null && this.f27207e.getMeasuredHeight() < (max = Math.max(q00.getMeasuredHeight(), this.f27201b.getMeasuredHeight()))) {
            this.f27207e.setMinimumHeight(max);
            z = true;
        }
        boolean m16471s = m16471s();
        if (z || m16471s) {
            this.f27207e.post(new RunnableC10740eA1(this, 23));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float descent;
        int i5;
        int compoundPaddingTop;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f27207e;
        if (editText != null) {
            Rect rect = this.f27198W;
            AbstractC8101sR.m34231a(this, editText, rect);
            RW0 rw0 = this.f27186K;
            if (rw0 != null) {
                int i6 = rect.bottom;
                rw0.setBounds(rect.left, i6 - this.f27194S, rect.right, i6);
            }
            RW0 rw02 = this.f27187L;
            if (rw02 != null) {
                int i7 = rect.bottom;
                rw02.setBounds(rect.left, i7 - this.f27195T, rect.right, i7);
            }
            if (this.f27179D) {
                float textSize = this.f27207e.getTextSize();
                C7860oz c7860oz = this.f27244w0;
                float f = c7860oz.f54489h;
                TextPaint textPaint = c7860oz.f54464P;
                if (f != textSize) {
                    c7860oz.f54489h = textSize;
                    c7860oz.m33117j(false);
                }
                int gravity = this.f27207e.getGravity();
                int i8 = (gravity & (-113)) | 48;
                if (c7860oz.f54487g != i8) {
                    c7860oz.f54487g = i8;
                    c7860oz.m33117j(false);
                }
                if (c7860oz.f54485f != gravity) {
                    c7860oz.f54485f = gravity;
                    c7860oz.m33117j(false);
                }
                Rect m16457d = m16457d(rect);
                int i9 = m16457d.left;
                int i10 = m16457d.top;
                int i11 = m16457d.right;
                int i12 = m16457d.bottom;
                Rect rect2 = c7860oz.f54481d;
                if (rect2.left != i9 || rect2.top != i10 || rect2.right != i11 || rect2.bottom != i12) {
                    rect2.set(i9, i10, i11, i12);
                    c7860oz.f54462N = true;
                }
                if (this.f27207e == null) {
                    throw new IllegalStateException();
                }
                if (getHintMaxLines() == 1) {
                    textPaint.setTextSize(c7860oz.f54489h);
                    textPaint.setTypeface(c7860oz.f54507v);
                    textPaint.setLetterSpacing(c7860oz.f54472X);
                    descent = -textPaint.ascent();
                } else {
                    textPaint.setTextSize(c7860oz.f54489h);
                    textPaint.setTypeface(c7860oz.f54507v);
                    textPaint.setLetterSpacing(c7860oz.f54472X);
                    descent = c7860oz.f54497l * (textPaint.descent() + (-textPaint.ascent()));
                }
                int compoundPaddingLeft = this.f27207e.getCompoundPaddingLeft() + rect.left;
                Rect rect3 = this.f27200a0;
                rect3.left = compoundPaddingLeft;
                if (this.f27191P != 1 || this.f27207e.getMinLines() > 1) {
                    if (this.f27191P != 0 || getHintMaxLines() == 1) {
                        i5 = 0;
                    } else {
                        textPaint.setTextSize(c7860oz.f54489h);
                        textPaint.setTypeface(c7860oz.f54507v);
                        textPaint.setLetterSpacing(c7860oz.f54472X);
                        i5 = (int) ((-textPaint.ascent()) / 2.0f);
                    }
                    compoundPaddingTop = (this.f27207e.getCompoundPaddingTop() + rect.top) - i5;
                } else {
                    compoundPaddingTop = (int) (rect.centerY() - (descent / 2.0f));
                }
                rect3.top = compoundPaddingTop;
                rect3.right = rect.right - this.f27207e.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f27191P != 1 || this.f27207e.getMinLines() > 1) ? rect.bottom - this.f27207e.getCompoundPaddingBottom() : (int) (rect3.top + descent);
                rect3.bottom = compoundPaddingBottom;
                int i13 = rect3.left;
                int i14 = rect3.top;
                int i15 = rect3.right;
                Rect rect4 = c7860oz.f54479c;
                if (rect4.left != i13 || rect4.top != i14 || rect4.right != i15 || rect4.bottom != compoundPaddingBottom || true != c7860oz.f54496k0) {
                    rect4.set(i13, i14, i15, compoundPaddingBottom);
                    c7860oz.f54462N = true;
                    c7860oz.f54496k0 = true;
                }
                c7860oz.m33117j(false);
                if (!m16460g() || this.f27242v0) {
                    return;
                }
                m16465l();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.f27178C0;
        Q00 q00 = this.f27203c;
        if (!z) {
            q00.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f27178C0 = true;
        }
        if (this.f27239u != null && (editText = this.f27207e) != null) {
            this.f27239u.setGravity(editText.getGravity());
            this.f27239u.setPadding(this.f27207e.getCompoundPaddingLeft(), this.f27207e.getCompoundPaddingTop(), this.f27207e.getCompoundPaddingRight(), this.f27207e.getCompoundPaddingBottom());
        }
        q00.m5811n();
        if (getHintMaxLines() == 1) {
            return;
        }
        int measuredWidth = (this.f27207e.getMeasuredWidth() - this.f27207e.getCompoundPaddingLeft()) - this.f27207e.getCompoundPaddingRight();
        C7860oz c7860oz = this.f27244w0;
        TextPaint textPaint = c7860oz.f54464P;
        textPaint.setTextSize(c7860oz.f54491i);
        textPaint.setTypeface(c7860oz.f54504s);
        textPaint.setLetterSpacing(c7860oz.f54471W);
        float f2 = measuredWidth;
        c7860oz.f54492i0 = c7860oz.m33113e(c7860oz.f54486f0, textPaint, c7860oz.f54450B, (c7860oz.f54491i / c7860oz.f54489h) * f2, c7860oz.f54452D).getHeight();
        textPaint.setTextSize(c7860oz.f54489h);
        textPaint.setTypeface(c7860oz.f54507v);
        textPaint.setLetterSpacing(c7860oz.f54472X);
        c7860oz.f54494j0 = c7860oz.m33113e(c7860oz.f54484e0, textPaint, c7860oz.f54450B, f2, c7860oz.f54452D).getHeight();
        EditText editText2 = this.f27207e;
        Rect rect = this.f27198W;
        AbstractC8101sR.m34231a(this, editText2, rect);
        Rect m16457d = m16457d(rect);
        int i3 = m16457d.left;
        int i4 = m16457d.top;
        int i5 = m16457d.right;
        int i6 = m16457d.bottom;
        Rect rect2 = c7860oz.f54481d;
        if (rect2.left != i3 || rect2.top != i4 || rect2.right != i5 || rect2.bottom != i6) {
            rect2.set(i3, i4, i5, i6);
            c7860oz.f54462N = true;
        }
        m16474v();
        m16454a();
        if (this.f27207e == null) {
            return;
        }
        int i7 = c7860oz.f54494j0;
        if (i7 != -1) {
            f = i7;
        } else {
            TextPaint textPaint2 = c7860oz.f54464P;
            textPaint2.setTextSize(c7860oz.f54489h);
            textPaint2.setTypeface(c7860oz.f54507v);
            textPaint2.setLetterSpacing(c7860oz.f54472X);
            f = -textPaint2.ascent();
        }
        CharSequence charSequence = this.f27235s;
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (charSequence != null) {
            TextPaint textPaint3 = new TextPaint(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
            textPaint3.set(this.f27239u.getPaint());
            textPaint3.setTextSize(this.f27239u.getTextSize());
            textPaint3.setTypeface(this.f27239u.getTypeface());
            textPaint3.setLetterSpacing(this.f27239u.getLetterSpacing());
            try {
                B02 b02 = new B02(this.f27235s, textPaint3, measuredWidth);
                b02.f762k = getLayoutDirection() == 1;
                b02.f761j = true;
                float lineSpacingExtra = this.f27239u.getLineSpacingExtra();
                float lineSpacingMultiplier = this.f27239u.getLineSpacingMultiplier();
                b02.f758g = lineSpacingExtra;
                b02.f759h = lineSpacingMultiplier;
                b02.f764m = new WX0(this, 24);
                f3 = b02.m425a().getHeight() + (this.f27191P == 1 ? c7860oz.m33114f() + this.f27192Q + this.f27205d : 0.0f);
            } catch (StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException e) {
                AbstractC6925S.m30752i("TextInputLayout", e.getCause().getMessage(), e);
            }
        }
        float max = Math.max(f, f3);
        if (this.f27207e.getMeasuredHeight() < max) {
            this.f27207e.setMinimumHeight(Math.round(max));
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof N82)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        N82 n82 = (N82) parcelable;
        super.onRestoreInstanceState(n82.f58132a);
        setError(n82.f9937c);
        if (n82.f9938d) {
            post(new K82(this, 0));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.f27189N) {
            InterfaceC0149CG interfaceC0149CG = this.f27188M.f2682e;
            RectF rectF = this.f27202b0;
            float mo1136a = interfaceC0149CG.mo1136a(rectF);
            float mo1136a2 = this.f27188M.f2683f.mo1136a(rectF);
            float mo1136a3 = this.f27188M.f2685h.mo1136a(rectF);
            float mo1136a4 = this.f27188M.f2684g.mo1136a(rectF);
            DS1 ds1 = this.f27188M;
            Uv2 uv2 = ds1.f2678a;
            Uv2 uv22 = ds1.f2679b;
            Uv2 uv23 = ds1.f2681d;
            Uv2 uv24 = ds1.f2680c;
            C6505eZ c6505eZ = new C6505eZ(0);
            C6505eZ c6505eZ2 = new C6505eZ(0);
            C6505eZ c6505eZ3 = new C6505eZ(0);
            C6505eZ c6505eZ4 = new C6505eZ(0);
            CS1.m1189b(uv22);
            CS1.m1189b(uv2);
            CS1.m1189b(uv24);
            CS1.m1189b(uv23);
            C8340w c8340w = new C8340w(mo1136a2);
            C8340w c8340w2 = new C8340w(mo1136a);
            C8340w c8340w3 = new C8340w(mo1136a4);
            C8340w c8340w4 = new C8340w(mo1136a3);
            DS1 ds12 = new DS1();
            ds12.f2678a = uv22;
            ds12.f2679b = uv2;
            ds12.f2680c = uv23;
            ds12.f2681d = uv24;
            ds12.f2682e = c8340w;
            ds12.f2683f = c8340w2;
            ds12.f2684g = c8340w4;
            ds12.f2685h = c8340w3;
            ds12.f2686i = c6505eZ;
            ds12.f2687j = c6505eZ2;
            ds12.f2688k = c6505eZ3;
            ds12.f2689l = c6505eZ4;
            this.f27189N = z;
            setShapeAppearanceModel(ds12);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        N82 n82 = new N82(super.onSaveInstanceState());
        if (m16467o()) {
            n82.f9937c = getError();
        }
        Q00 q00 = this.f27203c;
        n82.f9938d = q00.f12130i != 0 && q00.f12128g.f27124d;
        return n82;
    }

    /* renamed from: p */
    public final void m16468p(Editable editable) {
        ((C12732qP1) this.f27227o).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.f27225n;
        int i = this.f27223m;
        if (i == -1) {
            this.f27229p.setText(String.valueOf(length));
            this.f27229p.setContentDescription(null);
            this.f27225n = false;
        } else {
            this.f27225n = length > i;
            Context context = getContext();
            this.f27229p.setContentDescription(context.getString(this.f27225n ? 2131951762 : 2131951761, Integer.valueOf(length), Integer.valueOf(this.f27223m)));
            if (z != this.f27225n) {
                m16469q();
            }
            String str = C0379Fn.f4517b;
            C0379Fn c0379Fn = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C0379Fn.f4520e : C0379Fn.f4519d;
            C1634Yf c1634Yf = this.f27229p;
            String string = getContext().getString(2131951763, Integer.valueOf(length), Integer.valueOf(this.f27223m));
            c0379Fn.getClass();
            C0990Op c0990Op = A72.f74a;
            c1634Yf.setText(string != null ? c0379Fn.m2383c(string).toString() : null);
        }
        if (this.f27207e == null || z == this.f27225n) {
            return;
        }
        m16475w(false, false);
        m16478z();
        m16472t();
    }

    /* renamed from: q */
    public final void m16469q() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C1634Yf c1634Yf = this.f27229p;
        if (c1634Yf != null) {
            m16466n(c1634Yf, this.f27225n ? this.f27231q : this.f27233r);
            if (!this.f27225n && (colorStateList2 = this.f27249z) != null) {
                this.f27229p.setTextColor(colorStateList2);
            }
            if (!this.f27225n || (colorStateList = this.f27173A) == null) {
                return;
            }
            this.f27229p.setTextColor(colorStateList);
        }
    }

    /* renamed from: r */
    public final void m16470r() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f27175B;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue m4026f0 = AbstractC0677K8.m4026f0(2130968879, context);
            if (m4026f0 != null) {
                int i = m4026f0.resourceId;
                if (i != 0) {
                    colorStateList2 = AbstractC6490eM.m29040I(i, context);
                } else {
                    int i2 = m4026f0.data;
                    if (i2 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i2);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.f27207e;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null) {
                return;
            }
            textCursorDrawable2 = this.f27207e.getTextCursorDrawable();
            Drawable mutate = textCursorDrawable2.mutate();
            if ((m16467o() || (this.f27229p != null && this.f27225n)) && (colorStateList = this.f27177C) != null) {
                colorStateList2 = colorStateList;
            }
            mutate.setTintList(colorStateList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m16471s() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m16471s():boolean");
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f27197V != i) {
            this.f27197V = i;
            this.f27230p0 = i;
            this.f27234r0 = i;
            this.f27236s0 = i;
            m16456c();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(getContext().getColor(i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f27230p0 = defaultColor;
        this.f27197V = defaultColor;
        this.f27232q0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f27234r0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f27236s0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m16456c();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f27191P) {
            return;
        }
        this.f27191P = i;
        if (this.f27207e != null) {
            m16464k();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.f27192Q = i;
    }

    public void setBoxCornerFamily(int i) {
        CS1 m1519k = this.f27188M.m1519k();
        InterfaceC0149CG interfaceC0149CG = this.f27188M.f2682e;
        Uv2 m8937p = AbstractC1676ZI.m8937p(i);
        m1519k.f1900a = m8937p;
        CS1.m1189b(m8937p);
        m1519k.f1904e = interfaceC0149CG;
        InterfaceC0149CG interfaceC0149CG2 = this.f27188M.f2683f;
        Uv2 m8937p2 = AbstractC1676ZI.m8937p(i);
        m1519k.f1901b = m8937p2;
        CS1.m1189b(m8937p2);
        m1519k.f1905f = interfaceC0149CG2;
        InterfaceC0149CG interfaceC0149CG3 = this.f27188M.f2685h;
        Uv2 m8937p3 = AbstractC1676ZI.m8937p(i);
        m1519k.f1903d = m8937p3;
        CS1.m1189b(m8937p3);
        m1519k.f1907h = interfaceC0149CG3;
        InterfaceC0149CG interfaceC0149CG4 = this.f27188M.f2684g;
        Uv2 m8937p4 = AbstractC1676ZI.m8937p(i);
        m1519k.f1902c = m8937p4;
        CS1.m1189b(m8937p4);
        m1519k.f1906g = interfaceC0149CG4;
        this.f27188M = m1519k.m1190a();
        m16456c();
    }

    public void setBoxStrokeColor(int i) {
        if (this.f27226n0 != i) {
            this.f27226n0 = i;
            m16478z();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f27222l0 = colorStateList.getDefaultColor();
            this.f27238t0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f27224m0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f27226n0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f27226n0 != colorStateList.getDefaultColor()) {
            this.f27226n0 = colorStateList.getDefaultColor();
        }
        m16478z();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f27228o0 != colorStateList) {
            this.f27228o0 = colorStateList;
            m16478z();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f27194S = i;
        m16478z();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f27195T = i;
        m16478z();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.f27221l != z) {
            C9504Pu0 c9504Pu0 = this.f27219k;
            if (z) {
                C1634Yf c1634Yf = new C1634Yf(getContext(), null);
                this.f27229p = c1634Yf;
                c1634Yf.setId(2131362607);
                Typeface typeface = this.f27204c0;
                if (typeface != null) {
                    this.f27229p.setTypeface(typeface);
                }
                this.f27229p.setMaxLines(1);
                c9504Pu0.m5746a(this.f27229p, 2);
                ((ViewGroup.MarginLayoutParams) this.f27229p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(2131166257));
                m16469q();
                if (this.f27229p != null) {
                    EditText editText = this.f27207e;
                    m16468p(editText != null ? editText.getText() : null);
                }
            } else {
                c9504Pu0.m5752g(this.f27229p, 2);
                this.f27229p = null;
            }
            this.f27221l = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f27223m != i) {
            if (i > 0) {
                this.f27223m = i;
            } else {
                this.f27223m = -1;
            }
            if (!this.f27221l || this.f27229p == null) {
                return;
            }
            EditText editText = this.f27207e;
            m16468p(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.f27231q != i) {
            this.f27231q = i;
            m16469q();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f27173A != colorStateList) {
            this.f27173A = colorStateList;
            m16469q();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f27233r != i) {
            this.f27233r = i;
            m16469q();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f27249z != colorStateList) {
            this.f27249z = colorStateList;
            m16469q();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f27175B != colorStateList) {
            this.f27175B = colorStateList;
            m16470r();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f27177C != colorStateList) {
            this.f27177C = colorStateList;
            if (m16467o() || (this.f27229p != null && this.f27225n)) {
                m16470r();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f27218j0 = colorStateList;
        this.f27220k0 = colorStateList;
        if (this.f27207e != null) {
            m16475w(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m16453m(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f27203c.f12128g.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f27203c.f12128g.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        Q00 q00 = this.f27203c;
        q00.m5804g(i != 0 ? q00.getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        Q00 q00 = this.f27203c;
        Drawable m33386y = i != 0 ? AbstractC12602pe0.m33386y(i, q00.getContext()) : null;
        TextInputLayout textInputLayout = q00.f12122a;
        CheckableImageButton checkableImageButton = q00.f12128g;
        checkableImageButton.setImageDrawable(m33386y);
        if (m33386y != null) {
            AbstractC14007yB2.m36034k(textInputLayout, checkableImageButton, q00.f12132k, q00.f12133l);
            AbstractC14007yB2.m36019W(textInputLayout, checkableImageButton, q00.f12132k);
        }
    }

    public void setEndIconMinSize(int i) {
        Q00 q00 = this.f27203c;
        if (i < 0) {
            q00.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != q00.f12134m) {
            q00.f12134m = i;
            CheckableImageButton checkableImageButton = q00.f12128g;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = q00.f12124c;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.f27203c.m5805h(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        Q00 q00 = this.f27203c;
        CheckableImageButton checkableImageButton = q00.f12128g;
        View.OnLongClickListener onLongClickListener = q00.f12136o;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        Q00 q00 = this.f27203c;
        q00.f12136o = onLongClickListener;
        CheckableImageButton checkableImageButton = q00.f12128g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        Q00 q00 = this.f27203c;
        q00.f12135n = scaleType;
        q00.f12128g.setScaleType(scaleType);
        q00.f12124c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        Q00 q00 = this.f27203c;
        if (q00.f12132k != colorStateList) {
            q00.f12132k = colorStateList;
            AbstractC14007yB2.m36034k(q00.f12122a, q00.f12128g, colorStateList, q00.f12133l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        Q00 q00 = this.f27203c;
        if (q00.f12133l != mode) {
            q00.f12133l = mode;
            AbstractC14007yB2.m36034k(q00.f12122a, q00.f12128g, q00.f12132k, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.f27203c.m5806i(z);
    }

    public void setError(CharSequence charSequence) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        if (!c9504Pu0.f12019q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            c9504Pu0.m5751f();
            return;
        }
        c9504Pu0.m5748c();
        c9504Pu0.f12018p = charSequence;
        c9504Pu0.f12020r.setText(charSequence);
        int i = c9504Pu0.f12016n;
        if (i != 1) {
            c9504Pu0.f12017o = 1;
        }
        c9504Pu0.m5754i(i, c9504Pu0.f12017o, c9504Pu0.m5753h(c9504Pu0.f12020r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        c9504Pu0.f12022t = i;
        C1634Yf c1634Yf = c9504Pu0.f12020r;
        if (c1634Yf != null) {
            c1634Yf.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        c9504Pu0.f12021s = charSequence;
        C1634Yf c1634Yf = c9504Pu0.f12020r;
        if (c1634Yf != null) {
            c1634Yf.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        TextInputLayout textInputLayout = c9504Pu0.f12010h;
        if (c9504Pu0.f12019q == z) {
            return;
        }
        c9504Pu0.m5748c();
        if (z) {
            C1634Yf c1634Yf = new C1634Yf(c9504Pu0.f12009g, null);
            c9504Pu0.f12020r = c1634Yf;
            c1634Yf.setId(2131362608);
            c9504Pu0.f12020r.setTextAlignment(5);
            Typeface typeface = c9504Pu0.f12002B;
            if (typeface != null) {
                c9504Pu0.f12020r.setTypeface(typeface);
            }
            int i = c9504Pu0.f12023u;
            c9504Pu0.f12023u = i;
            C1634Yf c1634Yf2 = c9504Pu0.f12020r;
            if (c1634Yf2 != null) {
                c9504Pu0.f12010h.m16466n(c1634Yf2, i);
            }
            ColorStateList colorStateList = c9504Pu0.f12024v;
            c9504Pu0.f12024v = colorStateList;
            C1634Yf c1634Yf3 = c9504Pu0.f12020r;
            if (c1634Yf3 != null && colorStateList != null) {
                c1634Yf3.setTextColor(colorStateList);
            }
            CharSequence charSequence = c9504Pu0.f12021s;
            c9504Pu0.f12021s = charSequence;
            C1634Yf c1634Yf4 = c9504Pu0.f12020r;
            if (c1634Yf4 != null) {
                c1634Yf4.setContentDescription(charSequence);
            }
            int i2 = c9504Pu0.f12022t;
            c9504Pu0.f12022t = i2;
            C1634Yf c1634Yf5 = c9504Pu0.f12020r;
            if (c1634Yf5 != null) {
                c1634Yf5.setAccessibilityLiveRegion(i2);
            }
            c9504Pu0.f12020r.setVisibility(4);
            c9504Pu0.m5746a(c9504Pu0.f12020r, 0);
        } else {
            c9504Pu0.m5751f();
            c9504Pu0.m5752g(c9504Pu0.f12020r, 0);
            c9504Pu0.f12020r = null;
            textInputLayout.m16472t();
            textInputLayout.m16478z();
        }
        c9504Pu0.f12019q = z;
    }

    public void setErrorIconDrawable(int i) {
        Q00 q00 = this.f27203c;
        q00.m5807j(i != 0 ? AbstractC12602pe0.m33386y(i, q00.getContext()) : null);
        AbstractC14007yB2.m36019W(q00.f12122a, q00.f12124c, q00.f12125d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        Q00 q00 = this.f27203c;
        CheckableImageButton checkableImageButton = q00.f12124c;
        View.OnLongClickListener onLongClickListener = q00.f12127f;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        Q00 q00 = this.f27203c;
        q00.f12127f = onLongClickListener;
        CheckableImageButton checkableImageButton = q00.f12124c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        Q00 q00 = this.f27203c;
        if (q00.f12125d != colorStateList) {
            q00.f12125d = colorStateList;
            AbstractC14007yB2.m36034k(q00.f12122a, q00.f12124c, colorStateList, q00.f12126e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Q00 q00 = this.f27203c;
        if (q00.f12126e != mode) {
            q00.f12126e = mode;
            AbstractC14007yB2.m36034k(q00.f12122a, q00.f12124c, q00.f12125d, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        c9504Pu0.f12023u = i;
        C1634Yf c1634Yf = c9504Pu0.f12020r;
        if (c1634Yf != null) {
            c9504Pu0.f12010h.m16466n(c1634Yf, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        c9504Pu0.f12024v = colorStateList;
        C1634Yf c1634Yf = c9504Pu0.f12020r;
        if (c1634Yf == null || colorStateList == null) {
            return;
        }
        c1634Yf.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.f27246x0 != z) {
            this.f27246x0 = z;
            m16475w(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        C9504Pu0 c9504Pu0 = this.f27219k;
        if (isEmpty) {
            if (c9504Pu0.f12026x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!c9504Pu0.f12026x) {
            setHelperTextEnabled(true);
        }
        c9504Pu0.m5748c();
        c9504Pu0.f12025w = charSequence;
        c9504Pu0.f12027y.setText(charSequence);
        int i = c9504Pu0.f12016n;
        if (i != 2) {
            c9504Pu0.f12017o = 2;
        }
        c9504Pu0.m5754i(i, c9504Pu0.f12017o, c9504Pu0.m5753h(c9504Pu0.f12027y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        c9504Pu0.f12001A = colorStateList;
        C1634Yf c1634Yf = c9504Pu0.f12027y;
        if (c1634Yf == null || colorStateList == null) {
            return;
        }
        c1634Yf.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        TextInputLayout textInputLayout = c9504Pu0.f12010h;
        if (c9504Pu0.f12026x == z) {
            return;
        }
        c9504Pu0.m5748c();
        if (z) {
            C1634Yf c1634Yf = new C1634Yf(c9504Pu0.f12009g, null);
            c9504Pu0.f12027y = c1634Yf;
            c1634Yf.setId(2131362609);
            c9504Pu0.f12027y.setTextAlignment(5);
            Typeface typeface = c9504Pu0.f12002B;
            if (typeface != null) {
                c9504Pu0.f12027y.setTypeface(typeface);
            }
            c9504Pu0.f12027y.setVisibility(4);
            c9504Pu0.f12027y.setImportantForAccessibility(2);
            int i = c9504Pu0.f12028z;
            c9504Pu0.f12028z = i;
            C1634Yf c1634Yf2 = c9504Pu0.f12027y;
            if (c1634Yf2 != null) {
                c1634Yf2.setTextAppearance(i);
            }
            ColorStateList colorStateList = c9504Pu0.f12001A;
            c9504Pu0.f12001A = colorStateList;
            C1634Yf c1634Yf3 = c9504Pu0.f12027y;
            if (c1634Yf3 != null && colorStateList != null) {
                c1634Yf3.setTextColor(colorStateList);
            }
            c9504Pu0.m5746a(c9504Pu0.f12027y, 1);
        } else {
            c9504Pu0.m5748c();
            int i2 = c9504Pu0.f12016n;
            if (i2 == 2) {
                c9504Pu0.f12017o = 0;
            }
            c9504Pu0.m5754i(i2, c9504Pu0.f12017o, c9504Pu0.m5753h(c9504Pu0.f12027y, ""));
            c9504Pu0.m5752g(c9504Pu0.f12027y, 1);
            c9504Pu0.f12027y = null;
            textInputLayout.m16472t();
            textInputLayout.m16478z();
        }
        c9504Pu0.f12026x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        C9504Pu0 c9504Pu0 = this.f27219k;
        c9504Pu0.f12028z = i;
        C1634Yf c1634Yf = c9504Pu0.f12027y;
        if (c1634Yf != null) {
            c1634Yf.setTextAppearance(i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f27179D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f27248y0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f27179D) {
            this.f27179D = z;
            if (z) {
                CharSequence hint = this.f27207e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f27180E)) {
                        setHint(hint);
                    }
                    this.f27207e.setHint((CharSequence) null);
                }
                this.f27181F = true;
            } else {
                this.f27181F = false;
                if (!TextUtils.isEmpty(this.f27180E) && TextUtils.isEmpty(this.f27207e.getHint())) {
                    this.f27207e.setHint(this.f27180E);
                }
                setHintInternal(null);
            }
            if (this.f27207e != null) {
                m16474v();
            }
        }
    }

    public void setHintMaxLines(int i) {
        C7860oz c7860oz = this.f27244w0;
        if (i != c7860oz.f54486f0) {
            c7860oz.f54486f0 = i;
            c7860oz.m33117j(false);
        }
        if (i != c7860oz.f54484e0) {
            c7860oz.f54484e0 = i;
            c7860oz.m33117j(false);
        }
        requestLayout();
    }

    public void setHintTextAppearance(int i) {
        C7860oz c7860oz = this.f27244w0;
        TextInputLayout textInputLayout = c7860oz.f54475a;
        S62 s62 = new S62(textInputLayout.getContext(), i);
        ColorStateList colorStateList = s62.f13659k;
        if (colorStateList != null) {
            c7860oz.f54495k = colorStateList;
        }
        float f = s62.f13660l;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            c7860oz.f54491i = f;
        }
        ColorStateList colorStateList2 = s62.f13649a;
        if (colorStateList2 != null) {
            c7860oz.f54470V = colorStateList2;
        }
        c7860oz.f54468T = s62.f13654f;
        c7860oz.f54469U = s62.f13655g;
        c7860oz.f54467S = s62.f13656h;
        c7860oz.f54471W = s62.f13658j;
        C7499ju c7499ju = c7860oz.f54511z;
        if (c7499ju != null) {
            c7499ju.f50459m = true;
        }
        C13132sr2 c13132sr2 = new C13132sr2(c7860oz, 9);
        s62.m6639a();
        c7860oz.f54511z = new C7499ju(c13132sr2, s62.f13664p);
        s62.m6640b(textInputLayout.getContext(), c7860oz.f54511z);
        c7860oz.m33117j(false);
        this.f27220k0 = c7860oz.f54495k;
        if (this.f27207e != null) {
            m16475w(false, false);
            m16474v();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f27220k0 != colorStateList) {
            if (this.f27218j0 == null) {
                C7860oz c7860oz = this.f27244w0;
                if (c7860oz.f54495k != colorStateList) {
                    c7860oz.f54495k = colorStateList;
                    c7860oz.m33117j(false);
                }
            }
            this.f27220k0 = colorStateList;
            if (this.f27207e != null) {
                m16475w(false, false);
            }
        }
    }

    public void setLengthCounter(M82 m82) {
        this.f27227o = m82;
    }

    public void setMaxEms(int i) {
        this.f27213h = i;
        EditText editText = this.f27207e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.f27217j = i;
        EditText editText = this.f27207e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.f27211g = i;
        EditText editText = this.f27207e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.f27215i = i;
        EditText editText = this.f27207e;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        Q00 q00 = this.f27203c;
        q00.f12128g.setContentDescription(i != 0 ? q00.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        Q00 q00 = this.f27203c;
        q00.f12128g.setImageDrawable(i != 0 ? AbstractC12602pe0.m33386y(i, q00.getContext()) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        Q00 q00 = this.f27203c;
        if (z && q00.f12130i != 1) {
            q00.m5805h(1);
        } else if (z) {
            q00.getClass();
        } else {
            q00.m5805h(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        Q00 q00 = this.f27203c;
        q00.f12132k = colorStateList;
        AbstractC14007yB2.m36034k(q00.f12122a, q00.f12128g, colorStateList, q00.f12133l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        Q00 q00 = this.f27203c;
        q00.f12133l = mode;
        AbstractC14007yB2.m36034k(q00.f12122a, q00.f12128g, q00.f12132k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f27239u == null) {
            C1634Yf c1634Yf = new C1634Yf(getContext(), null);
            this.f27239u = c1634Yf;
            c1634Yf.setId(2131362610);
            this.f27239u.setImportantForAccessibility(1);
            this.f27239u.setAccessibilityLiveRegion(1);
            I50 m16459f = m16459f();
            this.f27245x = m16459f;
            m16459f.f22668b = 67L;
            this.f27247y = m16459f();
            setPlaceholderTextAppearance(this.f27243w);
            setPlaceholderTextColor(this.f27241v);
            AbstractC13935xn2.m35857q(this.f27239u, new C6570fX(6));
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f27237t) {
                setPlaceholderTextEnabled(true);
            }
            this.f27235s = charSequence;
        }
        EditText editText = this.f27207e;
        m16476x(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f27243w = i;
        C1634Yf c1634Yf = this.f27239u;
        if (c1634Yf != null) {
            c1634Yf.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f27241v != colorStateList) {
            this.f27241v = colorStateList;
            C1634Yf c1634Yf = this.f27239u;
            if (c1634Yf == null || colorStateList == null) {
                return;
            }
            c1634Yf.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        LZ1 lz1 = this.f27201b;
        lz1.getClass();
        lz1.f8752c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        lz1.f8751b.setText(charSequence);
        lz1.m4447f();
    }

    public void setPrefixTextAppearance(int i) {
        this.f27201b.f8751b.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f27201b.f8751b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(DS1 ds1) {
        RW0 rw0 = this.f27182G;
        if (rw0 == null || rw0.m6409i() == ds1) {
            return;
        }
        this.f27188M = ds1;
        m16456c();
    }

    public void setStartIconCheckable(boolean z) {
        this.f27201b.f8753d.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? AbstractC12602pe0.m33386y(i, getContext()) : null);
    }

    public void setStartIconMinSize(int i) {
        LZ1 lz1 = this.f27201b;
        if (i < 0) {
            lz1.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != lz1.f8756g) {
            lz1.f8756g = i;
            CheckableImageButton checkableImageButton = lz1.f8753d;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        LZ1 lz1 = this.f27201b;
        CheckableImageButton checkableImageButton = lz1.f8753d;
        View.OnLongClickListener onLongClickListener = lz1.f8758i;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        LZ1 lz1 = this.f27201b;
        lz1.f8758i = onLongClickListener;
        CheckableImageButton checkableImageButton = lz1.f8753d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        LZ1 lz1 = this.f27201b;
        lz1.f8757h = scaleType;
        lz1.f8753d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        LZ1 lz1 = this.f27201b;
        if (lz1.f8754e != colorStateList) {
            lz1.f8754e = colorStateList;
            AbstractC14007yB2.m36034k(lz1.f8750a, lz1.f8753d, colorStateList, lz1.f8755f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        LZ1 lz1 = this.f27201b;
        if (lz1.f8755f != mode) {
            lz1.f8755f = mode;
            AbstractC14007yB2.m36034k(lz1.f8750a, lz1.f8753d, lz1.f8754e, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.f27201b.m4445d(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        Q00 q00 = this.f27203c;
        q00.getClass();
        q00.f12137p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        q00.f12138q.setText(charSequence);
        q00.m5812o();
    }

    public void setSuffixTextAppearance(int i) {
        this.f27203c.f12138q.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f27203c.f12138q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(L82 l82) {
        EditText editText = this.f27207e;
        if (editText != null) {
            AbstractC13935xn2.m35857q(editText, l82);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f27204c0) {
            this.f27204c0 = typeface;
            this.f27244w0.m33121n(typeface);
            C9504Pu0 c9504Pu0 = this.f27219k;
            if (typeface != c9504Pu0.f12002B) {
                c9504Pu0.f12002B = typeface;
                C1634Yf c1634Yf = c9504Pu0.f12020r;
                if (c1634Yf != null) {
                    c1634Yf.setTypeface(typeface);
                }
                C1634Yf c1634Yf2 = c9504Pu0.f12027y;
                if (c1634Yf2 != null) {
                    c1634Yf2.setTypeface(typeface);
                }
            }
            C1634Yf c1634Yf3 = this.f27229p;
            if (c1634Yf3 != null) {
                c1634Yf3.setTypeface(typeface);
            }
        }
    }

    /* renamed from: t */
    public final void m16472t() {
        Drawable background;
        C1634Yf c1634Yf;
        EditText editText = this.f27207e;
        if (editText == null || this.f27191P != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC1493WW.f16993a;
        Drawable mutate = background.mutate();
        if (m16467o()) {
            mutate.setColorFilter(C7972qf.m33568c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f27225n && (c1634Yf = this.f27229p) != null) {
            mutate.setColorFilter(C7972qf.m33568c(c1634Yf.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            mutate.clearColorFilter();
            this.f27207e.refreshDrawableState();
        }
    }

    /* renamed from: u */
    public final void m16473u() {
        EditText editText = this.f27207e;
        if (editText == null || this.f27182G == null) {
            return;
        }
        if ((this.f27185J || editText.getBackground() == null) && this.f27191P != 0) {
            this.f27207e.setBackground(getEditTextBoxBackground());
            this.f27185J = true;
        }
    }

    /* renamed from: v */
    public final void m16474v() {
        if (this.f27191P != 1) {
            FrameLayout frameLayout = this.f27199a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int m16458e = m16458e();
            if (m16458e != layoutParams.topMargin) {
                layoutParams.topMargin = m16458e;
                frameLayout.requestLayout();
            }
        }
    }

    /* renamed from: w */
    public final void m16475w(boolean z, boolean z2) {
        ColorStateList colorStateList;
        C1634Yf c1634Yf;
        boolean isEnabled = isEnabled();
        EditText editText = this.f27207e;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f27207e;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f27218j0;
        C7860oz c7860oz = this.f27244w0;
        if (colorStateList2 != null) {
            c7860oz.m33118k(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f27218j0;
            c7860oz.m33118k(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f27238t0) : this.f27238t0));
        } else if (m16467o()) {
            C1634Yf c1634Yf2 = this.f27219k.f12020r;
            c7860oz.m33118k(c1634Yf2 != null ? c1634Yf2.getTextColors() : null);
        } else if (this.f27225n && (c1634Yf = this.f27229p) != null) {
            c7860oz.m33118k(c1634Yf.getTextColors());
        } else if (z4 && (colorStateList = this.f27220k0) != null && c7860oz.f54495k != colorStateList) {
            c7860oz.f54495k = colorStateList;
            c7860oz.m33117j(false);
        }
        Q00 q00 = this.f27203c;
        LZ1 lz1 = this.f27201b;
        if (z3 || !this.f27246x0 || (isEnabled() && z4)) {
            if (z2 || this.f27242v0) {
                ValueAnimator valueAnimator = this.f27250z0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f27250z0.cancel();
                }
                if (z && this.f27248y0) {
                    m16455b(1.0f);
                } else {
                    c7860oz.m33120m(1.0f);
                }
                this.f27242v0 = false;
                if (m16460g()) {
                    m16465l();
                }
                EditText editText3 = this.f27207e;
                m16476x(editText3 != null ? editText3.getText() : null);
                lz1.f8759j = false;
                lz1.m4447f();
                q00.f12139r = false;
                q00.m5812o();
                return;
            }
            return;
        }
        if (z2 || !this.f27242v0) {
            ValueAnimator valueAnimator2 = this.f27250z0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f27250z0.cancel();
            }
            if (z && this.f27248y0) {
                m16455b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            } else {
                c7860oz.m33120m(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            if (m16460g() && !((C1544XI) this.f27182G).f17557H.f16834q.isEmpty() && m16460g()) {
                ((C1544XI) this.f27182G).m8185w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            this.f27242v0 = true;
            C1634Yf c1634Yf3 = this.f27239u;
            if (c1634Yf3 != null && this.f27237t) {
                c1634Yf3.setText((CharSequence) null);
                AbstractC11623je2.m31698a(this.f27199a, this.f27247y);
                this.f27239u.setVisibility(4);
            }
            lz1.f8759j = true;
            lz1.m4447f();
            q00.f12139r = true;
            q00.m5812o();
        }
    }

    /* renamed from: x */
    public final void m16476x(Editable editable) {
        ((C12732qP1) this.f27227o).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f27199a;
        if (length != 0 || this.f27242v0) {
            C1634Yf c1634Yf = this.f27239u;
            if (c1634Yf == null || !this.f27237t) {
                return;
            }
            c1634Yf.setText((CharSequence) null);
            AbstractC11623je2.m31698a(frameLayout, this.f27247y);
            this.f27239u.setVisibility(4);
            return;
        }
        if (this.f27239u == null || !this.f27237t || TextUtils.isEmpty(this.f27235s)) {
            return;
        }
        this.f27239u.setText(this.f27235s);
        AbstractC11623je2.m31698a(frameLayout, this.f27245x);
        this.f27239u.setVisibility(0);
        this.f27239u.bringToFront();
    }

    /* renamed from: y */
    public final void m16477y(boolean z, boolean z2) {
        int defaultColor = this.f27228o0.getDefaultColor();
        int colorForState = this.f27228o0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f27228o0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.f27196U = colorForState2;
        } else if (z2) {
            this.f27196U = colorForState;
        } else {
            this.f27196U = defaultColor;
        }
    }

    /* renamed from: z */
    public final void m16478z() {
        C1634Yf c1634Yf;
        EditText editText;
        EditText editText2;
        if (this.f27182G == null || this.f27191P == 0) {
            return;
        }
        boolean z = isFocused() || ((editText2 = this.f27207e) != null && editText2.hasFocus());
        boolean z2 = isHovered() || ((editText = this.f27207e) != null && editText.isHovered());
        if (!isEnabled()) {
            this.f27196U = this.f27238t0;
        } else if (m16467o()) {
            if (this.f27228o0 != null) {
                m16477y(z, z2);
            } else {
                this.f27196U = getErrorCurrentTextColors();
            }
        } else if (!this.f27225n || (c1634Yf = this.f27229p) == null) {
            if (z) {
                this.f27196U = this.f27226n0;
            } else if (z2) {
                this.f27196U = this.f27224m0;
            } else {
                this.f27196U = this.f27222l0;
            }
        } else if (this.f27228o0 != null) {
            m16477y(z, z2);
        } else {
            this.f27196U = c1634Yf.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m16470r();
        }
        Q00 q00 = this.f27203c;
        TextInputLayout textInputLayout = q00.f12122a;
        CheckableImageButton checkableImageButton = q00.f12128g;
        TextInputLayout textInputLayout2 = q00.f12122a;
        q00.m5810m();
        AbstractC14007yB2.m36019W(textInputLayout2, q00.f12124c, q00.f12125d);
        AbstractC14007yB2.m36019W(textInputLayout2, checkableImageButton, q00.f12132k);
        if (q00.m5799b() instanceof C1102QX) {
            if (!textInputLayout.m16467o() || checkableImageButton.getDrawable() == null) {
                AbstractC14007yB2.m36034k(textInputLayout, checkableImageButton, q00.f12132k, q00.f12133l);
            } else {
                Drawable mutate = checkableImageButton.getDrawable().mutate();
                mutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(mutate);
            }
        }
        LZ1 lz1 = this.f27201b;
        AbstractC14007yB2.m36019W(lz1.f8750a, lz1.f8753d, lz1.f8754e);
        if (this.f27191P == 2) {
            int i = this.f27193R;
            if (z && isEnabled()) {
                this.f27193R = this.f27195T;
            } else {
                this.f27193R = this.f27194S;
            }
            if (this.f27193R != i && m16460g() && !this.f27242v0) {
                if (m16460g()) {
                    ((C1544XI) this.f27182G).m8185w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                m16465l();
            }
        }
        if (this.f27191P == 1) {
            if (!isEnabled()) {
                this.f27197V = this.f27232q0;
            } else if (z2 && !z) {
                this.f27197V = this.f27236s0;
            } else if (z) {
                this.f27197V = this.f27234r0;
            } else {
                this.f27197V = this.f27230p0;
            }
        }
        m16456c();
        if (getEndIconMode() == 3) {
            EditText editText3 = this.f27207e;
            if (!(editText3 instanceof AutoCompleteTextView) || H02.m2904C(editText3)) {
                getEndIconView().setFocusable(true);
                getEndIconView().setClickable(true);
            } else {
                getEndIconView().setFocusable(false);
                getEndIconView().setClickable(false);
            }
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f27201b.m4443b(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f27201b.m4444c(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f27203c.m5804g(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f27203c.f12128g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f27203c.f12128g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f27203c.m5807j(drawable);
    }

    public void setEndIconDrawable(Drawable drawable) {
        Q00 q00 = this.f27203c;
        TextInputLayout textInputLayout = q00.f12122a;
        CheckableImageButton checkableImageButton = q00.f12128g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC14007yB2.m36034k(textInputLayout, checkableImageButton, q00.f12132k, q00.f12133l);
            AbstractC14007yB2.m36019W(textInputLayout, checkableImageButton, q00.f12132k);
        }
    }
}
