package p000;

import android.content.res.Configuration;
import androidx.media3.common.util.Util;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.google.android.gms.ads.AdError;
import com.ironsource.AbstractC5397w3;
import com.ironsource.C3728Ya;
import com.ironsource.C5126m4;
import com.ironsource.C5218ob;
import com.vungle.ads.internal.ilrd.C5958b;
import io.sentry.C6826L;
import io.sentry.C7176g;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.AppComponentsBreadcrumbsIntegration;
import io.sentry.android.replay.C7070i;
import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.C7054e;
import io.sentry.android.replay.capture.C7057h;
import io.sentry.protocol.EnumC7288g;
import io.sentry.rrweb.AbstractC7341b;
import io.sentry.rrweb.C7352m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: cn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC10508cn2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22775a;

    /* renamed from: b */
    public final /* synthetic */ long f22776b;

    /* renamed from: c */
    public final /* synthetic */ Object f22777c;

    /* renamed from: d */
    public final /* synthetic */ Object f22778d;

    public /* synthetic */ RunnableC10508cn2(Object obj, long j, Object obj2, int i) {
        this.f22775a = i;
        this.f22777c = obj;
        this.f22776b = j;
        this.f22778d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22775a) {
            case 0:
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) ((C11250hJ1) this.f22777c).f46216b)).onRenderedFirstFrame(this.f22778d, this.f22776b);
                return;
            case 1:
                C3728Ya.m20272a((C3728Ya) this.f22777c, (AbstractC5397w3.c) this.f22778d, this.f22776b);
                return;
            case 2:
                C5958b.m27808a((InterfaceC13254te0) this.f22777c, this.f22776b, (String) this.f22778d);
                return;
            case 3:
                AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = (AppComponentsBreadcrumbsIntegration) this.f22777c;
                Configuration configuration = (Configuration) this.f22778d;
                if (appComponentsBreadcrumbsIntegration.f47673b != null) {
                    int i = appComponentsBreadcrumbsIntegration.f47672a.getResources().getConfiguration().orientation;
                    EnumC7288g enumC7288g = i != 1 ? i != 2 ? null : EnumC7288g.LANDSCAPE : EnumC7288g.PORTRAIT;
                    String lowerCase = enumC7288g != null ? enumC7288g.name().toLowerCase(Locale.ROOT) : AdError.UNDEFINED_DOMAIN;
                    C7176g c7176g = new C7176g(this.f22776b);
                    c7176g.f48728e = "navigation";
                    c7176g.f48730g = "device.orientation";
                    c7176g.m31122d(lowerCase, C5126m4.i.f35940O);
                    c7176g.f48732i = EnumC7361t2.INFO;
                    C6826L c6826l = new C6826L();
                    c6826l.m30526d(configuration, "android:configuration");
                    appComponentsBreadcrumbsIntegration.f47673b.mo30558h(c7176g, c6826l);
                    return;
                }
                return;
            case 4:
                C7054e c7054e = (C7054e) this.f22777c;
                C6406d3 c6406d3 = (C6406d3) this.f22778d;
                C7070i c7070i = c7054e.f48375h;
                if (c7070i != null) {
                    c6406d3.invoke(c7070i, Long.valueOf(this.f22776b));
                }
                long mo30437a = c7054e.f48392x.mo30437a() - c7054e.f48390v.getSessionReplay().f47604j;
                C7070i c7070i2 = c7054e.f48375h;
                c7054e.f48379l.setValue(c7054e, AbstractC7052c.f48367u[2], c7070i2 != null ? c7070i2.m30938i(mo30437a) : null);
                ArrayList arrayList = c7054e.f48393y;
                TE1 te1 = new TE1();
                AbstractC8539yz.m36248A0(arrayList, new C7749nc(mo30437a, c7054e, te1, 2));
                if (te1.f14597a) {
                    Iterator it = arrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            Uv2.m7523p0();
                            throw null;
                        }
                        C7057h c7057h = (C7057h) next;
                        c7057h.f48394a.f47572t = i2;
                        List<AbstractC7341b> list = c7057h.f48395b.f47359b;
                        if (list != null) {
                            for (AbstractC7341b abstractC7341b : list) {
                                if (abstractC7341b instanceof C7352m) {
                                    ((C7352m) abstractC7341b).f49310d = i2;
                                }
                            }
                        }
                        i2 = i3;
                    }
                    return;
                }
                return;
            case 5:
                ((AbstractRunnableC2695n5) this.f22777c).m13513a((Thread) this.f22778d, this.f22776b);
                return;
            default:
                C5218ob.m23249a((C5218ob) this.f22777c, this.f22776b, (C12235nN0) this.f22778d);
                return;
        }
    }

    public /* synthetic */ RunnableC10508cn2(Object obj, Object obj2, long j, int i) {
        this.f22775a = i;
        this.f22777c = obj;
        this.f22778d = obj2;
        this.f22776b = j;
    }
}
