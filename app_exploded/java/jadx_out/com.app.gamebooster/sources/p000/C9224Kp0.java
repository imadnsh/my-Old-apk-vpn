package p000;

import java.net.InetAddress;
import kotlin.jvm.functions.Function2;

/* renamed from: Kp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9224Kp0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ String f8211f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9224Kp0(String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8211f = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9224Kp0(this.f8211f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9224Kp0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InetAddress byName = InetAddress.getByName(this.f8211f);
        AbstractC10379bz0.m10862n(byName);
        return new C9116Ip0(byName);
    }
}
