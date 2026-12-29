package p000;

/* renamed from: p10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12508p10 extends AbstractC0392G {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC12508p10(AbstractC13372uJ1 abstractC13372uJ1, int i) {
        super(abstractC13372uJ1);
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(abstractC13372uJ1, "database");
                super(abstractC13372uJ1);
                break;
            default:
                break;
        }
    }

    /* renamed from: p */
    public abstract void mo30290p(A32 a32, Object obj);

    /* renamed from: q */
    public void m33125q(Object obj) {
        A32 m2469a = m2469a();
        try {
            mo30290p(m2469a, obj);
            m2469a.mo75F();
        } finally {
            m2474l(m2469a);
        }
    }

    /* renamed from: s */
    public void m33126s(Object[] objArr) {
        A32 m2469a = m2469a();
        try {
            for (Object obj : objArr) {
                mo30290p(m2469a, obj);
                m2469a.mo75F();
            }
        } finally {
            m2474l(m2469a);
        }
    }
}
