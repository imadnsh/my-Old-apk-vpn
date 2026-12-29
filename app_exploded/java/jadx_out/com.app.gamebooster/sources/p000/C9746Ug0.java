package p000;

import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: Ug0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9746Ug0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f15635f;

    /* renamed from: g */
    public final /* synthetic */ String f15636g;

    /* renamed from: h */
    public final /* synthetic */ String f15637h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9746Ug0(String str, String str2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15636g = str;
        this.f15637h = str2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9746Ug0 c9746Ug0 = new C9746Ug0(this.f15636g, this.f15637h, interfaceC8489yF);
        c9746Ug0.f15635f = obj;
        return c9746Ug0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9746Ug0) create((AbstractC10356br1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        AbstractC10356br1 abstractC10356br1 = (AbstractC10356br1) this.f15635f;
        I31 m10744c = abstractC10356br1.m10744c();
        C10037Zq1 c10037Zq1 = C9800Vg0.f16430g;
        Set set = (Set) abstractC10356br1.mo3410b(c10037Zq1);
        if (set == null) {
            set = C13972y00.f60869a;
        }
        String str = this.f15636g;
        m10744c.m3414h(c10037Zq1, AbstractC11920lS1.m32221u0(set, str));
        m10744c.m3414h(C9422Og0.m5313a(C9800Vg0.f16427d, str), this.f15637h);
        return m10744c.m10745d();
    }
}
