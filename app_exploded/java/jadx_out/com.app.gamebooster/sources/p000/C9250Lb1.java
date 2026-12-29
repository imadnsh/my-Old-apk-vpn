package p000;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: Lb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9250Lb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ String f8777f;

    /* renamed from: g */
    public final /* synthetic */ C12920rb1 f8778g;

    /* renamed from: h */
    public final /* synthetic */ List f8779h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9250Lb1(String str, C12920rb1 c12920rb1, List<C9436On0> list, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8777f = str;
        this.f8778g = c12920rb1;
        this.f8779h = list;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9250Lb1(this.f8777f, this.f8778g, this.f8779h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9250Lb1 c9250Lb1 = (C9250Lb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c9250Lb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        String str = this.f8777f;
        C8875Ec1 m4331a = ((C0760LK) this.f8778g.f56228c).m4331a();
        C12920rb1.f56224f.getClass();
        R81.m6217O(m4331a, "notification", C12920rb1.f56225g, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", new String[]{str}, "_id DESC", null, new C9196Kb1(this.f8779h, str), 176);
        return Ti2.f14964a;
    }
}
