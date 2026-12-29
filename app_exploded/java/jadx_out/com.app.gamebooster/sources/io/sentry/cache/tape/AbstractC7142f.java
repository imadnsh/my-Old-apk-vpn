package io.sentry.cache.tape;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.sentry.cache.tape.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC7142f implements Iterable, Closeable {
    public void clear() {
        mo30984j0(size());
    }

    /* renamed from: h0 */
    public abstract void mo30983h0(Comparable comparable);

    /* renamed from: i0 */
    public final List m30986i0() {
        int min = Math.min(size(), size());
        ArrayList arrayList = new ArrayList(min);
        Iterator it = iterator();
        for (int i = 0; i < min; i++) {
            arrayList.add(it.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: j0 */
    public abstract void mo30984j0(int i);

    /* renamed from: k0 */
    public void mo30985k0() {
    }

    public abstract int size();
}
