package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import io.sentry.android.core.AbstractC6925S;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: B3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0071B3 extends P32 implements Function2 {

    /* renamed from: f */
    public int f790f;

    /* renamed from: g */
    public final /* synthetic */ Intent f791g;

    /* renamed from: h */
    public final /* synthetic */ Context f792h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0071B3(Intent intent, Context context, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f791g = intent;
        this.f792h = context;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0071B3(this.f791g, this.f792h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C0071B3 c0071b3 = (C0071B3) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c0071b3.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Intent intent = this.f791g;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f790f;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            AbstractC6925S.m30752i("GlanceAppWidget", "Error in Glance App Widget", th);
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw new IllegalArgumentException("The intent must have action parameters extras.");
        }
        Bundle bundle = extras.getBundle("ActionCallbackBroadcastReceiver:parameters");
        if (bundle == null) {
            throw new IllegalArgumentException("The intent must contain a parameters bundle using extra: ActionCallbackBroadcastReceiver:parameters");
        }
        LinkedHashMap linkedHashMap = AbstractC1609YI.m8543y(new AbstractC1140R3[0]).f46843a;
        for (String str : bundle.keySet()) {
            C1072Q3 c1072q3 = new C1072Q3(str);
            Object obj2 = bundle.get(str);
            linkedHashMap.get(c1072q3);
            if (obj2 == null) {
                linkedHashMap.remove(c1072q3);
            } else {
                linkedHashMap.put(c1072q3, obj2);
            }
        }
        if (extras.containsKey("android.widget.extra.CHECKED")) {
            C1072Q3 c1072q32 = C90.f1666i;
            Boolean valueOf = Boolean.valueOf(extras.getBoolean("android.widget.extra.CHECKED"));
            linkedHashMap.get(c1072q32);
            linkedHashMap.put(c1072q32, valueOf);
        }
        String string = extras.getString("ActionCallbackBroadcastReceiver:callbackClass");
        if (string == null) {
            throw new IllegalArgumentException("The intent must contain a work class name string using extra: ActionCallbackBroadcastReceiver:callbackClass");
        }
        if (!intent.hasExtra("ActionCallbackBroadcastReceiver:appWidgetId")) {
            throw new IllegalArgumentException("To update the widget, the intent must contain the AppWidgetId integer using extra: ActionCallbackBroadcastReceiver:appWidgetId");
        }
        extras.getInt("ActionCallbackBroadcastReceiver:appWidgetId");
        this.f790f = 1;
        Class<?> cls = Class.forName(string);
        if (!InterfaceC0005A3.class.isAssignableFrom(cls)) {
            throw new IllegalStateException("Provided class must implement ActionCallback.");
        }
        AbstractC10379bz0.m10863o(cls.getDeclaredConstructor(null).newInstance(null), "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback");
        throw new ClassCastException();
    }
}
