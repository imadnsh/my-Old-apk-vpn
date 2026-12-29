package com.vungle.ads.internal.network.converters;

import com.vungle.ads.internal.network.C6165j;
import java.io.InputStream;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13190tB0;
import p000.C11529j12;
import p000.C12545pD1;
import p000.C1455Vv;
import p000.InterfaceC14014yF0;
import p000.InterfaceC14176zF0;
import p000.K71;
import p000.Qv2;

/* renamed from: com.vungle.ads.internal.network.converters.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6153d implements InterfaceC6150a {

    /* renamed from: b */
    public static final AbstractC13190tB0 f42275b = AbstractC12586pY0.m33275c(C6152c.f42274a);

    /* renamed from: a */
    public final InterfaceC14176zF0 f42276a;

    public C6153d(InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "kType");
        this.f42276a = interfaceC14176zF0;
    }

    @Override // com.vungle.ads.internal.network.converters.InterfaceC6150a
    /* renamed from: a */
    public final Object mo28100a(C6165j c6165j) {
        try {
            InputStream byteStream = c6165j.byteStream();
            if (byteStream == null) {
                c6165j.close();
                return null;
            }
            AbstractC13190tB0 abstractC13190tB0 = f42275b;
            InterfaceC14014yF0 m33263F = AbstractC12586pY0.m33263F(AbstractC13190tB0.f57600d.f57602b, this.f42276a);
            AbstractC10379bz0.m10865q(abstractC13190tB0, "<this>");
            K71 k71 = new K71(byteStream);
            try {
                C12545pD1 c12545pD1 = new C12545pD1(k71, C1455Vv.f16578c.m8279b(16384));
                try {
                    Object mo2204t = new C11529j12(abstractC13190tB0, Qv2.f12784c, c12545pD1, m33263F.getDescriptor()).mo2204t(m33263F);
                    c12545pD1.m10917o();
                    c6165j.close();
                    return mo2204t;
                } finally {
                    c12545pD1.m33188I();
                }
            } finally {
                k71.m3995w();
            }
        } finally {
        }
    }
}
