package com.applovin.impl.adview;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.applovin.impl.C2548c5;
import com.applovin.impl.InterfaceC2701o1;
import com.applovin.impl.adview.AbstractC2516e;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.sdk.AppLovinSdkUtils;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: com.applovin.impl.adview.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class DialogC2517f extends Dialog implements InterfaceC2701o1 {

    /* renamed from: a */
    private final Activity f23297a;

    /* renamed from: b */
    private final C2782l f23298b;

    /* renamed from: c */
    private final C2803p f23299c;

    /* renamed from: d */
    private final C2513b f23300d;

    /* renamed from: e */
    private final C2769a f23301e;

    /* renamed from: f */
    private RelativeLayout f23302f;

    /* renamed from: g */
    private AbstractC2516e f23303g;

    /* renamed from: com.applovin.impl.adview.f$a */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            DialogC2517f.this.f23303g.setClickable(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public DialogC2517f(C2769a c2769a, C2513b c2513b, Activity activity, C2782l c2782l) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        if (c2769a == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (c2513b == null) {
            throw new IllegalArgumentException("No main view specified");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.f23298b = c2782l;
        this.f23299c = c2782l.m14635Q();
        this.f23297a = activity;
        this.f23300d = c2513b;
        this.f23301e = c2769a;
        requestWindowFeature(1);
        setCancelable(false);
    }

    /* renamed from: g */
    private void m11771g() {
        this.f23297a.runOnUiThread(new RunnableC2531t(this, 1));
    }

    @Override // com.applovin.impl.InterfaceC2701o1
    public void dismiss(String str) {
        this.f23297a.runOnUiThread(new RunnableC2531t(this, 0));
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f23300d.m11734a("javascript:al_onBackPressed();");
        dismiss("expanded_ad_dialog_back_button");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m11765d();
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        try {
            Window window = getWindow();
            if (window != null) {
                window.setFlags(this.f23297a.getWindow().getAttributes().flags, this.f23297a.getWindow().getAttributes().flags);
                window.addFlags(16777216);
            } else if (C2803p.m15039a()) {
                this.f23299c.m15053b("ExpandedAdDialog", "Unable to turn on hardware acceleration - window is null");
            }
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f23299c.m15051a("ExpandedAdDialog", "Setting window flags failed.", th);
            }
        }
    }

    /* renamed from: a */
    private void m11759a() {
        this.f23300d.m11734a("javascript:al_onCloseTapped();");
        dismiss("expanded_ad_dialog_close_button");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m11762b(View view) {
        if (this.f23303g.isClickable()) {
            this.f23303g.performClick();
        }
    }

    /* renamed from: d */
    private void m11765d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.f23300d.setLayoutParams(layoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(this.f23297a);
        this.f23302f = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f23302f.setBackgroundColor(-1157627904);
        this.f23302f.addView(this.f23300d);
        if (!this.f23301e.m14253p1()) {
            m11761a(this.f23301e.m14244g1());
            m11771g();
        }
        setContentView(this.f23302f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m11767e() {
        this.f23302f.removeView(this.f23300d);
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m11769f() {
        try {
            if (this.f23303g == null) {
                m11759a();
            }
            this.f23303g.setVisibility(0);
            this.f23303g.bringToFront();
            AlphaAnimation alphaAnimation = new AlphaAnimation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new a());
            this.f23303g.startAnimation(alphaAnimation);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f23299c.m15051a("ExpandedAdDialog", "Unable to fade in close button", th);
            }
            m11759a();
        }
    }

    /* renamed from: c */
    public C2513b m11773c() {
        return this.f23300d;
    }

    /* renamed from: a */
    private void m11761a(AbstractC2516e.a aVar) {
        if (this.f23303g != null) {
            if (C2803p.m15039a()) {
                this.f23299c.m15057k("ExpandedAdDialog", "Attempting to create duplicate close button");
                return;
            }
            return;
        }
        AbstractC2516e m11753a = AbstractC2516e.m11753a(aVar, this.f23297a);
        this.f23303g = m11753a;
        m11753a.setVisibility(8);
        final int i = 0;
        this.f23303g.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.adview.s

            /* renamed from: b */
            public final /* synthetic */ DialogC2517f f23331b;

            {
                this.f23331b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.f23331b.m11760a(view);
                        break;
                    default:
                        this.f23331b.m11762b(view);
                        break;
                }
            }
        });
        this.f23303g.setClickable(false);
        int m11757a = m11757a(((Integer) this.f23298b.m14652a(C2548c5.f23456E1)).intValue());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m11757a, m11757a);
        layoutParams.addRule(10);
        C2782l c2782l = this.f23298b;
        C2548c5 c2548c5 = C2548c5.f23480H1;
        layoutParams.addRule(((Boolean) c2782l.m14652a(c2548c5)).booleanValue() ? 9 : 11);
        this.f23303g.mo11754a(m11757a);
        int m11757a2 = m11757a(((Integer) this.f23298b.m14652a(C2548c5.f23472G1)).intValue());
        int m11757a3 = m11757a(((Integer) this.f23298b.m14652a(C2548c5.f23464F1)).intValue());
        layoutParams.setMargins(m11757a3, m11757a2, m11757a3, 0);
        this.f23302f.addView(this.f23303g, layoutParams);
        this.f23303g.bringToFront();
        int m11757a4 = m11757a(((Integer) this.f23298b.m14652a(C2548c5.f23488I1)).intValue());
        View view = new View(this.f23297a);
        view.setBackgroundColor(0);
        int i2 = m11757a + m11757a4;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams2.addRule(10);
        layoutParams2.addRule(((Boolean) this.f23298b.m14652a(c2548c5)).booleanValue() ? 9 : 11);
        layoutParams2.setMargins(m11757a3 - m11757a(5), m11757a2 - m11757a(5), m11757a3 - m11757a(5), 0);
        final int i3 = 1;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.adview.s

            /* renamed from: b */
            public final /* synthetic */ DialogC2517f f23331b;

            {
                this.f23331b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i3) {
                    case 0:
                        this.f23331b.m11760a(view2);
                        break;
                    default:
                        this.f23331b.m11762b(view2);
                        break;
                }
            }
        });
        this.f23302f.addView(view, layoutParams2);
        view.bringToFront();
    }

    /* renamed from: b */
    public C2769a m11772b() {
        return this.f23301e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11760a(View view) {
        m11759a();
    }

    /* renamed from: a */
    private int m11757a(int i) {
        return AppLovinSdkUtils.dpToPx(this.f23297a, i);
    }
}
