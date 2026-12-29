package p000;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GY0 {

    /* renamed from: a */
    public final C13451up1 f5054a;

    /* renamed from: e */
    public final FY0 f5058e;

    /* renamed from: h */
    public final InterfaceC0601J7 f5061h;

    /* renamed from: i */
    public final HandlerWrapper f5062i;

    /* renamed from: k */
    public boolean f5064k;

    /* renamed from: l */
    public InterfaceC13416ud2 f5065l;

    /* renamed from: j */
    public WT1 f5063j = new VT1();

    /* renamed from: c */
    public final IdentityHashMap f5056c = new IdentityHashMap();

    /* renamed from: d */
    public final HashMap f5057d = new HashMap();

    /* renamed from: b */
    public final ArrayList f5055b = new ArrayList();

    /* renamed from: f */
    public final HashMap f5059f = new HashMap();

    /* renamed from: g */
    public final HashSet f5060g = new HashSet();

    public GY0(FY0 fy0, InterfaceC0601J7 interfaceC0601J7, HandlerWrapper handlerWrapper, C13451up1 c13451up1) {
        this.f5054a = c13451up1;
        this.f5058e = fy0;
        this.f5061h = interfaceC0601J7;
        this.f5062i = handlerWrapper;
    }

    /* renamed from: a */
    public final Timeline m2657a(int i, List list, WT1 wt1) {
        if (!list.isEmpty()) {
            this.f5063j = wt1;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                EY0 ey0 = (EY0) list.get(i2 - i);
                ArrayList arrayList = this.f5055b;
                if (i2 > 0) {
                    EY0 ey02 = (EY0) arrayList.get(i2 - 1);
                    ey0.f3460d = ey02.f3457a.f53272o.f8788a.getWindowCount() + ey02.f3460d;
                    ey0.f3461e = false;
                    ey0.f3459c.clear();
                } else {
                    ey0.f3460d = 0;
                    ey0.f3461e = false;
                    ey0.f3459c.clear();
                }
                int windowCount = ey0.f3457a.f53272o.f8788a.getWindowCount();
                for (int i3 = i2; i3 < arrayList.size(); i3++) {
                    ((EY0) arrayList.get(i3)).f3460d += windowCount;
                }
                arrayList.add(i2, ey0);
                this.f5057d.put(ey0.f3458b, ey0);
                if (this.f5064k) {
                    m2661e(ey0);
                    if (this.f5056c.isEmpty()) {
                        this.f5060g.add(ey0);
                    } else {
                        DY0 dy0 = (DY0) this.f5059f.get(ey0);
                        if (dy0 != null) {
                            ((AbstractC0052Am) dy0.f2722a).m301k(dy0.f2723b);
                        }
                    }
                }
            }
        }
        return m2658b();
    }

    /* renamed from: b */
    public final Timeline m2658b() {
        ArrayList arrayList = this.f5055b;
        if (arrayList.isEmpty()) {
            return Timeline.EMPTY;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            EY0 ey0 = (EY0) arrayList.get(i2);
            ey0.f3460d = i;
            i += ey0.f3457a.f53272o.f8788a.getWindowCount();
        }
        return new C8901Ep1(arrayList, this.f5063j);
    }

    /* renamed from: c */
    public final void m2659c() {
        Iterator it = this.f5060g.iterator();
        while (it.hasNext()) {
            EY0 ey0 = (EY0) it.next();
            if (ey0.f3459c.isEmpty()) {
                DY0 dy0 = (DY0) this.f5059f.get(ey0);
                if (dy0 != null) {
                    ((AbstractC0052Am) dy0.f2722a).m301k(dy0.f2723b);
                }
                it.remove();
            }
        }
    }

    /* renamed from: d */
    public final void m2660d(EY0 ey0) {
        if (ey0.f3461e && ey0.f3459c.isEmpty()) {
            DY0 dy0 = (DY0) Assertions.checkNotNull((DY0) this.f5059f.remove(ey0));
            InterfaceC13238tY0 interfaceC13238tY0 = dy0.f2722a;
            C10251bA2 c10251bA2 = dy0.f2724c;
            ((AbstractC0052Am) interfaceC13238tY0).m308r(dy0.f2723b);
            AbstractC0052Am abstractC0052Am = (AbstractC0052Am) interfaceC13238tY0;
            abstractC0052Am.m311u(c10251bA2);
            abstractC0052Am.m310t(c10251bA2);
            this.f5060g.remove(ey0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [sY0, zY0] */
    /* renamed from: e */
    public final void m2661e(EY0 ey0) {
        C12253nW0 c12253nW0 = ey0.f3457a;
        ?? r1 = new InterfaceC13075sY0() { // from class: zY0
            @Override // p000.InterfaceC13075sY0
            /* renamed from: a */
            public final void mo32401a(AbstractC0052Am abstractC0052Am, Timeline timeline) {
                GY0.this.f5058e.onPlaylistUpdateRequested();
            }
        };
        C10251bA2 c10251bA2 = new C10251bA2(false, (Object) this, (Object) ey0);
        this.f5059f.put(ey0, new DY0(c12253nW0, r1, c10251bA2));
        c12253nW0.m300j(Util.createHandlerForCurrentOrMainLooper(), c10251bA2);
        c12253nW0.m299i(Util.createHandlerForCurrentOrMainLooper(), c10251bA2);
        c12253nW0.m305o(r1, this.f5065l, this.f5054a);
    }

    /* renamed from: f */
    public final void m2662f(InterfaceC12094mY0 interfaceC12094mY0) {
        IdentityHashMap identityHashMap = this.f5056c;
        EY0 ey0 = (EY0) Assertions.checkNotNull((EY0) identityHashMap.remove(interfaceC12094mY0));
        ey0.f3457a.mo7027h(interfaceC12094mY0);
        ey0.f3459c.remove(((C11764kW0) interfaceC12094mY0).f50885a);
        if (!identityHashMap.isEmpty()) {
            m2659c();
        }
        m2660d(ey0);
    }

    /* renamed from: g */
    public final void m2663g(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.f5055b;
            EY0 ey0 = (EY0) arrayList.remove(i3);
            this.f5057d.remove(ey0.f3458b);
            int i4 = -ey0.f3457a.f53272o.f8788a.getWindowCount();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((EY0) arrayList.get(i5)).f3460d += i4;
            }
            ey0.f3461e = true;
            if (this.f5064k) {
                m2660d(ey0);
            }
        }
    }
}
