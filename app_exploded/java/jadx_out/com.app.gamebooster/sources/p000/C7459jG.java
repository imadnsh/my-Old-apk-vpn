package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: jG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7459jG implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f49894a;

    /* renamed from: b */
    public final /* synthetic */ C10768eN0 f49895b;

    public /* synthetic */ C7459jG(C10768eN0 c10768eN0, int i) {
        this.f49894a = i;
        this.f49895b = c10768eN0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f49894a) {
            case 0:
                YI0 yi0 = (YI0) obj;
                C10901f92 m29106d = this.f49895b.m29106d();
                if (m29106d != null) {
                    m29106d.f44683c = yi0;
                }
                return Ti2.f14964a;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f49895b.f44063q.setValue(bool);
                return Ti2.f14964a;
            case 2:
                C10768eN0 c10768eN0 = this.f49895b;
                C9433Ol1 c9433Ol1 = c10768eN0.f44066t;
                B82 b82 = (B82) obj;
                String str = b82.f882a.f59823b;
                C8380wd c8380wd = c10768eN0.f44056j;
                if (!AbstractC10379bz0.m10859k(str, c8380wd != null ? c8380wd.f59823b : null)) {
                    c10768eN0.f44057k.setValue(EnumC12453oj0.f54236a);
                    if (((Boolean) c9433Ol1.getValue()).booleanValue()) {
                        c9433Ol1.setValue(Boolean.FALSE);
                    } else {
                        c10768eN0.f44065s.setValue(Boolean.FALSE);
                    }
                }
                long j = C13512v92.f58875b;
                c10768eN0.m29108f(j);
                c10768eN0.m29107e(j);
                c10768eN0.f44067u.invoke(b82);
                ND1 nd1 = c10768eN0.f44048b;
                C0752LC c0752lc = nd1.f9982a;
                if (c0752lc != null) {
                    c0752lc.m4305r(nd1, null);
                }
                return Ti2.f14964a;
            case 3:
                this.f49895b.f44064r.m10635b(((C9984Yr0) obj).f18853a);
                return Ti2.f14964a;
            default:
                return Boolean.valueOf(this.f49895b.f44064r.m10635b(((C9984Yr0) obj).f18853a));
        }
    }
}
