package p000;

/* renamed from: Dx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0260Dx {

    /* renamed from: a */
    public final InterfaceC0195Cy f3024a;

    public C0260Dx(InterfaceC0195Cy interfaceC0195Cy) {
        AbstractC10379bz0.m10865q(interfaceC0195Cy, "clock");
        this.f3024a = interfaceC0195Cy;
    }

    /* renamed from: a */
    public final void m1677a(C10479ce0 c10479ce0) {
        c10479ce0.mo11080k();
        try {
            StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
            ((C13252td1) this.f3024a).getClass();
            sb.append(System.currentTimeMillis() - Nu2.f10534a);
            sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            c10479ce0.mo11082m(sb.toString());
            c10479ce0.mo11083t();
        } finally {
            c10479ce0.mo11085x();
        }
    }
}
