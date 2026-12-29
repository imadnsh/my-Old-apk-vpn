package p000;

import android.util.Base64;
import kotlin.jvm.functions.Function2;

/* renamed from: FK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0349FK extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f4152f;

    /* renamed from: g */
    public final /* synthetic */ C10037Zq1 f4153g;

    /* renamed from: h */
    public final /* synthetic */ C0323Ew f4154h;

    /* renamed from: i */
    public final /* synthetic */ C10037Zq1 f4155i;

    /* renamed from: j */
    public final /* synthetic */ C10037Zq1 f4156j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349FK(C10037Zq1 c10037Zq1, C0323Ew c0323Ew, C10037Zq1 c10037Zq12, C10037Zq1 c10037Zq13, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4153g = c10037Zq1;
        this.f4154h = c0323Ew;
        this.f4155i = c10037Zq12;
        this.f4156j = c10037Zq13;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0349FK c0349fk = new C0349FK(this.f4153g, this.f4154h, this.f4155i, this.f4156j, interfaceC8489yF);
        c0349fk.f4152f = obj;
        return c0349fk;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C0349FK c0349fk = (C0349FK) create((I31) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c0349fk.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        I31 i31 = (I31) this.f4152f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C0323Ew c0323Ew = this.f4154h;
        i31.m3413g(this.f4153g, Base64.encodeToString((byte[]) c0323Ew.f6810a, 0));
        i31.m3413g(this.f4155i, Base64.encodeToString((byte[]) c0323Ew.f6811b, 0));
        i31.m3413g(this.f4156j, c0323Ew.f3831c);
        return Ti2.f14964a;
    }
}
