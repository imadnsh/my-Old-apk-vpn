package androidx.work;

import android.annotation.SuppressLint;
import java.util.Collections;
import java.util.List;
import p000.C10810ef1;
import p000.C11197gz2;
import p000.Lu2;
import p000.Zu2;

@SuppressLint({"AddedAbstractMethod"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class WorkManager {
    /* renamed from: a */
    public final void m10457a(C10810ef1 c10810ef1) {
        List singletonList = Collections.singletonList(c10810ef1);
        Zu2 zu2 = (Zu2) this;
        if (singletonList.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        new Lu2(zu2, null, 2, singletonList, 0).m4579d();
    }

    /* renamed from: b */
    public final C11197gz2 m10458b(String str, int i, C10810ef1 c10810ef1) {
        return new Lu2((Zu2) this, str, i, Collections.singletonList(c10810ef1), 0).m4579d();
    }
}
