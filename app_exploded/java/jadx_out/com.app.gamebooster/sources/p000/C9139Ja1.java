package p000;

import android.app.Activity;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import kotlin.jvm.functions.Function2;

/* renamed from: Ja1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9139Ja1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Activity f7243f;

    /* renamed from: g */
    public final /* synthetic */ Intent f7244g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9139Ja1(Activity activity, Intent intent, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7243f = activity;
        this.f7244g = intent;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9139Ja1(this.f7243f, this.f7244g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9139Ja1 c9139Ja1 = (C9139Ja1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c9139Ja1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f7243f, this.f7244g);
        return Ti2.f14964a;
    }
}
