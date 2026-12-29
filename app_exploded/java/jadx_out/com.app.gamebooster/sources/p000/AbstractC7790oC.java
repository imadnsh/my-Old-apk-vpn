package p000;

import android.os.Handler;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: oC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7790oC extends AbstractC0052Am {

    /* renamed from: h */
    public final HashMap f53829h = new HashMap();

    /* renamed from: i */
    public Handler f53830i;

    /* renamed from: j */
    public InterfaceC13416ud2 f53831j;

    @Override // p000.InterfaceC13238tY0
    /* renamed from: d */
    public void mo7025d() {
        Iterator it = this.f53829h.values().iterator();
        while (it.hasNext()) {
            ((C7723nC) it.next()).f53008a.mo7025d();
        }
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: l */
    public final void mo302l() {
        for (C7723nC c7723nC : this.f53829h.values()) {
            ((AbstractC0052Am) c7723nC.f53008a).m301k(c7723nC.f53009b);
        }
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: n */
    public final void mo304n() {
        for (C7723nC c7723nC : this.f53829h.values()) {
            ((AbstractC0052Am) c7723nC.f53008a).m303m(c7723nC.f53009b);
        }
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: s */
    public void mo309s() {
        HashMap hashMap = this.f53829h;
        for (C7723nC c7723nC : hashMap.values()) {
            InterfaceC13238tY0 interfaceC13238tY0 = c7723nC.f53008a;
            C1320Ts c1320Ts = c7723nC.f53010c;
            ((AbstractC0052Am) interfaceC13238tY0).m308r(c7723nC.f53009b);
            AbstractC0052Am abstractC0052Am = (AbstractC0052Am) interfaceC13238tY0;
            abstractC0052Am.m311u(c1320Ts);
            abstractC0052Am.m310t(c1320Ts);
        }
        hashMap.clear();
    }

    /* renamed from: v */
    public abstract C12912rY0 mo4848v(Object obj, C12912rY0 c12912rY0);

    /* renamed from: w */
    public long mo4849w(long j, Object obj) {
        return j;
    }

    /* renamed from: x */
    public int mo4850x(int i, Object obj) {
        return i;
    }

    /* renamed from: y */
    public abstract void mo4851y(Object obj, AbstractC0052Am abstractC0052Am, Timeline timeline);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [mC, sY0] */
    /* renamed from: z */
    public final void m32954z(final Object obj, InterfaceC13238tY0 interfaceC13238tY0) {
        HashMap hashMap = this.f53829h;
        Assertions.checkArgument(!hashMap.containsKey(obj));
        ?? r1 = new InterfaceC13075sY0() { // from class: mC
            @Override // p000.InterfaceC13075sY0
            /* renamed from: a */
            public final void mo32401a(AbstractC0052Am abstractC0052Am, Timeline timeline) {
                AbstractC7790oC.this.mo4851y(obj, abstractC0052Am, timeline);
            }
        };
        C1320Ts c1320Ts = new C1320Ts(this, obj);
        hashMap.put(obj, new C7723nC(interfaceC13238tY0, r1, c1320Ts));
        AbstractC0052Am abstractC0052Am = (AbstractC0052Am) interfaceC13238tY0;
        abstractC0052Am.m300j((Handler) Assertions.checkNotNull(this.f53830i), c1320Ts);
        abstractC0052Am.m299i((Handler) Assertions.checkNotNull(this.f53830i), c1320Ts);
        abstractC0052Am.m305o(r1, this.f53831j, (C13451up1) Assertions.checkStateNotNull(this.f501g));
        if (this.f496b.isEmpty()) {
            abstractC0052Am.m301k(r1);
        }
    }
}
