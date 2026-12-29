package p000;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.unity3d.services.UnityAdsConstants;
import org.apache.commons.net.ftp.FTPReply;

/* renamed from: Ix */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0589Ix extends R00 {

    /* renamed from: e */
    public final int f6733e;

    /* renamed from: f */
    public final int f6734f;

    /* renamed from: g */
    public final TimeInterpolator f6735g;

    /* renamed from: h */
    public final TimeInterpolator f6736h;

    /* renamed from: i */
    public EditText f6737i;

    /* renamed from: j */
    public final ViewOnClickListenerC7924pv f6738j;

    /* renamed from: k */
    public final ViewOnFocusChangeListenerC0389Fx f6739k;

    /* renamed from: l */
    public AnimatorSet f6740l;

    /* renamed from: m */
    public ValueAnimator f6741m;

    public C0589Ix(Q00 q00) {
        super(q00);
        this.f6738j = new ViewOnClickListenerC7924pv(this, 1);
        this.f6739k = new ViewOnFocusChangeListenerC0389Fx(this, 0);
        this.f6733e = AbstractC8978Ga2.m2691d0(q00.getContext(), 2130969599, 100);
        this.f6734f = AbstractC8978Ga2.m2691d0(q00.getContext(), 2130969599, FTPReply.FILE_STATUS_OK);
        this.f6735g = AbstractC8978Ga2.m2693e0(q00.getContext(), 2130969608, AbstractC7547kd.f51027a);
        this.f6736h = AbstractC8978Ga2.m2693e0(q00.getContext(), 2130969606, AbstractC7547kd.f51030d);
    }

    @Override // p000.R00
    /* renamed from: a */
    public final void mo3701a() {
        if (this.f12846b.f12137p != null) {
            return;
        }
        m3711t(m3712u());
    }

    @Override // p000.R00
    /* renamed from: c */
    public final int mo3702c() {
        return 2131951764;
    }

    @Override // p000.R00
    /* renamed from: d */
    public final int mo3703d() {
        return 2131231244;
    }

    @Override // p000.R00
    /* renamed from: e */
    public final View.OnFocusChangeListener mo3704e() {
        return this.f6739k;
    }

    @Override // p000.R00
    /* renamed from: f */
    public final View.OnClickListener mo3705f() {
        return this.f6738j;
    }

    @Override // p000.R00
    /* renamed from: g */
    public final View.OnFocusChangeListener mo3706g() {
        return this.f6739k;
    }

    @Override // p000.R00
    /* renamed from: m */
    public final void mo3707m(EditText editText) {
        this.f6737i = editText;
        this.f12845a.setEndIconVisible(m3712u());
    }

    @Override // p000.R00
    /* renamed from: p */
    public final void mo3708p(boolean z) {
        if (this.f12846b.f12137p == null) {
            return;
        }
        m3711t(z);
    }

    @Override // p000.R00
    /* renamed from: r */
    public final void mo3709r() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.f6736h);
        ofFloat.setDuration(this.f6734f);
        final int i = 1;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: Gx

            /* renamed from: b */
            public final /* synthetic */ C0589Ix f5378b;

            {
                this.f5378b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i) {
                    case 0:
                        C0589Ix c0589Ix = this.f5378b;
                        c0589Ix.getClass();
                        c0589Ix.f12848d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0589Ix c0589Ix2 = this.f5378b;
                        c0589Ix2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0589Ix2.f12848d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        TimeInterpolator timeInterpolator = this.f6735g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i2 = this.f6733e;
        ofFloat2.setDuration(i2);
        final int i3 = 0;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: Gx

            /* renamed from: b */
            public final /* synthetic */ C0589Ix f5378b;

            {
                this.f5378b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        C0589Ix c0589Ix = this.f5378b;
                        c0589Ix.getClass();
                        c0589Ix.f12848d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0589Ix c0589Ix2 = this.f5378b;
                        c0589Ix2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0589Ix2.f12848d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f6740l = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.f6740l.addListener(new C0526Hx(this, i3));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(i2);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: Gx

            /* renamed from: b */
            public final /* synthetic */ C0589Ix f5378b;

            {
                this.f5378b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        C0589Ix c0589Ix = this.f5378b;
                        c0589Ix.getClass();
                        c0589Ix.f12848d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0589Ix c0589Ix2 = this.f5378b;
                        c0589Ix2.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0589Ix2.f12848d;
                        checkableImageButton.setScaleX(floatValue);
                        checkableImageButton.setScaleY(floatValue);
                        break;
                }
            }
        });
        this.f6741m = ofFloat3;
        ofFloat3.addListener(new C0526Hx(this, i));
    }

    @Override // p000.R00
    /* renamed from: s */
    public final void mo3710s() {
        EditText editText = this.f6737i;
        if (editText != null) {
            editText.post(new RunnableC7512k5(this, 15));
        }
    }

    /* renamed from: t */
    public final void m3711t(boolean z) {
        boolean z2 = this.f12846b.m5801d() == z;
        if (z && !this.f6740l.isRunning()) {
            this.f6741m.cancel();
            this.f6740l.start();
            if (z2) {
                this.f6740l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.f6740l.cancel();
        this.f6741m.start();
        if (z2) {
            this.f6741m.end();
        }
    }

    /* renamed from: u */
    public final boolean m3712u() {
        EditText editText = this.f6737i;
        if (editText != null) {
            return (editText.hasFocus() || this.f12848d.hasFocus()) && this.f6737i.getText().length() > 0;
        }
        return false;
    }
}
