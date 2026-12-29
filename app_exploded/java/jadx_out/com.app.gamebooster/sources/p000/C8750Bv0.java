package p000;

import com.app.gamebooster.Utils;
import kotlin.jvm.functions.Function2;

/* renamed from: Bv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8750Bv0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C9128Iv0 f1414f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8750Bv0(C9128Iv0 c9128Iv0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f1414f = c9128Iv0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8750Bv0(this.f1414f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C8750Bv0 c8750Bv0 = (C8750Bv0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c8750Bv0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9128Iv0 c9128Iv0 = this.f1414f;
        boolean z = c9128Iv0.f6694d == EnumC13305tv0.f58071c;
        C14217zZ1 c14217zZ1 = c9128Iv0.f6701k;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(null);
        }
        c9128Iv0.f6701k = null;
        c9128Iv0.m3698c();
        C14217zZ1 c14217zZ12 = c9128Iv0.f6702l;
        if (c14217zZ12 != null) {
            c14217zZ12.mo8854c(null);
        }
        c9128Iv0.f6695e = null;
        c9128Iv0.f6696f.clear();
        c9128Iv0.f6694d = EnumC13305tv0.f58069a;
        c9128Iv0.f6697g = false;
        c9128Iv0.f6698h = false;
        c9128Iv0.f6702l = null;
        if (z) {
            Utils.appCancelLoad();
        }
        return Ti2.f14964a;
    }
}
