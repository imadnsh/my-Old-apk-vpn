package p000;

import android.app.Activity;
import com.google.android.gms.stats.CodePackage;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: cR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10449cR0 implements InterfaceC9708To0, InterfaceC10839ep0, InterfaceC12463om0 {

    /* renamed from: a */
    public final InterfaceC9762Uo0 f22498a;

    /* renamed from: b */
    public final InterfaceC9864Wl0 f22499b;

    /* renamed from: c */
    public final Uq2 f22500c;

    /* renamed from: d */
    public final F20 f22501d;

    /* renamed from: e */
    public String f22502e;

    /* renamed from: cR0$a */
    public static final class C2016a {
        public /* synthetic */ C2016a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C2016a() {
        }
    }

    static {
        new C2016a(null);
    }

    public C10449cR0(InterfaceC9762Uo0 interfaceC9762Uo0, InterfaceC9864Wl0 interfaceC9864Wl0) {
        AbstractC10379bz0.m10865q(interfaceC9762Uo0, "_requestPermission");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        this.f22498a = interfaceC9762Uo0;
        this.f22499b = interfaceC9864Wl0;
        this.f22500c = new Uq2();
        this.f22501d = new F20();
        this.f22502e = "";
    }

    /* renamed from: c */
    public static final void m11039c(C10449cR0 c10449cR0, Activity activity) {
        C6739i7 c6739i7 = C6739i7.f46920a;
        String string = activity.getString(2131951922);
        AbstractC10379bz0.m10864p(string, "getString(...)");
        String string2 = activity.getString(2131951923);
        AbstractC10379bz0.m10864p(string2, "getString(...)");
        C11591jR0 c11591jR0 = new C11591jR0(c10449cR0, activity);
        c6739i7.getClass();
        C6739i7.m30192a(activity, string, string2, c11591jR0);
    }

    @Override // p000.InterfaceC9708To0
    /* renamed from: a */
    public final void mo7101a() {
        this.f22500c.m7429a(Boolean.TRUE);
        this.f22501d.m2065a(C10613dR0.f43371i);
    }

    @Override // p000.InterfaceC9708To0
    /* renamed from: b */
    public final void mo7102b(boolean z) {
        if (!z) {
            this.f22500c.m7429a(Boolean.FALSE);
            this.f22501d.m2065a(C10776eR0.f44092i);
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f22499b;
        Activity activity = viewTreeObserverOnGlobalLayoutListenerC5477a.f38469f;
        if (activity == null || (activity instanceof PermissionsActivity)) {
            viewTreeObserverOnGlobalLayoutListenerC5477a.m24991a(new C10939fR0(this));
        } else {
            m11039c(this, activity);
        }
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        ((C14181zH1) this.f22498a).f61761d.put(CodePackage.LOCATION, this);
    }
}
