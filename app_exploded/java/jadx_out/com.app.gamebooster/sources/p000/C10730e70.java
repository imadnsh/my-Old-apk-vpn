package p000;

import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: e70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10730e70 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C10567d70 f43837f;

    /* renamed from: g */
    public final /* synthetic */ String f43838g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10730e70(C10567d70 c10567d70, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f43837f = c10567d70;
        this.f43838g = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10730e70(this.f43837f, this.f43838g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10730e70 c10730e70 = (C10730e70) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10730e70.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        String str = this.f43838g;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        try {
            C10567d70 c10567d70 = this.f43837f;
            int i = C10567d70.f43099c;
            PS0.m5634a("FileLogStore: delete id=" + str + " deleted=" + new File(c10567d70.m28735e(), str).delete(), null);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            GD0.m2539u(th, AbstractC0804Lz.m4597n("FileLogStore: delete failed id=", str, ": "), null);
        }
        return Ti2.f14964a;
    }
}
