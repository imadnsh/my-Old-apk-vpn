package com.vungle.ads.internal.embeddedbrowser;

import android.content.Context;
import android.os.Handler;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.C6362u;
import java.lang.ref.WeakReference;
import java.util.concurrent.FutureTask;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.CallableC7767nr;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5919o {

    /* renamed from: a */
    public static final C5919o f41767a = new C5919o();

    /* renamed from: b */
    public static final Lazy f41768b = AbstractC13019s81.m34078U(C5916l.f41764a);

    /* renamed from: c */
    public static C5911i f41769c;

    /* renamed from: d */
    public static WeakReference f41770d;

    /* renamed from: e */
    public static WeakReference f41771e;

    /* renamed from: f */
    public static int f41772f;

    /* renamed from: g */
    public static volatile boolean f41773g;

    /* renamed from: a */
    public static final Handler m27744a() {
        return (Handler) f41768b.getValue();
    }

    /* renamed from: b */
    public final void m27752b(Object obj) {
        AbstractC10379bz0.m10865q(obj, "owner");
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C5917m(obj));
    }

    /* renamed from: c */
    public final boolean m27753c() {
        return f41773g;
    }

    /* renamed from: b */
    public static C5911i m27748b() {
        C5911i c5911i = f41769c;
        f41769c = null;
        return c5911i;
    }

    /* renamed from: a */
    public final boolean m27751a(Context context, C5928x c5928x, EnumC5906f0 enumC5906f0, C6362u c6362u, Object obj, String str, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c5928x, "policy");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        return ((Boolean) m27745a(new C5915k(context, c5928x, enumC5906f0, c6362u, obj, str, interfaceC13254te0))).booleanValue();
    }

    /* renamed from: a */
    public static Object m27745a(C5915k c5915k) {
        if (AbstractC6340a0.m28501a()) {
            return c5915k.invoke();
        }
        FutureTask futureTask = new FutureTask(new CallableC7767nr(c5915k, 13));
        AbstractC6340a0.m28500a(new C5918n(futureTask));
        return futureTask.get();
    }

    /* renamed from: b */
    public static void m27749b(EmbeddedBrowserActivity embeddedBrowserActivity) {
        AbstractC10379bz0.m10865q(embeddedBrowserActivity, "activity");
        WeakReference weakReference = f41770d;
        if ((weakReference != null ? (EmbeddedBrowserActivity) weakReference.get() : null) == embeddedBrowserActivity) {
            f41770d = null;
            f41771e = null;
            f41773g = false;
        }
    }

    /* renamed from: a */
    public static final Object m27746a(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "$tmp0");
        return interfaceC13254te0.invoke();
    }

    /* renamed from: a */
    public final void m27750a(Object obj) {
        AbstractC10379bz0.m10865q(obj, "owner");
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C5913j(obj));
    }

    /* renamed from: a */
    public static void m27747a(EmbeddedBrowserActivity embeddedBrowserActivity) {
        AbstractC10379bz0.m10865q(embeddedBrowserActivity, "activity");
        f41770d = new WeakReference(embeddedBrowserActivity);
    }
}
