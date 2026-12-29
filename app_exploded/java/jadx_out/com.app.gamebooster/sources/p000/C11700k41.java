package p000;

import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: k41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11700k41 extends P32 implements Function2 {

    /* renamed from: f */
    public int f50575f;

    /* renamed from: g */
    public final /* synthetic */ Context f50576g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11700k41(Context context, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f50576g = context;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11700k41(this.f50576g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11700k41) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f50575f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        Context context = this.f50576g;
        C9800Vg0 c9800Vg0 = new C9800Vg0(context);
        this.f50575f = 1;
        String packageName = context.getPackageName();
        List<AppWidgetProviderInfo> installedProviders = c9800Vg0.f16432b.getInstalledProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : installedProviders) {
            if (AbstractC10379bz0.m10859k(((AppWidgetProviderInfo) obj2).provider.getPackageName(), packageName)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AppWidgetProviderInfo) it.next()).provider.getClassName());
        }
        Object mo142a = ((InterfaceC1284TJ) c9800Vg0.f16433c.getValue()).mo142a(new C9584Rg0(AbstractC8207tz.m34829y1(arrayList2), null), this);
        if (mo142a != EnumC1281TG.f14601a) {
            mo142a = ti2;
        }
        return mo142a == enumC1281TG ? enumC1281TG : ti2;
    }
}
