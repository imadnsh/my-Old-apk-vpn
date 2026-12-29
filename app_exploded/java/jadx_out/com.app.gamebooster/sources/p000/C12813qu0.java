package p000;

import java.util.List;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;
import org.json.JSONException;

/* renamed from: qu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12813qu0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C11995lu0 f55841f;

    /* renamed from: g */
    public final /* synthetic */ List f55842g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12813qu0(C11995lu0 c11995lu0, List<C9986Ys0> list, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f55841f = c11995lu0;
        this.f55842g = list;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12813qu0(this.f55841f, this.f55842g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C12813qu0 c12813qu0 = (C12813qu0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c12813qu0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C11995lu0 c11995lu0 = this.f55841f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        try {
            R81.m6217O(((C0760LK) c11995lu0.f51926a).m4331a(), "in_app_message", null, null, null, null, null, new C12650pu0(c11995lu0, this.f55842g), TelnetCommand.DONT);
        } catch (JSONException e) {
            PS0.m5635b("Generating JSONArray from iam click ids:JSON Failed.", e);
        }
        return Ti2.f14964a;
    }
}
