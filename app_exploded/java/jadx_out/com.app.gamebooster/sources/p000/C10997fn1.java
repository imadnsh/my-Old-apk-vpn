package p000;

import com.onesignal.core.activities.PermissionsActivity;
import kotlin.jvm.functions.Function2;

/* renamed from: fn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10997fn1 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ boolean f45205f;

    /* renamed from: g */
    public final /* synthetic */ PermissionsActivity f45206g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10997fn1(PermissionsActivity permissionsActivity, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45206g = permissionsActivity;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10997fn1 c10997fn1 = new C10997fn1(this.f45206g, interfaceC8489yF);
        c10997fn1.f45205f = ((Boolean) obj).booleanValue();
        return c10997fn1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        C10997fn1 c10997fn1 = (C10997fn1) create(bool, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10997fn1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        if (this.f45205f) {
            int i = PermissionsActivity.f38456c;
            PermissionsActivity permissionsActivity = this.f45206g;
            permissionsActivity.finish();
            permissionsActivity.overridePendingTransition(2130772035, 2130772036);
        }
        return Ti2.f14964a;
    }
}
