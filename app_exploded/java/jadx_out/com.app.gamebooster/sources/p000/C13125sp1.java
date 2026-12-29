package p000;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: sp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13125sp1 {

    /* renamed from: A */
    public boolean f57235A;

    /* renamed from: B */
    public boolean f57236B;

    /* renamed from: a */
    public final C12307np1 f57238a;

    /* renamed from: b */
    public final View f57239b;

    /* renamed from: c */
    public final ViewGroup f57240c;

    /* renamed from: d */
    public final ViewGroup f57241d;

    /* renamed from: e */
    public final ViewGroup f57242e;

    /* renamed from: f */
    public final ViewGroup f57243f;

    /* renamed from: g */
    public final ViewGroup f57244g;

    /* renamed from: h */
    public final ViewGroup f57245h;

    /* renamed from: i */
    public final ViewGroup f57246i;

    /* renamed from: j */
    public final View f57247j;

    /* renamed from: k */
    public final View f57248k;

    /* renamed from: l */
    public final AnimatorSet f57249l;

    /* renamed from: m */
    public final AnimatorSet f57250m;

    /* renamed from: n */
    public final AnimatorSet f57251n;

    /* renamed from: o */
    public final AnimatorSet f57252o;

    /* renamed from: p */
    public final AnimatorSet f57253p;

    /* renamed from: q */
    public final ValueAnimator f57254q;

    /* renamed from: r */
    public final ValueAnimator f57255r;

    /* renamed from: s */
    public final RunnableC12473op1 f57256s;

    /* renamed from: t */
    public final RunnableC12473op1 f57257t;

    /* renamed from: v */
    public final RunnableC12473op1 f57259v;

    /* renamed from: x */
    public final ViewOnLayoutChangeListenerC0586Iu f57261x;

    /* renamed from: u */
    public final RunnableC12473op1 f57258u = new RunnableC12473op1(this, 4);

    /* renamed from: w */
    public final RunnableC12473op1 f57260w = new RunnableC12473op1(this, 6);

    /* renamed from: C */
    public boolean f57237C = true;

    /* renamed from: z */
    public int f57263z = 0;

    /* renamed from: y */
    public final ArrayList f57262y = new ArrayList();

    public C13125sp1(C12307np1 c12307np1) {
        this.f57238a = c12307np1;
        final int i = 0;
        this.f57256s = new RunnableC12473op1(this, i);
        final int i2 = 3;
        this.f57257t = new RunnableC12473op1(this, i2);
        int i3 = 5;
        this.f57259v = new RunnableC12473op1(this, i3);
        this.f57261x = new ViewOnLayoutChangeListenerC0586Iu(this, i3);
        final int i4 = 1;
        this.f57239b = c12307np1.findViewById(2131362164);
        this.f57240c = (ViewGroup) c12307np1.findViewById(2131362159);
        this.f57242e = (ViewGroup) c12307np1.findViewById(2131362175);
        ViewGroup viewGroup = (ViewGroup) c12307np1.findViewById(2131362157);
        this.f57241d = viewGroup;
        this.f57246i = (ViewGroup) c12307np1.findViewById(2131362200);
        View findViewById = c12307np1.findViewById(2131362187);
        this.f57247j = findViewById;
        this.f57243f = (ViewGroup) c12307np1.findViewById(2131362156);
        this.f57244g = (ViewGroup) c12307np1.findViewById(2131362167);
        this.f57245h = (ViewGroup) c12307np1.findViewById(2131362168);
        View findViewById2 = c12307np1.findViewById(2131362179);
        this.f57248k = findViewById2;
        View findViewById3 = c12307np1.findViewById(2131362178);
        if (findViewById2 != null && findViewById3 != null) {
            int i5 = 16;
            findViewById2.setOnClickListener(new ViewOnClickListenerC7924pv(this, i5));
            findViewById3.setOnClickListener(new ViewOnClickListenerC7924pv(this, i5));
        }
        final int i6 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pp1

            /* renamed from: b */
            public final /* synthetic */ C13125sp1 f55117b;

            {
                this.f55117b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i2) {
                    case 0:
                        C13125sp1 c13125sp1 = this.f55117b;
                        c13125sp1.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = c13125sp1.f57239b;
                        if (view != null) {
                            view.setAlpha(floatValue);
                        }
                        ViewGroup viewGroup2 = c13125sp1.f57240c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(floatValue);
                        }
                        ViewGroup viewGroup3 = c13125sp1.f57242e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(floatValue);
                            break;
                        }
                        break;
                    case 1:
                        C13125sp1 c13125sp12 = this.f55117b;
                        c13125sp12.getClass();
                        c13125sp12.m34430a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        C13125sp1 c13125sp13 = this.f55117b;
                        c13125sp13.getClass();
                        c13125sp13.m34430a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C13125sp1 c13125sp14 = this.f55117b;
                        c13125sp14.getClass();
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = c13125sp14.f57239b;
                        if (view2 != null) {
                            view2.setAlpha(floatValue2);
                        }
                        ViewGroup viewGroup4 = c13125sp14.f57240c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(floatValue2);
                        }
                        ViewGroup viewGroup5 = c13125sp14.f57242e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(floatValue2);
                            break;
                        }
                        break;
                }
            }
        });
        ofFloat.addListener(new C12799qp1(this, i));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pp1

            /* renamed from: b */
            public final /* synthetic */ C13125sp1 f55117b;

            {
                this.f55117b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i) {
                    case 0:
                        C13125sp1 c13125sp1 = this.f55117b;
                        c13125sp1.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = c13125sp1.f57239b;
                        if (view != null) {
                            view.setAlpha(floatValue);
                        }
                        ViewGroup viewGroup2 = c13125sp1.f57240c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(floatValue);
                        }
                        ViewGroup viewGroup3 = c13125sp1.f57242e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(floatValue);
                            break;
                        }
                        break;
                    case 1:
                        C13125sp1 c13125sp12 = this.f55117b;
                        c13125sp12.getClass();
                        c13125sp12.m34430a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        C13125sp1 c13125sp13 = this.f55117b;
                        c13125sp13.getClass();
                        c13125sp13.m34430a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C13125sp1 c13125sp14 = this.f55117b;
                        c13125sp14.getClass();
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = c13125sp14.f57239b;
                        if (view2 != null) {
                            view2.setAlpha(floatValue2);
                        }
                        ViewGroup viewGroup4 = c13125sp14.f57240c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(floatValue2);
                        }
                        ViewGroup viewGroup5 = c13125sp14.f57242e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(floatValue2);
                            break;
                        }
                        break;
                }
            }
        });
        ofFloat2.addListener(new C12799qp1(this, i4));
        Resources resources = c12307np1.getResources();
        float dimension = resources.getDimension(2131165366) - resources.getDimension(2131165371);
        float dimension2 = resources.getDimension(2131165366);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f57249l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new C12962rp1(this, c12307np1, i));
        animatorSet.play(ofFloat).with(m34428d(findViewById, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, dimension)).with(m34428d(viewGroup, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, dimension));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f57250m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new C12962rp1(this, c12307np1, i4));
        animatorSet2.play(m34428d(findViewById, dimension, dimension2)).with(m34428d(viewGroup, dimension, dimension2));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f57251n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new C12962rp1(this, c12307np1, i6));
        animatorSet3.play(ofFloat).with(m34428d(findViewById, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, dimension2)).with(m34428d(viewGroup, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, dimension2));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f57252o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new C12799qp1(this, i6));
        animatorSet4.play(ofFloat2).with(m34428d(findViewById, dimension, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)).with(m34428d(viewGroup, dimension, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f57253p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new C12799qp1(this, i2));
        animatorSet5.play(ofFloat2).with(m34428d(findViewById, dimension2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)).with(m34428d(viewGroup, dimension2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        this.f57254q = ofFloat3;
        ofFloat3.setDuration(250L);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pp1

            /* renamed from: b */
            public final /* synthetic */ C13125sp1 f55117b;

            {
                this.f55117b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i4) {
                    case 0:
                        C13125sp1 c13125sp1 = this.f55117b;
                        c13125sp1.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = c13125sp1.f57239b;
                        if (view != null) {
                            view.setAlpha(floatValue);
                        }
                        ViewGroup viewGroup2 = c13125sp1.f57240c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(floatValue);
                        }
                        ViewGroup viewGroup3 = c13125sp1.f57242e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(floatValue);
                            break;
                        }
                        break;
                    case 1:
                        C13125sp1 c13125sp12 = this.f55117b;
                        c13125sp12.getClass();
                        c13125sp12.m34430a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        C13125sp1 c13125sp13 = this.f55117b;
                        c13125sp13.getClass();
                        c13125sp13.m34430a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C13125sp1 c13125sp14 = this.f55117b;
                        c13125sp14.getClass();
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = c13125sp14.f57239b;
                        if (view2 != null) {
                            view2.setAlpha(floatValue2);
                        }
                        ViewGroup viewGroup4 = c13125sp14.f57240c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(floatValue2);
                        }
                        ViewGroup viewGroup5 = c13125sp14.f57242e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(floatValue2);
                            break;
                        }
                        break;
                }
            }
        });
        ofFloat3.addListener(new C12799qp1(this, 4));
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f57255r = ofFloat4;
        ofFloat4.setDuration(250L);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pp1

            /* renamed from: b */
            public final /* synthetic */ C13125sp1 f55117b;

            {
                this.f55117b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i6) {
                    case 0:
                        C13125sp1 c13125sp1 = this.f55117b;
                        c13125sp1.getClass();
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = c13125sp1.f57239b;
                        if (view != null) {
                            view.setAlpha(floatValue);
                        }
                        ViewGroup viewGroup2 = c13125sp1.f57240c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(floatValue);
                        }
                        ViewGroup viewGroup3 = c13125sp1.f57242e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(floatValue);
                            break;
                        }
                        break;
                    case 1:
                        C13125sp1 c13125sp12 = this.f55117b;
                        c13125sp12.getClass();
                        c13125sp12.m34430a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        C13125sp1 c13125sp13 = this.f55117b;
                        c13125sp13.getClass();
                        c13125sp13.m34430a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C13125sp1 c13125sp14 = this.f55117b;
                        c13125sp14.getClass();
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = c13125sp14.f57239b;
                        if (view2 != null) {
                            view2.setAlpha(floatValue2);
                        }
                        ViewGroup viewGroup4 = c13125sp14.f57240c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(floatValue2);
                        }
                        ViewGroup viewGroup5 = c13125sp14.f57242e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(floatValue2);
                            break;
                        }
                        break;
                }
            }
        });
        ofFloat4.addListener(new C12799qp1(this, 5));
    }

    /* renamed from: c */
    public static int m34427c(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + width;
    }

    /* renamed from: d */
    public static ObjectAnimator m34428d(View view, float f, float f2) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    /* renamed from: j */
    public static boolean m34429j(View view) {
        int id = view.getId();
        return id == 2131362157 || id == 2131362186 || id == 2131362177 || id == 2131362190 || id == 2131362191 || id == 2131362169 || id == 2131362170;
    }

    /* renamed from: a */
    public final void m34430a(float f) {
        ViewGroup viewGroup = this.f57245h;
        if (viewGroup != null) {
            viewGroup.setTranslationX((int) ((1.0f - f) * viewGroup.getWidth()));
        }
        ViewGroup viewGroup2 = this.f57246i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.f57243f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }

    /* renamed from: b */
    public final boolean m34431b(View view) {
        return view != null && this.f57262y.contains(view);
    }

    /* renamed from: e */
    public final void m34432e(long j, Runnable runnable) {
        if (j >= 0) {
            this.f57238a.postDelayed(runnable, j);
        }
    }

    /* renamed from: f */
    public final void m34433f() {
        RunnableC12473op1 runnableC12473op1 = this.f57260w;
        C12307np1 c12307np1 = this.f57238a;
        c12307np1.removeCallbacks(runnableC12473op1);
        c12307np1.removeCallbacks(this.f57257t);
        c12307np1.removeCallbacks(this.f57259v);
        c12307np1.removeCallbacks(this.f57258u);
    }

    /* renamed from: g */
    public final void m34434g() {
        if (this.f57263z == 3) {
            return;
        }
        m34433f();
        int showTimeoutMs = this.f57238a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f57237C) {
                m34432e(showTimeoutMs, this.f57260w);
            } else if (this.f57263z == 1) {
                m34432e(2000L, this.f57258u);
            } else {
                m34432e(showTimeoutMs, this.f57259v);
            }
        }
    }

    /* renamed from: h */
    public final void m34435h(View view, boolean z) {
        if (view == null) {
            return;
        }
        ArrayList arrayList = this.f57262y;
        if (!z) {
            view.setVisibility(8);
            arrayList.remove(view);
            return;
        }
        if (this.f57235A && m34429j(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        arrayList.add(view);
    }

    /* renamed from: i */
    public final void m34436i(int i) {
        int i2 = this.f57263z;
        this.f57263z = i;
        C12307np1 c12307np1 = this.f57238a;
        if (i == 2) {
            c12307np1.setVisibility(8);
        } else if (i2 == 2) {
            c12307np1.setVisibility(0);
        }
        if (i2 != i) {
            Iterator it = c12307np1.f53494d.iterator();
            while (it.hasNext()) {
                InterfaceC12144mp1 interfaceC12144mp1 = (InterfaceC12144mp1) it.next();
                c12307np1.getVisibility();
                ((ViewOnLayoutChangeListenerC14264zp1) interfaceC12144mp1).f62048c.m10244m();
            }
        }
    }

    /* renamed from: k */
    public final void m34437k() {
        if (!this.f57237C) {
            m34436i(0);
            m34434g();
            return;
        }
        int i = this.f57263z;
        if (i == 1) {
            this.f57252o.start();
        } else if (i == 2) {
            this.f57253p.start();
        } else if (i == 3) {
            this.f57236B = true;
        } else if (i == 4) {
            return;
        }
        m34434g();
    }
}
