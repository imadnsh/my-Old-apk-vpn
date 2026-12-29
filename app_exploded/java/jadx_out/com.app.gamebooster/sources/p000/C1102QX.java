package p000;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: QX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1102QX extends R00 {

    /* renamed from: e */
    public final int f12509e;

    /* renamed from: f */
    public final int f12510f;

    /* renamed from: g */
    public final TimeInterpolator f12511g;

    /* renamed from: h */
    public AutoCompleteTextView f12512h;

    /* renamed from: i */
    public final ViewOnClickListenerC7924pv f12513i;

    /* renamed from: j */
    public final ViewOnFocusChangeListenerC0389Fx f12514j;

    /* renamed from: k */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC1036PX f12515k;

    /* renamed from: l */
    public boolean f12516l;

    /* renamed from: m */
    public boolean f12517m;

    /* renamed from: n */
    public boolean f12518n;

    /* renamed from: o */
    public long f12519o;

    /* renamed from: p */
    public AccessibilityManager f12520p;

    /* renamed from: q */
    public ValueAnimator f12521q;

    /* renamed from: r */
    public ValueAnimator f12522r;

    /* JADX WARN: Type inference failed for: r0v2, types: [PX] */
    public C1102QX(Q00 q00) {
        super(q00);
        this.f12513i = new ViewOnClickListenerC7924pv(this, 4);
        this.f12514j = new ViewOnFocusChangeListenerC0389Fx(this, 1);
        this.f12515k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: PX
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                C1102QX c1102qx = C1102QX.this;
                AutoCompleteTextView autoCompleteTextView = c1102qx.f12512h;
                if (autoCompleteTextView == null || H02.m2904C(autoCompleteTextView)) {
                    return;
                }
                c1102qx.f12848d.setImportantForAccessibility(z ? 2 : 1);
            }
        };
        this.f12519o = Long.MAX_VALUE;
        this.f12510f = AbstractC8978Ga2.m2691d0(q00.getContext(), 2130969599, 67);
        this.f12509e = AbstractC8978Ga2.m2691d0(q00.getContext(), 2130969599, 50);
        this.f12511g = AbstractC8978Ga2.m2693e0(q00.getContext(), 2130969608, AbstractC7547kd.f51027a);
    }

    @Override // p000.R00
    /* renamed from: a */
    public final void mo3701a() {
        if (this.f12520p.isTouchExplorationEnabled() && H02.m2904C(this.f12512h) && !this.f12848d.hasFocus()) {
            this.f12512h.dismissDropDown();
        }
        this.f12512h.post(new RunnableC1027PP(this, 7));
    }

    @Override // p000.R00
    /* renamed from: c */
    public final int mo3702c() {
        return 2131951867;
    }

    @Override // p000.R00
    /* renamed from: d */
    public final int mo3703d() {
        return 2131231241;
    }

    @Override // p000.R00
    /* renamed from: e */
    public final View.OnFocusChangeListener mo3704e() {
        return this.f12514j;
    }

    @Override // p000.R00
    /* renamed from: f */
    public final View.OnClickListener mo3705f() {
        return this.f12513i;
    }

    @Override // p000.R00
    /* renamed from: h */
    public final AccessibilityManager.TouchExplorationStateChangeListener mo6049h() {
        return this.f12515k;
    }

    @Override // p000.R00
    /* renamed from: i */
    public final boolean mo6050i(int i) {
        return i != 0;
    }

    @Override // p000.R00
    /* renamed from: j */
    public final boolean mo6051j() {
        return this.f12516l;
    }

    @Override // p000.R00
    /* renamed from: l */
    public final boolean mo6052l() {
        return this.f12518n;
    }

    @Override // p000.R00
    /* renamed from: m */
    public final void mo3707m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f12512h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new ViewOnTouchListenerC0438Gb(this, 1));
        this.f12512h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: OX
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                C1102QX c1102qx = C1102QX.this;
                c1102qx.f12517m = true;
                c1102qx.f12519o = SystemClock.uptimeMillis();
                c1102qx.m6055t(false);
            }
        });
        this.f12512h.setThreshold(0);
        TextInputLayout textInputLayout = this.f12845a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!H02.m2904C(editText) && this.f12520p.isTouchExplorationEnabled()) {
            this.f12848d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // p000.R00
    /* renamed from: n */
    public final void mo6053n(C1592Y2 c1592y2) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
        if (!H02.m2904C(this.f12512h)) {
            c1592y2.m8371n(Spinner.class.getName());
        }
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // p000.R00
    /* renamed from: o */
    public final void mo6054o(AccessibilityEvent accessibilityEvent) {
        if (!this.f12520p.isEnabled() || H02.m2904C(this.f12512h)) {
            return;
        }
        boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f12518n && !this.f12512h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z) {
            m6056u();
            this.f12517m = true;
            this.f12519o = SystemClock.uptimeMillis();
        }
    }

    @Override // p000.R00
    /* renamed from: r */
    public final void mo3709r() {
        int i = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        TimeInterpolator timeInterpolator = this.f12511g;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(this.f12510f);
        ofFloat.addUpdateListener(new C1551XP(this, i));
        this.f12522r = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(this.f12509e);
        ofFloat2.addUpdateListener(new C1551XP(this, i));
        this.f12521q = ofFloat2;
        ofFloat2.addListener(new C8277v3(this, 2));
        this.f12520p = (AccessibilityManager) this.f12847c.getSystemService("accessibility");
    }

    @Override // p000.R00
    /* renamed from: s */
    public final void mo3710s() {
        AutoCompleteTextView autoCompleteTextView = this.f12512h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f12512h.setOnDismissListener(null);
        }
    }

    /* renamed from: t */
    public final void m6055t(boolean z) {
        if (this.f12518n != z) {
            this.f12518n = z;
            this.f12522r.cancel();
            this.f12521q.start();
        }
    }

    /* renamed from: u */
    public final void m6056u() {
        if (this.f12512h == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis() - this.f12519o;
        if (uptimeMillis < 0 || uptimeMillis > 300) {
            this.f12517m = false;
        }
        if (this.f12517m) {
            this.f12517m = false;
            return;
        }
        m6055t(!this.f12518n);
        if (!this.f12518n) {
            this.f12512h.dismissDropDown();
        } else {
            this.f12512h.requestFocus();
            this.f12512h.showDropDown();
        }
    }
}
