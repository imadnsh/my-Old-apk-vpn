package p000;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Lu2 extends Ku2 {

    /* renamed from: i */
    public static final String f9015i = C13996y80.m35990l("WorkContinuationImpl");

    /* renamed from: a */
    public final Zu2 f9016a;

    /* renamed from: b */
    public final String f9017b;

    /* renamed from: c */
    public final int f9018c;

    /* renamed from: d */
    public final List f9019d;

    /* renamed from: e */
    public final ArrayList f9020e;

    /* renamed from: f */
    public final ArrayList f9021f = new ArrayList();

    /* renamed from: g */
    public boolean f9022g;

    /* renamed from: h */
    public C11197gz2 f9023h;

    public Lu2(Zu2 zu2, String str, int i, List list, int i2) {
        this.f9016a = zu2;
        this.f9017b = str;
        this.f9018c = i;
        this.f9019d = list;
        this.f9020e = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i == 1 && ((AbstractC12000lv2) list.get(i3)).f51952b.f55207u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String uuid = ((AbstractC12000lv2) list.get(i3)).f51951a.toString();
            AbstractC10379bz0.m10864p(uuid, "id.toString()");
            this.f9020e.add(uuid);
            this.f9021f.add(uuid);
        }
    }

    /* renamed from: e */
    public static HashSet m4578e(Lu2 lu2) {
        HashSet hashSet = new HashSet();
        lu2.getClass();
        return hashSet;
    }

    /* renamed from: d */
    public final C11197gz2 m4579d() {
        if (this.f9022g) {
            C13996y80.m35989h().m35996m(f9015i, "Already enqueued work ids (" + TextUtils.join(", ", this.f9020e) + ")");
        } else {
            C11197gz2 c11197gz2 = new C11197gz2(1, (byte) 0);
            this.f9016a.f19692d.m35079a(new RunnableC10385c10(this, c11197gz2));
            this.f9023h = c11197gz2;
        }
        return this.f9023h;
    }
}
