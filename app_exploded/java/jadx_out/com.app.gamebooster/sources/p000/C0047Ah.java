package p000;

import android.content.Context;
import android.os.Build;
import android.widget.RemoteViews;
import io.sentry.android.core.AbstractC6925S;
import kotlin.jvm.functions.Function2;

/* renamed from: Ah */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0047Ah extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f443i;

    /* renamed from: j */
    public final /* synthetic */ YE1 f444j;

    /* renamed from: k */
    public final /* synthetic */ YE1 f445k;

    /* renamed from: l */
    public final /* synthetic */ RemoteViews f446l;

    /* renamed from: m */
    public final /* synthetic */ C9454Ow0 f447m;

    /* renamed from: n */
    public final /* synthetic */ YE1 f448n;

    /* renamed from: o */
    public final /* synthetic */ YE1 f449o;

    /* renamed from: p */
    public final /* synthetic */ YE1 f450p;

    /* renamed from: q */
    public final /* synthetic */ YE1 f451q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0047Ah(YE1 ye1, YE1 ye12, YE1 ye13, Context context, RemoteViews remoteViews, C9454Ow0 c9454Ow0, YE1 ye14, YE1 ye15, YE1 ye16, C12604pe2 c12604pe2, YE1 ye17, YE1 ye18, YE1 ye19) {
        super(2);
        this.f443i = ye1;
        this.f444j = ye12;
        this.f445k = ye13;
        this.f446l = remoteViews;
        this.f447m = c9454Ow0;
        this.f448n = ye14;
        this.f449o = ye16;
        this.f450p = ye18;
        this.f451q = ye19;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C12621pk1 c12621pk1;
        InterfaceC10815eh0 interfaceC10815eh0 = (InterfaceC10815eh0) obj2;
        if (interfaceC10815eh0 instanceof C1005P3) {
            YE1 ye1 = this.f443i;
            if (ye1.f18428a != null) {
                AbstractC6925S.m30769z("GlanceAppWidget", "More than one clickable defined on the same GlanceModifier, only the last one will be used.");
            }
            ye1.f18428a = interfaceC10815eh0;
        } else if (interfaceC10815eh0 instanceof Xs2) {
            this.f444j.f18428a = interfaceC10815eh0;
        } else if (interfaceC10815eh0 instanceof C9752Uj0) {
            this.f445k.f18428a = interfaceC10815eh0;
        } else if (interfaceC10815eh0 instanceof InterfaceC0448Gl) {
            InterfaceC0448Gl interfaceC0448Gl = (InterfaceC0448Gl) interfaceC10815eh0;
            int i = this.f447m.f11264a;
            boolean z = interfaceC0448Gl instanceof C0377Fl;
            RemoteViews remoteViews = this.f446l;
            if (z) {
                remoteViews.setInt(i, "setBackgroundResource", ((C0377Fl) interfaceC0448Gl).f4500a.f2070a);
            } else if (interfaceC0448Gl instanceof C0312El) {
                InterfaceC0591Iz interfaceC0591Iz = ((C0312El) interfaceC0448Gl).f3681a;
                if (interfaceC0591Iz instanceof C13344u80) {
                    remoteViews.setInt(i, "setBackgroundColor", AbstractC14007yB2.m36023a0(((C13344u80) interfaceC0591Iz).f58215a));
                } else if (interfaceC0591Iz instanceof MH1) {
                    int i2 = ((MH1) interfaceC0591Iz).f9269a;
                    if (Build.VERSION.SDK_INT >= 31) {
                        HG1.m3023d(remoteViews, i, "setBackgroundColor", i2);
                    } else {
                        remoteViews.setInt(i, "setBackgroundResource", i2);
                    }
                } else {
                    AbstractC6925S.m30769z("GlanceAppWidget", "Unexpected background color modifier: " + interfaceC0591Iz);
                }
            }
        } else if (interfaceC10815eh0 instanceof C12621pk1) {
            YE1 ye12 = this.f448n;
            C12621pk1 c12621pk12 = (C12621pk1) ye12.f18428a;
            if (c12621pk12 != null) {
                C12621pk1 c12621pk13 = (C12621pk1) interfaceC10815eh0;
                c12621pk1 = new C12621pk1(c12621pk12.f55035a.m32317a(c12621pk13.f55035a), c12621pk12.f55036b.m32317a(c12621pk13.f55036b), c12621pk12.f55037c.m32317a(c12621pk13.f55037c), c12621pk12.f55038d.m32317a(c12621pk13.f55038d), c12621pk12.f55039e.m32317a(c12621pk13.f55039e), c12621pk12.f55040f.m32317a(c12621pk13.f55040f));
            } else {
                c12621pk1 = (C12621pk1) interfaceC10815eh0;
            }
            ye12.f18428a = c12621pk1;
        } else if (interfaceC10815eh0 instanceof C0084BG) {
            this.f449o.f18428a = ((C0084BG) interfaceC10815eh0).f933a;
        } else if (!(interfaceC10815eh0 instanceof C8282v7)) {
            if (interfaceC10815eh0 instanceof C00) {
                this.f450p.f18428a = interfaceC10815eh0;
            } else if (interfaceC10815eh0 instanceof LP1) {
                this.f451q.f18428a = interfaceC10815eh0;
            } else {
                AbstractC6925S.m30769z("GlanceAppWidget", "Unknown modifier '" + interfaceC10815eh0 + "', nothing done.");
            }
        }
        return Ti2.f14964a;
    }
}
