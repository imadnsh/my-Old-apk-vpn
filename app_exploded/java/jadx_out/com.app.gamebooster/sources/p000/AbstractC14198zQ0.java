package p000;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* renamed from: zQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC14198zQ0 implements InterfaceC13460us1 {

    /* renamed from: a */
    public final Executor f61823a;

    /* renamed from: b */
    public final C9076Hw0 f61824b;

    public AbstractC14198zQ0(Executor executor, C9076Hw0 c9076Hw0) {
        this.f61823a = executor;
        this.f61824b = c9076Hw0;
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
        InterfaceC14111ys1 interfaceC14111ys1 = c0249Dm.f2889c;
        C9120Ir0 c9120Ir0 = c0249Dm.f2887a;
        c0249Dm.m1595j("local", RemoteConfigComponent.FETCH_FILE_NAME);
        C14036yQ0 c14036yQ0 = new C14036yQ0(this, abstractC7491jm, interfaceC14111ys1, interfaceC13623vs1, mo34230e(), c9120Ir0, interfaceC14111ys1, interfaceC13623vs1);
        c0249Dm.m1589a(new C0223DM(c14036yQ0, 3));
        this.f61823a.execute(c14036yQ0);
    }

    /* renamed from: c */
    public final F00 m36310c(int i, InputStream inputStream) {
        C11770kZ0 c11770kZ0;
        C0025AN m161D;
        C9076Hw0 c9076Hw0 = this.f61824b;
        try {
            if (i > 0) {
                c9076Hw0.getClass();
                AbstractC10379bz0.m10865q(inputStream, "inputStream");
                c11770kZ0 = new C11770kZ0((AbstractC11281hZ0) c9076Hw0.f6090b, i);
                try {
                    ((C6454dm) c9076Hw0.f6091c).m28903u(inputStream, c11770kZ0);
                    C11607jZ0 m32010e = c11770kZ0.m32010e();
                    c11770kZ0.close();
                    m161D = C0025AN.m161D(m32010e);
                    C0025AN c0025an = m161D;
                    F00 f00 = new F00(c0025an);
                    AbstractC1922az.m10493b(inputStream);
                    c0025an.close();
                    return f00;
                } finally {
                }
            }
            c9076Hw0.getClass();
            AbstractC10379bz0.m10865q(inputStream, "inputStream");
            AbstractC11281hZ0 abstractC11281hZ0 = (AbstractC11281hZ0) c9076Hw0.f6090b;
            c11770kZ0 = new C11770kZ0(abstractC11281hZ0, abstractC11281hZ0.f46363j[0]);
            try {
                ((C6454dm) c9076Hw0.f6091c).m28903u(inputStream, c11770kZ0);
                C11607jZ0 m32010e2 = c11770kZ0.m32010e();
                c11770kZ0.close();
                m161D = C0025AN.m161D(m32010e2);
                C0025AN c0025an2 = m161D;
                F00 f002 = new F00(c0025an2);
                AbstractC1922az.m10493b(inputStream);
                c0025an2.close();
                return f002;
            } finally {
            }
        } catch (Throwable th) {
            AbstractC1922az.m10493b(inputStream);
            C0025AN.m164h(null);
            throw th;
        }
    }

    /* renamed from: d */
    public abstract F00 mo34229d(C9120Ir0 c9120Ir0);

    /* renamed from: e */
    public abstract String mo34230e();
}
