package p000;

import android.content.Intent;
import android.os.Bundle;
import com.onesignal.core.activities.PermissionsActivity;
import kotlin.jvm.functions.Function2;

/* renamed from: in1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11486in1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f47328f;

    /* renamed from: g */
    public final /* synthetic */ PermissionsActivity f47329g;

    /* renamed from: h */
    public final /* synthetic */ Intent f47330h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11486in1(PermissionsActivity permissionsActivity, Intent intent, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f47329g = permissionsActivity;
        this.f47330h = intent;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11486in1(this.f47329g, this.f47330h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11486in1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f47328f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Bundle extras = this.f47330h.getExtras();
            this.f47328f = 1;
            if (PermissionsActivity.m24989e(this.f47329g, extras, this) == enumC1281TG) {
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
