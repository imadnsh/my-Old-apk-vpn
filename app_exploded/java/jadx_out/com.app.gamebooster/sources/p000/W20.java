package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class W20 {
    /* renamed from: a */
    public static final C8812Cz0 m7818a(AbstractC9637Sf1 abstractC9637Sf1, String str, QD0 qd0, C9550Qq0 c9550Qq0) {
        AbstractC10379bz0.m10865q(abstractC9637Sf1, "op");
        AbstractC10379bz0.m10865q(str, "onesignalId");
        if (!c9550Qq0.m6103b()) {
            C8812Cz0.f2341d.getClass();
            return new C8812Cz0("onesignal_id", str, null);
        }
        if (!c9550Qq0.m6102a()) {
            C8812Cz0.f2341d.getClass();
            return new C8812Cz0("onesignal_id", str, null);
        }
        String externalId = abstractC9637Sf1.getExternalId();
        if (externalId != null) {
            return new C8812Cz0("external_id", externalId, qd0.m5942b(externalId));
        }
        PS0.m5635b("IV active but op has null externalId; falling back to onesignal_id", null);
        C8812Cz0.f2341d.getClass();
        return new C8812Cz0("onesignal_id", str, null);
    }

    /* renamed from: b */
    public static final String m7819b(AbstractC9637Sf1 abstractC9637Sf1, QD0 qd0, C9550Qq0 c9550Qq0) {
        String externalId;
        AbstractC10379bz0.m10865q(abstractC9637Sf1, "op");
        if (c9550Qq0.m6103b() && c9550Qq0.m6102a() && (externalId = abstractC9637Sf1.getExternalId()) != null) {
            return qd0.m5942b(externalId);
        }
        return null;
    }
}
