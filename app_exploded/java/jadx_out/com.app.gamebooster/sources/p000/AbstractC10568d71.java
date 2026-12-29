package p000;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.BaselineLayout;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: d71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10568d71 extends FrameLayout implements InterfaceC11057g71 {

    /* renamed from: j0 */
    public static final int[] f43102j0 = {R.attr.state_checked};

    /* renamed from: k0 */
    public static final Y81 f43103k0;

    /* renamed from: l0 */
    public static final C10404c71 f43104l0;

    /* renamed from: A */
    public BaselineLayout f43105A;

    /* renamed from: B */
    public int f43106B;

    /* renamed from: C */
    public int f43107C;

    /* renamed from: D */
    public int f43108D;

    /* renamed from: E */
    public int f43109E;

    /* renamed from: F */
    public int f43110F;

    /* renamed from: G */
    public ColorStateList f43111G;

    /* renamed from: H */
    public boolean f43112H;

    /* renamed from: I */
    public C13566vZ0 f43113I;

    /* renamed from: J */
    public ColorStateList f43114J;

    /* renamed from: K */
    public Drawable f43115K;

    /* renamed from: L */
    public Drawable f43116L;

    /* renamed from: M */
    public ValueAnimator f43117M;

    /* renamed from: N */
    public Y81 f43118N;

    /* renamed from: O */
    public float f43119O;

    /* renamed from: P */
    public boolean f43120P;

    /* renamed from: Q */
    public int f43121Q;

    /* renamed from: R */
    public int f43122R;

    /* renamed from: S */
    public int f43123S;

    /* renamed from: T */
    public int f43124T;

    /* renamed from: U */
    public boolean f43125U;

    /* renamed from: V */
    public int f43126V;

    /* renamed from: W */
    public int f43127W;

    /* renamed from: a */
    public boolean f43128a;

    /* renamed from: a0 */
    public C0986Ol f43129a0;

    /* renamed from: b */
    public ColorStateList f43130b;

    /* renamed from: b0 */
    public int f43131b0;

    /* renamed from: c */
    public Drawable f43132c;

    /* renamed from: c0 */
    public int f43133c0;

    /* renamed from: d */
    public int f43134d;

    /* renamed from: d0 */
    public int f43135d0;

    /* renamed from: e */
    public int f43136e;

    /* renamed from: e0 */
    public boolean f43137e0;

    /* renamed from: f */
    public int f43138f;

    /* renamed from: f0 */
    public boolean f43139f0;

    /* renamed from: g */
    public int f43140g;

    /* renamed from: g0 */
    public boolean f43141g0;

    /* renamed from: h */
    public float f43142h;

    /* renamed from: h0 */
    public boolean f43143h0;

    /* renamed from: i */
    public float f43144i;

    /* renamed from: i0 */
    public Rect f43145i0;

    /* renamed from: j */
    public float f43146j;

    /* renamed from: k */
    public float f43147k;

    /* renamed from: l */
    public float f43148l;

    /* renamed from: m */
    public float f43149m;

    /* renamed from: n */
    public int f43150n;

    /* renamed from: o */
    public boolean f43151o;

    /* renamed from: p */
    public final LinearLayout f43152p;

    /* renamed from: q */
    public final LinearLayout f43153q;

    /* renamed from: r */
    public final View f43154r;

    /* renamed from: s */
    public final FrameLayout f43155s;

    /* renamed from: t */
    public final ImageView f43156t;

    /* renamed from: u */
    public final BaselineLayout f43157u;

    /* renamed from: v */
    public final TextView f43158v;

    /* renamed from: w */
    public final TextView f43159w;

    /* renamed from: x */
    public final BaselineLayout f43160x;

    /* renamed from: y */
    public final TextView f43161y;

    /* renamed from: z */
    public final TextView f43162z;

    static {
        int i = 29;
        f43103k0 = new Y81(i);
        f43104l0 = new C10404c71(i);
    }

    public AbstractC10568d71(Context context) {
        super(context);
        this.f43128a = false;
        this.f43106B = -1;
        this.f43107C = 0;
        this.f43108D = 0;
        this.f43109E = 0;
        this.f43110F = 0;
        this.f43112H = false;
        this.f43118N = f43103k0;
        this.f43119O = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43120P = false;
        this.f43121Q = 0;
        this.f43122R = 0;
        this.f43123S = -2;
        this.f43124T = 0;
        this.f43125U = false;
        this.f43126V = 0;
        this.f43127W = 0;
        this.f43133c0 = 0;
        this.f43135d0 = 49;
        this.f43137e0 = false;
        this.f43139f0 = false;
        this.f43141g0 = false;
        this.f43143h0 = false;
        this.f43145i0 = new Rect();
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f43152p = (LinearLayout) findViewById(2131362377);
        LinearLayout linearLayout = (LinearLayout) findViewById(2131362380);
        this.f43153q = linearLayout;
        this.f43154r = findViewById(2131362376);
        this.f43155s = (FrameLayout) findViewById(2131362378);
        this.f43156t = (ImageView) findViewById(2131362379);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(2131362381);
        this.f43157u = baselineLayout;
        TextView textView = (TextView) findViewById(2131362383);
        this.f43158v = textView;
        TextView textView2 = (TextView) findViewById(2131362382);
        this.f43159w = textView2;
        float dimension = getResources().getDimension(2131165291);
        float dimension2 = getResources().getDimension(2131165290);
        BaselineLayout baselineLayout2 = new BaselineLayout(getContext(), null, 0);
        baselineLayout2.f27121a = -1;
        this.f43160x = baselineLayout2;
        baselineLayout2.setVisibility(8);
        this.f43160x.setDuplicateParentStateEnabled(true);
        this.f43160x.setMeasurePaddingFromBaseline(this.f43141g0);
        TextView textView3 = new TextView(getContext());
        this.f43161y = textView3;
        textView3.setMaxLines(1);
        TextView textView4 = this.f43161y;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.f43161y.setDuplicateParentStateEnabled(true);
        this.f43161y.setIncludeFontPadding(false);
        this.f43161y.setGravity(16);
        this.f43161y.setTextSize(dimension);
        TextView textView5 = new TextView(getContext());
        this.f43162z = textView5;
        textView5.setMaxLines(1);
        this.f43162z.setEllipsize(truncateAt);
        this.f43162z.setDuplicateParentStateEnabled(true);
        this.f43162z.setVisibility(4);
        this.f43162z.setIncludeFontPadding(false);
        this.f43162z.setGravity(16);
        this.f43162z.setTextSize(dimension2);
        this.f43160x.addView(this.f43161y);
        this.f43160x.addView(this.f43162z);
        this.f43105A = baselineLayout;
        setBackgroundResource(getItemBackgroundResId());
        this.f43134d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f43136e = baselineLayout.getPaddingBottom();
        this.f43138f = 0;
        this.f43140g = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.f43161y.setImportantForAccessibility(2);
        this.f43162z.setImportantForAccessibility(2);
        setFocusable(true);
        m28737a();
        this.f43124T = getResources().getDimensionPixelSize(2131165887);
        linearLayout.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0586Iu((C0581Ip) this, 2));
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < indexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof AbstractC10568d71) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconWidth() {
        C0986Ol c0986Ol = this.f43129a0;
        int minimumWidth = c0986Ol == null ? 0 : c0986Ol.getMinimumWidth() - this.f43129a0.f11107e.f12647b.f11856w.intValue();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f43155s.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f43156t.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    /* renamed from: i */
    public static void m28736i(View view, int i, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i2;
        layoutParams.gravity = i3;
        view.setLayoutParams(layoutParams);
    }

    private void setLabelPivots(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    /* renamed from: a */
    public final void m28737a() {
        float textSize = this.f43158v.getTextSize();
        float textSize2 = this.f43159w.getTextSize();
        this.f43142h = textSize - textSize2;
        this.f43144i = (textSize2 * 1.0f) / textSize;
        this.f43146j = (textSize * 1.0f) / textSize2;
        float textSize3 = this.f43161y.getTextSize();
        float textSize4 = this.f43162z.getTextSize();
        this.f43147k = textSize3 - textSize4;
        this.f43148l = (textSize4 * 1.0f) / textSize3;
        this.f43149m = (textSize3 * 1.0f) / textSize4;
    }

    @Override // p000.KZ0
    /* renamed from: b */
    public final void mo4152b(C13566vZ0 c13566vZ0) {
        this.f43113I = c13566vZ0;
        setCheckable(c13566vZ0.isCheckable());
        setChecked(c13566vZ0.isChecked());
        setEnabled(c13566vZ0.isEnabled());
        setIcon(c13566vZ0.getIcon());
        setTitle(c13566vZ0.f59119e);
        setId(c13566vZ0.f59115a);
        if (!TextUtils.isEmpty(c13566vZ0.f59131q)) {
            setContentDescription(c13566vZ0.f59131q);
        }
        AbstractC13739wc2.m35482a(this, !TextUtils.isEmpty(c13566vZ0.f59132r) ? c13566vZ0.f59132r : c13566vZ0.f59119e);
        m28747m();
        this.f43128a = true;
    }

    /* renamed from: c */
    public final void m28738c() {
        Drawable drawable = this.f43132c;
        RippleDrawable rippleDrawable = null;
        boolean z = true;
        if (this.f43130b != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f43120P && getActiveIndicatorDrawable() != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(AbstractC12557pJ1.m33213b(this.f43130b), null, activeIndicatorDrawable);
                z = false;
            } else if (drawable == null) {
                ColorStateList colorStateList = this.f43130b;
                int[] iArr = AbstractC12557pJ1.f54718d;
                int m33212a = AbstractC12557pJ1.m33212a(colorStateList, AbstractC12557pJ1.f54717c);
                int[] iArr2 = AbstractC12557pJ1.f54716b;
                drawable = new RippleDrawable(new ColorStateList(new int[][]{iArr, iArr2, StateSet.NOTHING}, new int[]{m33212a, AbstractC12557pJ1.m33212a(colorStateList, iArr2), AbstractC12557pJ1.m33212a(colorStateList, AbstractC12557pJ1.f54715a)}), null, null);
            }
        }
        FrameLayout frameLayout = this.f43155s;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setForeground(rippleDrawable);
        setBackground(drawable);
        setDefaultFocusHighlightEnabled(z);
    }

    /* renamed from: d */
    public final void m28739d(float f, float f2) {
        Y81 y81 = this.f43118N;
        y81.getClass();
        float m32015a = AbstractC7547kd.m32015a(0.4f, 1.0f, f);
        View view = this.f43154r;
        view.setScaleX(m32015a);
        view.setScaleY(y81.mo8453m(f));
        view.setAlpha(AbstractC7547kd.m32016b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.8f : 0.0f, f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1.0f : 0.2f, f));
        this.f43119O = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f43120P) {
            this.f43155s.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    public final void m28740e() {
        int i = this.f43156t.getLayoutParams().width > 0 ? this.f43140g : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f43160x.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
            layoutParams.leftMargin = getLayoutDirection() != 1 ? i : 0;
        }
    }

    /* renamed from: f */
    public final void m28741f(TextView textView, TextView textView2, float f, float f2) {
        m28736i(this.f43152p, this.f43131b0 == 0 ? (int) (this.f43134d + f2) : 0, 0, this.f43135d0);
        int i = this.f43131b0;
        m28736i(this.f43153q, i == 0 ? 0 : this.f43145i0.top, i == 0 ? 0 : this.f43145i0.bottom, i == 0 ? 17 : 8388627);
        int i2 = this.f43136e;
        BaselineLayout baselineLayout = this.f43157u;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), i2);
        this.f43105A.setVisibility(0);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        textView.setVisibility(0);
        textView2.setScaleX(f);
        textView2.setScaleY(f);
        textView2.setVisibility(4);
    }

    /* renamed from: g */
    public final void m28742g() {
        int i = this.f43134d;
        m28736i(this.f43152p, i, i, this.f43131b0 == 0 ? 17 : this.f43135d0);
        m28736i(this.f43153q, 0, 0, 17);
        BaselineLayout baselineLayout = this.f43157u;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), 0);
        this.f43105A.setVisibility(8);
    }

    public Drawable getActiveIndicatorDrawable() {
        return this.f43154r.getBackground();
    }

    public C0986Ol getBadge() {
        return this.f43129a0;
    }

    public BaselineLayout getExpandedLabelGroup() {
        return this.f43160x;
    }

    public int getItemBackgroundResId() {
        return 2131231250;
    }

    @Override // p000.KZ0
    public C13566vZ0 getItemData() {
        return this.f43113I;
    }

    public int getItemDefaultMarginResId() {
        return 2131166196;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f43106B;
    }

    public BaselineLayout getLabelGroup() {
        return this.f43157u;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        LinearLayout linearLayout = this.f43152p;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        return linearLayout.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        if (this.f43131b0 == 1) {
            LinearLayout linearLayout = this.f43153q;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            return linearLayout.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        BaselineLayout baselineLayout = this.f43157u;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), baselineLayout.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28743h(android.widget.TextView r5, int r6) {
        /*
            r4 = this;
            boolean r0 = r4.f43143h0
            if (r0 == 0) goto L8
            r5.setTextAppearance(r6)
            return
        L8:
            r5.setTextAppearance(r6)
            android.content.Context r0 = r5.getContext()
            r1 = 0
            if (r6 != 0) goto L13
            goto L27
        L13:
            int[] r2 = p000.AbstractC10535cw1.f42942x
            android.content.res.TypedArray r6 = r0.obtainStyledAttributes(r6, r2)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            boolean r3 = r6.getValue(r1, r2)
            r6.recycle()
            if (r3 != 0) goto L29
        L27:
            r6 = r1
            goto L54
        L29:
            int r6 = r2.getComplexUnit()
            r3 = 2
            if (r6 != r3) goto L46
            int r6 = r2.data
            float r6 = android.util.TypedValue.complexToFloat(r6)
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r6 = r6 * r0
            int r6 = java.lang.Math.round(r6)
            goto L54
        L46:
            int r6 = r2.data
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r6 = android.util.TypedValue.complexToDimensionPixelSize(r6, r0)
        L54:
            if (r6 == 0) goto L5a
            float r6 = (float) r6
            r5.setTextSize(r1, r6)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10568d71.m28743h(android.widget.TextView, int):void");
    }

    /* renamed from: j */
    public final void m28744j(View view) {
        if (this.f43129a0 != null) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                C0986Ol c0986Ol = this.f43129a0;
                if (c0986Ol != null) {
                    if (c0986Ol.m5367d() != null) {
                        c0986Ol.m5367d().setForeground(null);
                    } else {
                        view.getOverlay().remove(c0986Ol);
                    }
                }
            }
            this.f43129a0 = null;
        }
    }

    /* renamed from: k */
    public final void m28745k(int i) {
        if (i > 0 || getVisibility() != 0) {
            int min = Math.min(this.f43121Q, i - (this.f43126V * 2));
            int i2 = this.f43122R;
            if (this.f43131b0 == 1) {
                int i3 = i - (this.f43127W * 2);
                int i4 = this.f43123S;
                if (i4 != -1) {
                    i3 = i4 == -2 ? this.f43152p.getMeasuredWidth() : Math.min(i4, i3);
                }
                min = i3;
                i2 = Math.max(this.f43124T, this.f43153q.getMeasuredHeight());
            }
            View view = this.f43154r;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (this.f43125U && this.f43150n == 2) {
                i2 = min;
            }
            layoutParams.height = i2;
            layoutParams.width = Math.max(0, min);
            view.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: l */
    public final void m28746l(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        m28743h(textView, i);
        m28737a();
        textView.setMinimumHeight(AbstractC1609YI.m8534p(i, textView.getContext()));
        ColorStateList colorStateList = this.f43111G;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.f43159w;
        textView2.setTypeface(textView2.getTypeface(), this.f43112H ? 1 : 0);
        TextView textView3 = this.f43162z;
        textView3.setTypeface(textView3.getTypeface(), this.f43112H ? 1 : 0);
    }

    /* renamed from: m */
    public final void m28747m() {
        C13566vZ0 c13566vZ0 = this.f43113I;
        if (c13566vZ0 != null) {
            setVisibility((!c13566vZ0.isVisible() || (!this.f43137e0 && this.f43139f0)) ? 8 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C13566vZ0 c13566vZ0 = this.f43113I;
        if (c13566vZ0 != null && c13566vZ0.isCheckable() && this.f43113I.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f43102j0);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0986Ol c0986Ol = this.f43129a0;
        if (c0986Ol != null && c0986Ol.isVisible()) {
            C13566vZ0 c13566vZ0 = this.f43113I;
            CharSequence charSequence = c13566vZ0.f59119e;
            if (!TextUtils.isEmpty(c13566vZ0.f59131q)) {
                charSequence = this.f43113I.f59131q;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) charSequence);
            sb.append(", ");
            C0986Ol c0986Ol2 = this.f43129a0;
            C1122Ql c1122Ql = c0986Ol2.f11107e;
            Object obj = null;
            if (c0986Ol2.isVisible()) {
                boolean m6092a = c1122Ql.m6092a();
                C1051Pl c1051Pl = c1122Ql.f12647b;
                if (m6092a) {
                    obj = c1051Pl.f11848o;
                    if (obj == null) {
                        obj = c0986Ol2.f11107e.f12647b.f11843j;
                    }
                } else if (!c0986Ol2.m5370g()) {
                    obj = c1051Pl.f11849p;
                } else if (c1051Pl.f11850q != 0 && (context = (Context) c0986Ol2.f11103a.get()) != null) {
                    if (c0986Ol2.f11110h != -2) {
                        int m5368e = c0986Ol2.m5368e();
                        int i = c0986Ol2.f11110h;
                        if (m5368e > i) {
                            obj = context.getString(c1051Pl.f11851r, Integer.valueOf(i));
                        }
                    }
                    obj = context.getResources().getQuantityString(c1051Pl.f11850q, c0986Ol2.m5368e(), Integer.valueOf(c0986Ol2.m5368e()));
                }
            }
            sb.append(obj);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) Ow2.m5453v(0, 1, getItemVisiblePosition(), 1, isSelected()).f11278a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C1267T2.f14329g.f14342a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(2131951915));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new RunnableC8598zt(this, i, 3));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        this.f43154r.setBackground(drawable);
        m28738c();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.f43120P = z;
        m28738c();
        this.f43154r.setVisibility(z ? 0 : 8);
        requestLayout();
    }

    public void setActiveIndicatorExpandedHeight(int i) {
        this.f43124T = i;
        m28745k(getWidth());
    }

    public void setActiveIndicatorExpandedMarginHorizontal(int i) {
        this.f43127W = i;
        if (this.f43131b0 == 1) {
            setPadding(i, 0, i, 0);
        }
        m28745k(getWidth());
    }

    public void setActiveIndicatorExpandedPadding(Rect rect) {
        this.f43145i0 = rect;
    }

    public void setActiveIndicatorExpandedWidth(int i) {
        this.f43123S = i;
        m28745k(getWidth());
    }

    public void setActiveIndicatorHeight(int i) {
        this.f43122R = i;
        m28745k(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.f43138f != i) {
            this.f43138f = i;
            ((LinearLayout.LayoutParams) this.f43157u.getLayoutParams()).topMargin = i;
            if (this.f43160x.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f43160x.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
                if (getLayoutDirection() == 1) {
                    i = 0;
                }
                layoutParams.leftMargin = i;
                requestLayout();
            }
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.f43126V = i;
        m28745k(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.f43125U = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.f43121Q = i;
        m28745k(getWidth());
    }

    public void setBadge(C0986Ol c0986Ol) {
        C0986Ol c0986Ol2 = this.f43129a0;
        if (c0986Ol2 == c0986Ol) {
            return;
        }
        ImageView imageView = this.f43156t;
        if (c0986Ol2 != null && imageView != null) {
            AbstractC6925S.m30769z("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            m28744j(imageView);
        }
        this.f43129a0 = c0986Ol;
        int i = this.f43133c0;
        C1122Ql c1122Ql = c0986Ol.f11107e;
        if (c1122Ql.f12657l != i) {
            c1122Ql.f12657l = i;
            c0986Ol.m5375l();
        }
        if (imageView == null || this.f43129a0 == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        C0986Ol c0986Ol3 = this.f43129a0;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        c0986Ol3.setBounds(rect);
        c0986Ol3.m5374k(imageView, null);
        if (c0986Ol3.m5367d() != null) {
            c0986Ol3.m5367d().setForeground(c0986Ol3);
        } else {
            imageView.getOverlay().add(c0986Ol3);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        TextView textView = this.f43159w;
        setLabelPivots(textView);
        TextView textView2 = this.f43158v;
        setLabelPivots(textView2);
        TextView textView3 = this.f43162z;
        setLabelPivots(textView3);
        TextView textView4 = this.f43161y;
        setLabelPivots(textView4);
        float f = z ? 1.0f : 0.0f;
        if (this.f43120P && this.f43128a && isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.f43117M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f43117M = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f43119O, f);
            this.f43117M = ofFloat;
            ofFloat.addUpdateListener(new C10241b71(this, f));
            this.f43117M.setInterpolator(AbstractC8978Ga2.m2693e0(getContext(), 2130969606, AbstractC7547kd.f51028b));
            this.f43117M.setDuration(AbstractC8978Ga2.m2691d0(getContext(), 2130969590, getResources().getInteger(2131427377)));
            this.f43117M.start();
        } else {
            m28739d(f, f);
        }
        float f2 = this.f43142h;
        float f3 = this.f43144i;
        float f4 = this.f43146j;
        if (this.f43131b0 == 1) {
            f2 = this.f43147k;
            f3 = this.f43148l;
            f4 = this.f43149m;
            textView = textView3;
            textView2 = textView4;
        }
        int i = this.f43150n;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        m28742g();
                    }
                } else if (z) {
                    m28741f(textView, textView2, f3, f2);
                } else {
                    m28741f(textView2, textView, f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
            } else if (z) {
                m28741f(textView, textView2, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            } else {
                m28742g();
            }
        } else if (this.f43151o) {
            if (z) {
                m28741f(textView, textView2, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            } else {
                m28742g();
            }
        } else if (z) {
            m28741f(textView, textView2, f3, f2);
        } else {
            m28741f(textView2, textView, f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f43158v.setEnabled(z);
        this.f43159w.setEnabled(z);
        this.f43161y.setEnabled(z);
        this.f43162z.setEnabled(z);
        this.f43156t.setEnabled(z);
    }

    @Override // p000.InterfaceC11057g71
    public void setExpanded(boolean z) {
        this.f43137e0 = z;
        m28747m();
    }

    public void setHorizontalTextAppearanceActive(int i) {
        this.f43109E = i;
        if (i == 0) {
            i = this.f43107C;
        }
        m28746l(this.f43162z, i);
    }

    public void setHorizontalTextAppearanceInactive(int i) {
        this.f43110F = i;
        if (i == 0) {
            i = this.f43108D;
        }
        TextView textView = this.f43161y;
        if (textView == null) {
            return;
        }
        m28743h(textView, i);
        m28737a();
        textView.setMinimumHeight(AbstractC1609YI.m8534p(i, textView.getContext()));
        ColorStateList colorStateList = this.f43111G;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f43115K) {
            return;
        }
        this.f43115K = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f43116L = drawable;
            ColorStateList colorStateList = this.f43114J;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f43156t.setImageDrawable(drawable);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        if (this.f43140g != i) {
            this.f43140g = i;
            m28740e();
            requestLayout();
        }
    }

    public void setIconSize(int i) {
        ImageView imageView = this.f43156t;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
        m28740e();
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f43114J = colorStateList;
        if (this.f43113I == null || (drawable = this.f43116L) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.f43116L.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : getContext().getDrawable(i));
    }

    public void setItemGravity(int i) {
        this.f43135d0 = i;
        requestLayout();
    }

    public void setItemIconGravity(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.f43131b0 != i) {
            this.f43131b0 = i;
            this.f43133c0 = 0;
            BaselineLayout baselineLayout = this.f43157u;
            this.f43105A = baselineLayout;
            LinearLayout linearLayout = this.f43153q;
            int i8 = 8;
            if (i == 1) {
                if (this.f43160x.getParent() == null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    linearLayout.addView(this.f43160x, layoutParams);
                    m28740e();
                }
                Rect rect = this.f43145i0;
                int i9 = rect.left;
                int i10 = rect.right;
                int i11 = rect.top;
                i2 = rect.bottom;
                this.f43133c0 = 1;
                int i12 = this.f43127W;
                this.f43105A = this.f43160x;
                i6 = i11;
                i5 = i10;
                i4 = i9;
                i3 = i12;
                i7 = 0;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 8;
                i8 = 0;
            }
            baselineLayout.setVisibility(i8);
            this.f43160x.setVisibility(i7);
            ((FrameLayout.LayoutParams) this.f43152p.getLayoutParams()).gravity = this.f43135d0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.leftMargin = i4;
            layoutParams2.rightMargin = i5;
            layoutParams2.topMargin = i6;
            layoutParams2.bottomMargin = i2;
            setPadding(i3, 0, i3, 0);
            m28745k(getWidth());
            m28738c();
        }
    }

    public void setItemPaddingBottom(int i) {
        if (this.f43136e != i) {
            this.f43136e = i;
            C13566vZ0 c13566vZ0 = this.f43113I;
            if (c13566vZ0 != null) {
                setChecked(c13566vZ0.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.f43134d != i) {
            this.f43134d = i;
            C13566vZ0 c13566vZ0 = this.f43113I;
            if (c13566vZ0 != null) {
                setChecked(c13566vZ0.isChecked());
            }
        }
    }

    public void setItemPosition(int i) {
        this.f43106B = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f43130b = colorStateList;
        m28738c();
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.f43143h0 = z;
        setTextAppearanceActive(this.f43107C);
        setTextAppearanceInactive(this.f43108D);
        setHorizontalTextAppearanceActive(this.f43109E);
        setHorizontalTextAppearanceInactive(this.f43110F);
    }

    public void setLabelMaxLines(int i) {
        TextView textView = this.f43158v;
        textView.setMaxLines(i);
        TextView textView2 = this.f43159w;
        textView2.setMaxLines(i);
        this.f43161y.setMaxLines(i);
        this.f43162z.setMaxLines(i);
        if (Build.VERSION.SDK_INT > 34) {
            textView.setGravity(17);
            textView2.setGravity(17);
        } else if (i > 1) {
            textView.setEllipsize(null);
            textView2.setEllipsize(null);
            textView.setGravity(17);
            textView2.setGravity(17);
        } else {
            textView.setGravity(16);
            textView2.setGravity(16);
        }
        requestLayout();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f43150n != i) {
            this.f43150n = i;
            if (this.f43125U && i == 2) {
                this.f43118N = f43104l0;
            } else {
                this.f43118N = f43103k0;
            }
            m28745k(getWidth());
            C13566vZ0 c13566vZ0 = this.f43113I;
            if (c13566vZ0 != null) {
                setChecked(c13566vZ0.isChecked());
            }
        }
    }

    public void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.f43141g0 = z;
        this.f43157u.setMeasurePaddingFromBaseline(z);
        this.f43158v.setIncludeFontPadding(z);
        this.f43159w.setIncludeFontPadding(z);
        this.f43160x.setMeasurePaddingFromBaseline(z);
        this.f43161y.setIncludeFontPadding(z);
        this.f43162z.setIncludeFontPadding(z);
        requestLayout();
    }

    @Override // p000.InterfaceC11057g71
    public void setOnlyShowWhenExpanded(boolean z) {
        this.f43139f0 = z;
        m28747m();
    }

    public void setShifting(boolean z) {
        if (this.f43151o != z) {
            this.f43151o = z;
            C13566vZ0 c13566vZ0 = this.f43113I;
            if (c13566vZ0 != null) {
                setChecked(c13566vZ0.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        this.f43107C = i;
        m28746l(this.f43159w, i);
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        this.f43112H = z;
        setTextAppearanceActive(this.f43107C);
        setHorizontalTextAppearanceActive(this.f43109E);
        TextView textView = this.f43159w;
        textView.setTypeface(textView.getTypeface(), this.f43112H ? 1 : 0);
        TextView textView2 = this.f43162z;
        textView2.setTypeface(textView2.getTypeface(), this.f43112H ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i) {
        this.f43108D = i;
        TextView textView = this.f43158v;
        if (textView == null) {
            return;
        }
        m28743h(textView, i);
        m28737a();
        textView.setMinimumHeight(AbstractC1609YI.m8534p(i, textView.getContext()));
        ColorStateList colorStateList = this.f43111G;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f43111G = colorStateList;
        if (colorStateList != null) {
            this.f43158v.setTextColor(colorStateList);
            this.f43159w.setTextColor(colorStateList);
            this.f43161y.setTextColor(colorStateList);
            this.f43162z.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f43158v.setText(charSequence);
        this.f43159w.setText(charSequence);
        this.f43161y.setText(charSequence);
        this.f43162z.setText(charSequence);
        C13566vZ0 c13566vZ0 = this.f43113I;
        if (c13566vZ0 == null || TextUtils.isEmpty(c13566vZ0.f59131q)) {
            setContentDescription(charSequence);
        }
        C13566vZ0 c13566vZ02 = this.f43113I;
        if (c13566vZ02 != null && !TextUtils.isEmpty(c13566vZ02.f59132r)) {
            charSequence = this.f43113I.f59132r;
        }
        AbstractC13739wc2.m35482a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f43132c = drawable;
        m28738c();
    }
}
