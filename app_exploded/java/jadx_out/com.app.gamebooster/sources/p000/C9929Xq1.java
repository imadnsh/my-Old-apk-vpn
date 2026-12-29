package p000;

import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: Xq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9929Xq1 implements InterfaceC11238hD1 {

    /* renamed from: a */
    public final String f18011a;

    /* renamed from: b */
    public final T41 f18012b;

    /* renamed from: c */
    public final Function1 f18013c;

    /* renamed from: d */
    public final InterfaceC1218SG f18014d;

    /* renamed from: e */
    public final Object f18015e = new Object();

    /* renamed from: f */
    public volatile C9875Wq1 f18016f;

    public C9929Xq1(String str, T41 t41, Function1 function1, InterfaceC1218SG interfaceC1218SG) {
        this.f18011a = str;
        this.f18012b = t41;
        this.f18013c = function1;
        this.f18014d = interfaceC1218SG;
    }

    @Override // p000.InterfaceC11238hD1
    public final Object getValue(Object obj, InterfaceC12711qF0 interfaceC12711qF0) {
        C9875Wq1 c9875Wq1;
        Context context = (Context) obj;
        AbstractC10379bz0.m10865q(context, "thisRef");
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
        C9875Wq1 c9875Wq12 = this.f18016f;
        if (c9875Wq12 != null) {
            return c9875Wq12;
        }
        synchronized (this.f18015e) {
            try {
                if (this.f18016f == null) {
                    Context applicationContext = context.getApplicationContext();
                    InterfaceC1674ZG interfaceC1674ZG = this.f18012b;
                    Function1 function1 = this.f18013c;
                    AbstractC10379bz0.m10864p(applicationContext, "applicationContext");
                    List list = (List) function1.invoke(applicationContext);
                    InterfaceC1218SG interfaceC1218SG = this.f18014d;
                    C6539f3 c6539f3 = new C6539f3(13, applicationContext, this);
                    AbstractC10379bz0.m10865q(list, "migrations");
                    C12689q70 c12689q70 = new C12689q70(TA1.f14525g, new C7684ma((InterfaceC13254te0) c6539f3, 22));
                    if (interfaceC1674ZG == null) {
                        interfaceC1674ZG = new C10381bz2(29);
                    }
                    this.f18016f = new C9875Wq1(new C9875Wq1(new C0022AK(c12689q70, Uv2.m7483R(new C0153CJ(list, null)), interfaceC1674ZG, interfaceC1218SG)));
                }
                c9875Wq1 = this.f18016f;
                AbstractC10379bz0.m10862n(c9875Wq1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c9875Wq1;
    }
}
