package p000;

import android.os.Bundle;
import com.onesignal.core.activities.PermissionsActivity;
import kotlin.jvm.functions.Function2;

/* renamed from: hn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11323hn1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f46598f;

    /* renamed from: g */
    public final /* synthetic */ PermissionsActivity f46599g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11323hn1(PermissionsActivity permissionsActivity, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46599g = permissionsActivity;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11323hn1(this.f46599g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11323hn1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46598f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            int i2 = PermissionsActivity.f38456c;
            PermissionsActivity permissionsActivity = this.f46599g;
            if (permissionsActivity.m24990f().f53452f == null) {
                Bundle extras = permissionsActivity.getIntent().getExtras();
                this.f46598f = 1;
                if (PermissionsActivity.m24989e(permissionsActivity, extras, this) == enumC1281TG) {
                    return enumC1281TG;
                }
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
