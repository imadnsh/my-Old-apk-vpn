package p000;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import kotlin.jvm.functions.Function2;

/* renamed from: Sg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1244Sg extends P32 implements Function2 {

    /* renamed from: f */
    public int f14052f;

    /* renamed from: g */
    public /* synthetic */ Object f14053g;

    /* renamed from: h */
    public final /* synthetic */ C1437Vg f14054h;

    /* renamed from: i */
    public final /* synthetic */ Context f14055i;

    /* renamed from: j */
    public final /* synthetic */ V31 f14056j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1244Sg(C1437Vg c1437Vg, Context context, V31 v31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f14054h = c1437Vg;
        this.f14055i = context;
        this.f14056j = v31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1244Sg c1244Sg = new C1244Sg(this.f14054h, this.f14055i, this.f14056j, interfaceC8489yF);
        c1244Sg.f14053g = obj;
        return c1244Sg;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1244Sg) create((C13297ts1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C13297ts1 c13297ts1;
        C10272bK0 c10272bK0;
        T31 mo3865C;
        long m33908b;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f14052f;
        Context context = this.f14055i;
        C1437Vg c1437Vg = this.f14054h;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13297ts1 c13297ts12 = (C13297ts1) this.f14053g;
            if (c1437Vg.f16422i.getValue() != null || (c10272bK0 = c1437Vg.f16417d.f8807c) == null) {
                c13297ts1 = c13297ts12;
                obj = null;
            } else {
                InterfaceC7661mD interfaceC7661mD = c1437Vg.f16419f;
                String str = c1437Vg.f16414a;
                this.f14053g = c13297ts12;
                this.f14052f = 1;
                Object m33056c = ((C12447oh0) interfaceC7661mD).m33056c(context, c10272bK0, str, this);
                if (m33056c == enumC1281TG) {
                    return enumC1281TG;
                }
                c13297ts1 = c13297ts12;
                obj = m33056c;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c13297ts1 = (C13297ts1) this.f14053g;
            AbstractC13426uh0.m34954S(obj);
        }
        V31 v31 = this.f14056j;
        OW1 m7650j = VW1.m7650j();
        T31 t31 = m7650j instanceof T31 ? (T31) m7650j : null;
        if (t31 == null || (mo3865C = t31.mo3865C(null, null)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            OW1 m5222j = mo3865C.m5222j();
            try {
                C0784Lg c0784Lg = c1437Vg.f16418e;
                C9433Ol1 c9433Ol1 = c1437Vg.f16423j;
                int i2 = c0784Lg.f8804a;
                boolean z = false;
                if (Integer.MIN_VALUE <= i2 && i2 < -1) {
                    z = true;
                }
                if (!z) {
                    Object systemService = context.getSystemService("appwidget");
                    AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.appwidget.AppWidgetManager");
                    AppWidgetManager appWidgetManager = (AppWidgetManager) systemService;
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    AppWidgetProviderInfo appWidgetInfo = appWidgetManager.getAppWidgetInfo(c0784Lg.f8804a);
                    if (appWidgetInfo == null) {
                        m33908b = 0;
                    } else {
                        int min = Math.min(appWidgetInfo.minWidth, (1 & appWidgetInfo.resizeMode) != 0 ? appWidgetInfo.minResizeWidth : Integer.MAX_VALUE);
                        int min2 = Math.min(appWidgetInfo.minHeight, (appWidgetInfo.resizeMode & 2) != 0 ? appWidgetInfo.minResizeHeight : Integer.MAX_VALUE);
                        float f = displayMetrics.density;
                        m33908b = AbstractC12937rh0.m33908b(min / f, min2 / f);
                    }
                    v31.setValue(new C0625JV(m33908b));
                    if (((Bundle) c9433Ol1.getValue()) == null) {
                        c9433Ol1.setValue(appWidgetManager.getAppWidgetOptions(c0784Lg.f8804a));
                    }
                }
                if (obj != null) {
                    c1437Vg.f16422i.setValue(obj);
                }
                c13297ts1.setValue(Boolean.TRUE);
                OW1.m5213q(m5222j);
                mo3865C.mo3871w().mo3144k();
                mo3865C.mo3866c();
                return Ti2.f14964a;
            } catch (Throwable th) {
                OW1.m5213q(m5222j);
                throw th;
            }
        } catch (Throwable th2) {
            mo3865C.mo3866c();
            throw th2;
        }
    }
}
