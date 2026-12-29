package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;

/* renamed from: Pu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9504Pu0 {

    /* renamed from: A */
    public ColorStateList f12001A;

    /* renamed from: B */
    public Typeface f12002B;

    /* renamed from: a */
    public final int f12003a;

    /* renamed from: b */
    public final int f12004b;

    /* renamed from: c */
    public final int f12005c;

    /* renamed from: d */
    public final TimeInterpolator f12006d;

    /* renamed from: e */
    public final TimeInterpolator f12007e;

    /* renamed from: f */
    public final TimeInterpolator f12008f;

    /* renamed from: g */
    public final Context f12009g;

    /* renamed from: h */
    public final TextInputLayout f12010h;

    /* renamed from: i */
    public LinearLayout f12011i;

    /* renamed from: j */
    public int f12012j;

    /* renamed from: k */
    public FrameLayout f12013k;

    /* renamed from: l */
    public AnimatorSet f12014l;

    /* renamed from: m */
    public final float f12015m;

    /* renamed from: n */
    public int f12016n;

    /* renamed from: o */
    public int f12017o;

    /* renamed from: p */
    public CharSequence f12018p;

    /* renamed from: q */
    public boolean f12019q;

    /* renamed from: r */
    public C1634Yf f12020r;

    /* renamed from: s */
    public CharSequence f12021s;

    /* renamed from: t */
    public int f12022t;

    /* renamed from: u */
    public int f12023u;

    /* renamed from: v */
    public ColorStateList f12024v;

    /* renamed from: w */
    public CharSequence f12025w;

    /* renamed from: x */
    public boolean f12026x;

    /* renamed from: y */
    public C1634Yf f12027y;

    /* renamed from: z */
    public int f12028z;

    public C9504Pu0(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f12009g = context;
        this.f12010h = textInputLayout;
        this.f12015m = context.getResources().getDimensionPixelSize(2131165339);
        this.f12003a = AbstractC8978Ga2.m2691d0(context, 2130969600, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE);
        this.f12004b = AbstractC8978Ga2.m2691d0(context, 2130969596, 167);
        this.f12005c = AbstractC8978Ga2.m2691d0(context, 2130969600, 167);
        this.f12006d = AbstractC8978Ga2.m2693e0(context, 2130969605, AbstractC7547kd.f51030d);
        LinearInterpolator linearInterpolator = AbstractC7547kd.f51027a;
        this.f12007e = AbstractC8978Ga2.m2693e0(context, 2130969605, linearInterpolator);
        this.f12008f = AbstractC8978Ga2.m2693e0(context, 2130969608, linearInterpolator);
    }

    /* renamed from: a */
    public final void m5746a(C1634Yf c1634Yf, int i) {
        if (this.f12011i == null && this.f12013k == null) {
            Context context = this.f12009g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f12011i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f12011i;
            TextInputLayout textInputLayout = this.f12010h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f12013k = new FrameLayout(context);
            this.f12011i.addView(this.f12013k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                m5747b();
            }
        }
        if (i == 0 || i == 1) {
            this.f12013k.setVisibility(0);
            this.f12013k.addView(c1634Yf);
        } else {
            this.f12011i.addView(c1634Yf, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f12011i.setVisibility(0);
        this.f12012j++;
    }

    /* renamed from: b */
    public final void m5747b() {
        if (this.f12011i != null) {
            TextInputLayout textInputLayout = this.f12010h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f12009g;
                boolean m8539u = AbstractC1609YI.m8539u(context);
                LinearLayout linearLayout = this.f12011i;
                int paddingStart = editText.getPaddingStart();
                if (m8539u) {
                    paddingStart = context.getResources().getDimensionPixelSize(2131166062);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131166061);
                if (m8539u) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(2131166063);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (m8539u) {
                    paddingEnd = context.getResources().getDimensionPixelSize(2131166062);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    /* renamed from: c */
    public final void m5748c() {
        AnimatorSet animatorSet = this.f12014l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* renamed from: d */
    public final void m5749d(ArrayList arrayList, boolean z, C1634Yf c1634Yf, int i, int i2, int i3) {
        if (c1634Yf == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            boolean z2 = i3 == i;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c1634Yf, (Property<C1634Yf, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
            int i4 = this.f12005c;
            ofFloat.setDuration(z2 ? this.f12004b : i4);
            ofFloat.setInterpolator(z2 ? this.f12007e : this.f12008f);
            if (i == i3 && i2 != 0) {
                ofFloat.setStartDelay(i4);
            }
            arrayList.add(ofFloat);
            if (i3 != i || i2 == 0) {
                return;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(c1634Yf, (Property<C1634Yf, Float>) View.TRANSLATION_Y, -this.f12015m, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            ofFloat2.setDuration(this.f12003a);
            ofFloat2.setInterpolator(this.f12006d);
            ofFloat2.setStartDelay(i4);
            arrayList.add(ofFloat2);
        }
    }

    /* renamed from: e */
    public final TextView m5750e(int i) {
        if (i == 1) {
            return this.f12020r;
        }
        if (i != 2) {
            return null;
        }
        return this.f12027y;
    }

    /* renamed from: f */
    public final void m5751f() {
        this.f12018p = null;
        m5748c();
        if (this.f12016n == 1) {
            if (!this.f12026x || TextUtils.isEmpty(this.f12025w)) {
                this.f12017o = 0;
            } else {
                this.f12017o = 2;
            }
        }
        m5754i(this.f12016n, this.f12017o, m5753h(this.f12020r, ""));
    }

    /* renamed from: g */
    public final void m5752g(C1634Yf c1634Yf, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f12011i;
        if (linearLayout == null) {
            return;
        }
        if ((i == 0 || i == 1) && (frameLayout = this.f12013k) != null) {
            frameLayout.removeView(c1634Yf);
        } else {
            linearLayout.removeView(c1634Yf);
        }
        int i2 = this.f12012j - 1;
        this.f12012j = i2;
        LinearLayout linearLayout2 = this.f12011i;
        if (i2 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    /* renamed from: h */
    public final boolean m5753h(C1634Yf c1634Yf, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f12010h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f12017o == this.f12016n && c1634Yf != null && TextUtils.equals(c1634Yf.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* renamed from: i */
    public final void m5754i(int i, int i2, boolean z) {
        TextView m5750e;
        TextView m5750e2;
        C9504Pu0 c9504Pu0 = this;
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            c9504Pu0.f12014l = animatorSet;
            ArrayList arrayList = new ArrayList();
            c9504Pu0.m5749d(arrayList, c9504Pu0.f12026x, c9504Pu0.f12027y, 2, i, i2);
            c9504Pu0.m5749d(arrayList, c9504Pu0.f12019q, c9504Pu0.f12020r, 1, i, i2);
            int size = arrayList.size();
            long j = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Animator animator = (Animator) arrayList.get(i3);
                j = Math.max(j, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
            ofInt.setDuration(j);
            arrayList.add(0, ofInt);
            animatorSet.playTogether(arrayList);
            C9450Ou0 c9450Ou0 = new C9450Ou0(this, i2, m5750e(i), i, c9504Pu0.m5750e(i2));
            c9504Pu0 = this;
            animatorSet.addListener(c9450Ou0);
            animatorSet.start();
        } else if (i != i2) {
            if (i2 != 0 && (m5750e2 = c9504Pu0.m5750e(i2)) != null) {
                m5750e2.setVisibility(0);
                m5750e2.setAlpha(1.0f);
            }
            if (i != 0 && (m5750e = m5750e(i)) != null) {
                m5750e.setVisibility(4);
                if (i == 1) {
                    m5750e.setText((CharSequence) null);
                }
            }
            c9504Pu0.f12016n = i2;
        }
        TextInputLayout textInputLayout = c9504Pu0.f12010h;
        textInputLayout.m16472t();
        textInputLayout.m16475w(z, false);
        textInputLayout.m16478z();
    }
}
