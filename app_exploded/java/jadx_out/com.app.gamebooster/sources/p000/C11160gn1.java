package p000;

import com.onesignal.core.activities.PermissionsActivity;
import kotlin.jvm.functions.Function2;

/* renamed from: gn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11160gn1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45841f;

    /* renamed from: g */
    public final /* synthetic */ PermissionsActivity f45842g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11160gn1(PermissionsActivity permissionsActivity, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45842g = permissionsActivity;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11160gn1(this.f45842g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11160gn1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45841f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            int i2 = PermissionsActivity.f38456c;
            PermissionsActivity permissionsActivity = this.f45842g;
            C13360uD1 c13360uD1 = permissionsActivity.m24990f().f53450d;
            C10997fn1 c10997fn1 = new C10997fn1(permissionsActivity, null);
            this.f45841f = 1;
            if (C90.m1106s(c13360uD1, c10997fn1, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
