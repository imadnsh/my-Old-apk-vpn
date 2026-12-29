package com.ironsource;

import com.ironsource.C4998fc;
import com.ironsource.C5384v9;
import com.ironsource.InterfaceC3363E4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.w9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5403w9 {

    /* renamed from: a */
    private final InterfaceC3363E4 f38155a;

    /* renamed from: b */
    private final C4998fc.a f38156b;

    /* renamed from: c */
    private Long f38157c;

    /* renamed from: d */
    private Long f38158d;

    /* renamed from: e */
    private C4998fc f38159e;

    /* renamed from: f */
    private C5384v9 f38160f;

    /* JADX WARN: Multi-variable type inference failed */
    public C5403w9() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final C5384v9 m24572a() {
        return this.f38160f;
    }

    /* renamed from: b */
    public final C5384v9 m24574b() {
        Long l = this.f38158d;
        if (l != null) {
            long longValue = l.longValue();
            Long l2 = this.f38157c;
            if (l2 != null) {
                long longValue2 = l2.longValue();
                if (this.f38159e == null) {
                    return null;
                }
                long mo18200a = this.f38155a.mo18200a();
                C4998fc c4998fc = this.f38156b.get();
                C5384v9 c5384v9 = new C5384v9(mo18200a - longValue, new C5384v9.a(Math.max(0L, c4998fc.m21740d() - r1.m21740d()), Math.max(0L, c4998fc.m21741e() - r1.m21741e()), Math.max(0L, c4998fc.m21742f() - r1.m21742f())), longValue2 / 1024);
                this.f38160f = c5384v9;
                return c5384v9;
            }
        }
        return null;
    }

    public C5403w9(InterfaceC3363E4 interfaceC3363E4, C4998fc.a aVar) {
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        AbstractC10379bz0.m10865q(aVar, "memoryInfoProvider");
        this.f38155a = interfaceC3363E4;
        this.f38156b = aVar;
    }

    /* renamed from: a */
    public final void m24573a(String str) {
        AbstractC10379bz0.m10865q(str, "serverResponse");
        this.f38157c = Long.valueOf(str.length());
        this.f38159e = this.f38156b.get();
        this.f38158d = Long.valueOf(this.f38155a.mo18200a());
    }

    public /* synthetic */ C5403w9(InterfaceC3363E4 interfaceC3363E4, C4998fc.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new InterfaceC3363E4.a() : interfaceC3363E4, (i & 2) != 0 ? new C4998fc.a.C8631a() : aVar);
    }
}
