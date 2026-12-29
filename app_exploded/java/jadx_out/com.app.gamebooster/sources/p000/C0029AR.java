package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: AR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0029AR implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f217a;

    /* renamed from: b */
    public final C0095BR f218b;

    public /* synthetic */ C0029AR(C0095BR c0095br, int i) {
        this.f217a = i;
        this.f218b = c0095br;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f217a) {
            case 0:
                Ig2 ig2 = (Ig2) obj;
                AbstractC10379bz0.m10865q(ig2, "it");
                if (ig2.mo3232c()) {
                    return "*";
                }
                AbstractC13206tI0 mo3231b = ig2.mo3231b();
                AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
                String m566X = this.f218b.m566X(mo3231b);
                if (ig2.mo3230a() == Rl2.f13333c) {
                    return m566X;
                }
                return ig2.mo3230a() + ' ' + m566X;
            default:
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) obj;
                AbstractC10379bz0.m10862n(abstractC13206tI0);
                return this.f218b.m566X(abstractC13206tI0);
        }
    }
}
