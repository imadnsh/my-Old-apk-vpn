package p000;

import android.app.Activity;
import android.app.AlertDialog;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OS0 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ EnumC10941fS0 f10899f;

    /* renamed from: g */
    public final /* synthetic */ String f10900g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OS0(EnumC10941fS0 enumC10941fS0, String str, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f10899f = enumC10941fS0;
        this.f10900g = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new OS0(this.f10899f, this.f10900g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OS0 os0 = (OS0) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        os0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        PS0.f11578a.getClass();
        InterfaceC9864Wl0 interfaceC9864Wl0 = PS0.f11579b;
        Activity activity = interfaceC9864Wl0 != null ? ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38469f : null;
        if (activity != null) {
            new AlertDialog.Builder(activity).setTitle(this.f10899f.toString()).setMessage(this.f10900g).show();
        }
        return Ti2.f14964a;
    }
}
