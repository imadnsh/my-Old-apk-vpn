package p000;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A41 {

    /* renamed from: a */
    public final ConcurrentLinkedQueue f45a = new ConcurrentLinkedQueue();

    /* renamed from: b */
    public B41 f46b;

    /* renamed from: a */
    public final void m78a(long j, L41 l41) {
        ArrayList<B41> arrayList = null;
        if (!m79b()) {
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                B41 b41 = this.f46b;
                if (b41 != null) {
                    if (b41.f806a > j) {
                        break;
                    }
                    arrayList2.add(b41);
                    this.f46b = null;
                }
                B41 b412 = (B41) this.f45a.poll();
                if (b412 == null) {
                    break;
                }
                if (b412.f806a > j) {
                    this.f46b = b412;
                    break;
                }
                arrayList2.add(b412);
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            for (B41 b413 : arrayList) {
                if (l41 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                b413.mo439a(l41);
            }
        }
    }

    /* renamed from: b */
    public final boolean m79b() {
        return this.f45a.isEmpty() && this.f46b == null;
    }
}
