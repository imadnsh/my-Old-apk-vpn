package com.ironsource;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC10379bz0;
import p000.RunnableC11393iA2;
import p000.RunnableC13563vX1;
import p000.RunnableC14004yA2;

/* renamed from: com.ironsource.n3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5191n3 extends FrameLayout {

    /* renamed from: a */
    private final InterfaceC3626Sg f36671a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5191n3(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        this.f36671a = new a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final InterfaceC3626Sg getViewBinder() {
        return this.f36671a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* renamed from: com.ironsource.n3$a */
    public static final class a implements InterfaceC3626Sg {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static final void m23096b(C4908b1 c4908b1, long j) {
            c4908b1.m24638f().m19313h().m18467a(true, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static final void m23097c(C4908b1 c4908b1, long j) {
            c4908b1.m18872a(new RunnableC14004yA2(c4908b1, j, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static final void m23098d(C4908b1 c4908b1, long j) {
            c4908b1.m24638f().m19313h().m18451a(j);
        }

        @Override // com.ironsource.InterfaceC3626Sg
        /* renamed from: a */
        public void mo19638a(View view, FrameLayout.LayoutParams layoutParams, C4908b1 c4908b1) {
            AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
            AbstractC10379bz0.m10865q(layoutParams, "layoutParams");
            AbstractC10379bz0.m10865q(c4908b1, "adTools");
            View childAt = C5191n3.this.getChildAt(0);
            long mo18084f = C4957dc.f34873x.m21537d().mo20259h().mo18084f();
            if (mo18084f <= 0) {
                C5191n3.this.removeView(childAt);
                C5191n3.this.addView(view, layoutParams);
                c4908b1.m18872a(new RunnableC14004yA2(c4908b1, mo18084f, 1));
                return;
            }
            c4908b1.m18872a(new RunnableC14004yA2(c4908b1, mo18084f, 2));
            view.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            C5191n3.this.addView(view, layoutParams);
            if (childAt != null) {
                childAt.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(mo18084f).withStartAction(new RunnableC13563vX1(childAt, 2)).withEndAction(new RunnableC11393iA2(C5191n3.this, childAt, childAt, 1)).start();
            }
            view.animate().alpha(1.0f).setDuration(mo18084f).withEndAction(new RunnableC14004yA2(c4908b1, mo18084f, 3)).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m23094a(C4908b1 c4908b1, long j) {
            c4908b1.m24638f().m19313h().m18467a(false, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m23093a(View view) {
            view.setEnabled(false);
            view.setClickable(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m23095a(C5191n3 c5191n3, View view, View view2) {
            c5191n3.removeView(view);
            view2.setEnabled(true);
            view2.setClickable(true);
        }
    }
}
