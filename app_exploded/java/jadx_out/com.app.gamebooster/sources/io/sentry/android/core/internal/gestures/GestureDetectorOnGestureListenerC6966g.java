package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.ironsource.C5192n4;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.C6787B0;
import io.sentry.C6826L;
import io.sentry.C6832M1;
import io.sentry.C7176g;
import io.sentry.C7265p3;
import io.sentry.C7315q3;
import io.sentry.EnumC7236l3;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7182h0;
import io.sentry.InterfaceC7317r0;
import io.sentry.android.core.C6954g;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.config.AbstractC7152a;
import io.sentry.internal.gestures.C7215b;
import io.sentry.internal.gestures.EnumC7214a;
import io.sentry.protocol.EnumC7278H;
import io.sentry.util.AbstractC7386b;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import p000.AbstractC8323vk;
import p000.C10502cl2;

/* renamed from: io.sentry.android.core.internal.gestures.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class GestureDetectorOnGestureListenerC6966g implements GestureDetector.OnGestureListener {

    /* renamed from: a */
    public final WeakReference f47995a;

    /* renamed from: b */
    public final InterfaceC7182h0 f47996b;

    /* renamed from: c */
    public final SentryAndroidOptions f47997c;

    /* renamed from: d */
    public C7215b f47998d = null;

    /* renamed from: e */
    public InterfaceC7317r0 f47999e = null;

    /* renamed from: f */
    public EnumC6964e f48000f;

    /* renamed from: g */
    public final C6965f f48001g;

    public GestureDetectorOnGestureListenerC6966g(Activity activity, C6832M1 c6832m1, SentryAndroidOptions sentryAndroidOptions) {
        EnumC6964e enumC6964e = EnumC6964e.Unknown;
        this.f48000f = enumC6964e;
        C6965f c6965f = new C6965f();
        c6965f.f47991a = enumC6964e;
        c6965f.f47993c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c6965f.f47994d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f48001g = c6965f;
        this.f47995a = new WeakReference(activity);
        this.f47996b = c6832m1;
        this.f47997c = sentryAndroidOptions;
    }

    /* renamed from: a */
    public final void m30815a(C7215b c7215b, EnumC6964e enumC6964e, Map map, MotionEvent motionEvent) {
        if (this.f47997c.isEnableUserInteractionBreadcrumbs()) {
            int i = AbstractC6963d.f47990a[enumC6964e.ordinal()];
            String str = i != 1 ? i != 2 ? i != 3 ? "unknown" : "swipe" : "scroll" : C5192n4.f36676d;
            C6826L c6826l = new C6826L();
            c6826l.m30526d(motionEvent, "android:motionEvent");
            c6826l.m30526d(c7215b.f48807a.get(), "android:view");
            String str2 = c7215b.f48809c;
            String str3 = c7215b.f48808b;
            C7176g c7176g = new C7176g();
            c7176g.f48728e = "user";
            c7176g.f48730g = "ui.".concat(str);
            if (str2 != null) {
                c7176g.m31122d(str2, "view.id");
            }
            if (str3 != null) {
                c7176g.m31122d(str3, "view.class");
            }
            for (Map.Entry entry : map.entrySet()) {
                c7176g.m31122d(entry.getValue(), (String) entry.getKey());
            }
            c7176g.f48732i = EnumC7361t2.INFO;
            this.f47996b.mo30558h(c7176g, c6826l);
        }
    }

    /* renamed from: b */
    public final View m30816b(String str) {
        Activity activity = (Activity) this.f47995a.get();
        SentryAndroidOptions sentryAndroidOptions = this.f47997c;
        if (activity == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC8323vk.m35203n("Activity is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC8323vk.m35203n("Window is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        View peekDecorView = window.peekDecorView();
        if (peekDecorView != null) {
            return peekDecorView;
        }
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC8323vk.m35203n("DecorView is null in ", str, ". No breadcrumb captured."), new Object[0]);
        return null;
    }

    /* renamed from: c */
    public final void m30817c(C7215b c7215b, EnumC6964e enumC6964e) {
        boolean z = enumC6964e == EnumC6964e.Click || !(enumC6964e == this.f48000f && c7215b.equals(this.f47998d));
        SentryAndroidOptions sentryAndroidOptions = this.f47997c;
        boolean isTracingEnabled = sentryAndroidOptions.isTracingEnabled();
        InterfaceC7182h0 interfaceC7182h0 = this.f47996b;
        if (!isTracingEnabled || !sentryAndroidOptions.isEnableUserInteractionTracing()) {
            if (z) {
                if (sentryAndroidOptions.isEnableAutoTraceIdGeneration()) {
                    interfaceC7182h0.mo30566q(null, new C6787B0(20));
                }
                this.f47998d = c7215b;
                this.f48000f = enumC6964e;
                return;
            }
            return;
        }
        Activity activity = (Activity) this.f47995a.get();
        if (activity == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
            return;
        }
        String str = c7215b.f48809c;
        if (str == null) {
            AbstractC7386b.m31279t(null, "UiElement.tag can't be null");
            str = null;
        }
        InterfaceC7317r0 interfaceC7317r0 = this.f47999e;
        if (interfaceC7317r0 != null) {
            if (!z && !interfaceC7317r0.isFinished()) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC8323vk.m35203n("The view with id: ", str, " already has an ongoing transaction assigned. Rescheduling finish"), new Object[0]);
                if (sentryAndroidOptions.getIdleTimeout() != null) {
                    this.f47999e.mo31088r();
                    return;
                }
                return;
            }
            m30818d(EnumC7236l3.OK);
        }
        InterfaceC7317r0[] interfaceC7317r0Arr = {null};
        interfaceC7182h0.mo30566q(null, new C10502cl2(interfaceC7317r0Arr, 23));
        if (interfaceC7317r0Arr[0] != null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Transaction won't be created for view with id: %s since there's already a transaction bound to the Scope.", str);
            return;
        }
        String str2 = activity.getClass().getSimpleName() + "." + str;
        int i = AbstractC6963d.f47990a[enumC6964e.ordinal()];
        String concat = "ui.action.".concat(i != 1 ? i != 2 ? i != 3 ? "unknown" : "swipe" : "scroll" : C5192n4.f36676d);
        C7315q3 c7315q3 = new C7315q3();
        c7315q3.f49191f = true;
        long deadlineTimeout = sentryAndroidOptions.getDeadlineTimeout();
        c7315q3.f49193h = deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout);
        c7315q3.f49192g = sentryAndroidOptions.getIdleTimeout();
        c7315q3.f48856c = true;
        c7315q3.f48857d = "auto.ui.gesture_listener." + c7215b.f48810d;
        InterfaceC7317r0 mo30573x = interfaceC7182h0.mo30573x(new C7265p3(str2, EnumC7278H.COMPONENT, concat, null), c7315q3);
        interfaceC7182h0.mo30566q(null, new C6954g(3, this, mo30573x));
        this.f47999e = mo30573x;
        this.f47998d = c7215b;
        this.f48000f = enumC6964e;
    }

    /* renamed from: d */
    public final void m30818d(EnumC7236l3 enumC7236l3) {
        InterfaceC7317r0 interfaceC7317r0 = this.f47999e;
        if (interfaceC7317r0 != null) {
            if (interfaceC7317r0.getStatus() == null) {
                this.f47999e.mo31082l(enumC7236l3);
            } else {
                this.f47999e.mo31075e();
            }
        }
        this.f47996b.mo30566q(null, new C10502cl2(this, 22));
        this.f47999e = null;
        if (this.f47998d != null) {
            this.f47998d = null;
        }
        this.f48000f = EnumC6964e.Unknown;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        C6965f c6965f = this.f48001g;
        c6965f.f47992b = null;
        c6965f.f47991a = EnumC6964e.Unknown;
        c6965f.f47993c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c6965f.f47994d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c6965f.f47993c = motionEvent.getX();
        c6965f.f47994d = motionEvent.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.f48001g.f47991a = EnumC6964e.Swipe;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        View m30816b = m30816b("onScroll");
        if (m30816b != null && motionEvent != null) {
            C6965f c6965f = this.f48001g;
            if (c6965f.f47991a == EnumC6964e.Unknown) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                EnumC7214a enumC7214a = EnumC7214a.SCROLLABLE;
                SentryAndroidOptions sentryAndroidOptions = this.f47997c;
                C7215b m31049s = AbstractC7152a.m31049s(sentryAndroidOptions, m30816b, x, y, enumC7214a);
                if (m31049s == null) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                    c6965f.f47991a = EnumC6964e.Scroll;
                    return false;
                }
                ILogger logger = sentryAndroidOptions.getLogger();
                EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
                StringBuilder sb = new StringBuilder("Scroll target found: ");
                String str = m31049s.f48809c;
                if (str == null) {
                    AbstractC7386b.m31279t(null, "UiElement.tag can't be null");
                    str = null;
                }
                sb.append(str);
                logger.mo30505i(enumC7361t2, sb.toString(), new Object[0]);
                c6965f.f47992b = m31049s;
                c6965f.f47991a = EnumC6964e.Scroll;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View m30816b = m30816b("onSingleTapUp");
        if (m30816b != null && motionEvent != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            EnumC7214a enumC7214a = EnumC7214a.CLICKABLE;
            SentryAndroidOptions sentryAndroidOptions = this.f47997c;
            C7215b m31049s = AbstractC7152a.m31049s(sentryAndroidOptions, m30816b, x, y, enumC7214a);
            if (m31049s == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            EnumC6964e enumC6964e = EnumC6964e.Click;
            m30815a(m31049s, enumC6964e, Collections.EMPTY_MAP, motionEvent);
            m30817c(m31049s, enumC6964e);
        }
        return false;
    }
}
