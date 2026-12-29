package com.vungle.ads.internal.load;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.downloader.C5872c;
import com.vungle.ads.internal.downloader.C5881l;
import com.vungle.ads.internal.downloader.C5884o;
import com.vungle.ads.internal.downloader.InterfaceC5874e;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.EI0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.load.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5986d extends EI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5991i f41891a;

    /* renamed from: b */
    public final /* synthetic */ String f41892b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC5874e f41893c;

    /* renamed from: d */
    public final /* synthetic */ C5881l f41894d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5986d(AbstractC5991i abstractC5991i, String str, C5985c c5985c, C5881l c5881l) {
        super(1);
        this.f41891a = abstractC5991i;
        this.f41892b = str;
        this.f41893c = c5985c;
        this.f41894d = c5881l;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AtomicBoolean atomicBoolean;
        C5872c c5872c;
        Object obj2 = ((C11574jI1) obj).f49919a;
        atomicBoolean = this.f41891a.f41912l;
        if (atomicBoolean.get()) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Template callback ignored after cancel: ");
            m17298a.append(this.f41892b);
            AbstractC6363v.m28583a("BaseAdLoader", m17298a.toString());
        } else {
            InterfaceC5874e interfaceC5874e = this.f41893c;
            C5881l c5881l = this.f41894d;
            if (!(obj2 instanceof C11411iI1)) {
                interfaceC5874e.mo27652a((File) obj2, c5881l);
            }
            InterfaceC5874e interfaceC5874e2 = this.f41893c;
            C5881l c5881l2 = this.f41894d;
            Throwable m31478a = C11574jI1.m31478a(obj2);
            if (m31478a != null) {
                C5884o c5884o = m31478a instanceof C5884o ? (C5884o) m31478a : null;
                if (c5884o == null || (c5872c = c5884o.m27670a()) == null) {
                    c5872c = new C5872c(-1, m31478a, 1);
                }
                interfaceC5874e2.mo27651a(c5872c, c5881l2);
            }
        }
        return Ti2.f14964a;
    }
}
