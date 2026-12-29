package p000;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import p000.C14142z22;

/* renamed from: yD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14011yD1 implements InterfaceC9546Qo0 {

    /* renamed from: a */
    public final C9280Lq0 f60981a;

    /* renamed from: b */
    public final C12811qt1 f60982b;

    /* renamed from: c */
    public final C13980y22 f60983c;

    /* renamed from: d */
    public final C7875pD f60984d;

    public C14011yD1(C9280Lq0 c9280Lq0, C12811qt1 c12811qt1, C13980y22 c13980y22, C7875pD c7875pD) {
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(c12811qt1, "_propertiesModelStore");
        AbstractC10379bz0.m10865q(c13980y22, "_subscriptionsModelStore");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f60981a = c9280Lq0;
        this.f60982b = c12811qt1;
        this.f60983c = c13980y22;
        this.f60984d = c7875pD;
    }

    /* renamed from: a */
    public final ArrayList m36051a(String str, String str2) {
        Object obj;
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(str2, "onesignalId");
        C9226Kq0 c9226Kq0 = new C9226Kq0();
        c9226Kq0.m5841u(this.f60981a.m32482a(), null);
        new C12648pt1().m5841u(this.f60982b.m32482a(), null);
        ArrayList arrayList = new ArrayList();
        C13980y22 c13980y22 = this.f60983c;
        for (C13817x22 c13817x22 : c13980y22.m10931f()) {
            C13817x22 c13817x222 = new C13817x22();
            c13817x222.m5841u(c13817x22, null);
            arrayList.add(c13817x222);
        }
        if (!AbstractC10379bz0.m10859k(c9226Kq0.getOnesignalId(), str2)) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C12412oT0(str, str2, c9226Kq0.getExternalId(), null, 8, null));
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC10379bz0.m10859k(((C13817x22) obj).getId(), ((C7791oD) this.f60984d.m32482a()).getPushSubscriptionId())) {
                break;
            }
        }
        C13817x22 c13817x223 = (C13817x22) obj;
        if (c13817x223 != null) {
            String externalId = c9226Kq0.getExternalId();
            C13817x22 c13817x224 = (C13817x22) c13980y22.m10930e(c13817x223.getId());
            if (c13817x224 != null) {
                Q01.m5813B(c13817x224, "remoteDisabledReason", 0, "HYDRATE", 8);
            }
            Q01.m5813B(c13817x223, "remoteDisabledReason", 0, null, 12);
            C14142z22.f61607e.getClass();
            Pair m36270a = C14142z22.C8544a.m36270a(c13817x223);
            arrayList2.add(new C7728nH(str, str2, externalId, c13817x223.getId(), c13817x223.getType(), ((Boolean) m36270a.f51157a).booleanValue(), c13817x223.getAddress(), (K22) m36270a.f51158b));
        }
        arrayList2.add(new XF1(str, str2, c9226Kq0.getExternalId()));
        return arrayList2;
    }
}
