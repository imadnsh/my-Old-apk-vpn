package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.FragmentActivity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u000e\u000fB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004R(\u0010\r\u001a\u00020\u00058\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, m32050d2 = {"LRM1;", "Landroidx/fragment/app/o;", "LSM1;", "<init>", "()V", "LDM1;", "a", "LDM1;", "getScreen", "()LDM1;", "setScreen", "(LDM1;)V", "getScreen$annotations", "screen", "PM1", "QM1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RM1 extends AbstractComponentCallbacksC1822o implements SM1 {

    /* renamed from: a, reason: from kotlin metadata */
    public final DM1 screen;

    /* renamed from: b */
    public final ArrayList f13061b;

    /* renamed from: c */
    public boolean f13062c;

    /* renamed from: d */
    public float f13063d;

    /* renamed from: e */
    public boolean f13064e;

    /* renamed from: f */
    public boolean f13065f;

    /* renamed from: g */
    public boolean f13066g;

    public RM1() {
        this.f13061b = new ArrayList();
        this.f13063d = -1.0f;
        this.f13064e = true;
        this.f13065f = true;
        throw new IllegalStateException("Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    @Override // p000.SM1
    /* renamed from: a */
    public boolean mo6346a() {
        return false;
    }

    @Override // p000.SM1
    /* renamed from: b */
    public void mo6347b() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            this.f13062c = true;
        } else {
            AbstractC0677K8.m4051z0(getScreen(), activity, m6353m());
        }
    }

    @Override // p000.SM1
    public DM1 getScreen() {
        DM1 dm1 = this.screen;
        if (dm1 != null) {
            return dm1;
        }
        AbstractC10379bz0.m10851d0("screen");
        throw null;
    }

    /* renamed from: h */
    public final void m6348h() {
        Context context = getScreen().getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int m4349E = LV1.m4349E(reactContext);
        EventDispatcher m4412z = LV1.m4412z(reactContext, getScreen().getId());
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(m4349E, getScreen().getId(), 9));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x001f, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0029, code lost:
    
        if (r0.f13065f == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.f13064e == false) goto L11;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6349i(p000.PM1 r7, p000.SM1 r8) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RM1.m6349i(PM1, SM1):void");
    }

    /* renamed from: j */
    public final void m6350j(float f, boolean z) {
        if (!(this instanceof C10116aN1) || this.f13063d == f) {
            return;
        }
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, f));
        this.f13063d = max;
        short s = (short) (max == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : max == 1.0f ? 2 : 3);
        C10116aN1 c10116aN1 = (C10116aN1) this;
        HM1 container = c10116aN1.getScreen().getContainer();
        boolean goingForward = container instanceof WM1 ? ((WM1) container).getGoingForward() : false;
        Context context = c10116aN1.getScreen().getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher m4412z = LV1.m4412z(reactContext, c10116aN1.getScreen().getId());
        if (m4412z != null) {
            m4412z.mo85g(new C11747kN1(LV1.m4349E(reactContext), c10116aN1.getScreen().getId(), this.f13063d, z, goingForward, s));
        }
    }

    /* renamed from: k */
    public final void m6351k(boolean z) {
        this.f13066g = !z;
        AbstractComponentCallbacksC1822o parentFragment = getParentFragment();
        if (parentFragment == null || ((parentFragment instanceof RM1) && !((RM1) parentFragment).f13066g)) {
            if (isResumed()) {
                UiThreadUtil.runOnUiThread(new RunnableC7710n(z, this, 6));
            } else if (z) {
                m6349i(PM1.f11525c, this);
                m6350j(1.0f, true);
            } else {
                m6349i(PM1.f11526d, this);
                m6350j(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true);
            }
        }
    }

    /* renamed from: l */
    public final Activity m6352l() {
        AbstractComponentCallbacksC1822o fragment;
        FragmentActivity activity;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            return activity2;
        }
        Context context = getScreen().getContext();
        if (context instanceof ReactContext) {
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.getCurrentActivity() != null) {
                return reactContext.getCurrentActivity();
            }
        }
        for (ViewParent container = getScreen().getContainer(); container != null; container = container.getParent()) {
            if ((container instanceof DM1) && (fragment = ((DM1) container).getFragment()) != null && (activity = fragment.getActivity()) != null) {
                return activity;
            }
        }
        return null;
    }

    /* renamed from: m */
    public final ReactContext m6353m() {
        if (getContext() instanceof ReactContext) {
            Context context = getContext();
            AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) context;
        }
        if (getScreen().getContext() instanceof ReactContext) {
            Context context2 = getScreen().getContext();
            AbstractC10379bz0.m10863o(context2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) context2;
        }
        for (ViewParent container = getScreen().getContainer(); container != null; container = container.getParent()) {
            if (container instanceof DM1) {
                DM1 dm1 = (DM1) container;
                if (dm1.getContext() instanceof ReactContext) {
                    Context context3 = dm1.getContext();
                    AbstractC10379bz0.m10863o(context3, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    return (ReactContext) context3;
                }
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC10379bz0.m10865q(layoutInflater, "inflater");
        getScreen().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context context = getContext();
        if (context == null) {
            return null;
        }
        QM1 qm1 = new QM1(context);
        DM1 screen = getScreen();
        AbstractC10369bv2.m10771J(screen);
        qm1.addView(screen);
        return qm1;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onDestroy() {
        super.onDestroy();
        HM1 container = getScreen().getContainer();
        if (container == null || !container.mo3071c(getScreen().getFragmentWrapper())) {
            Context context = getScreen().getContext();
            if (context instanceof ReactContext) {
                int m4349E = LV1.m4349E(context);
                EventDispatcher m4412z = LV1.m4412z((ReactContext) context, getScreen().getId());
                if (m4412z != null) {
                    m4412z.mo85g(new C12848r52(m4349E, getScreen().getId(), 16));
                }
            }
        }
        this.f13061b.clear();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onResume() {
        super.onResume();
        if (this.f13062c) {
            this.f13062c = false;
            AbstractC0677K8.m4051z0(getScreen(), m6352l(), m6353m());
        }
    }

    public RM1(DM1 dm1) {
        AbstractC10379bz0.m10865q(dm1, "screenView");
        this.f13061b = new ArrayList();
        this.f13063d = -1.0f;
        this.f13064e = true;
        this.f13065f = true;
        this.screen = dm1;
    }
}
