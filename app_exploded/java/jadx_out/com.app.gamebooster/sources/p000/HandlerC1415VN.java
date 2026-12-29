package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.util.CopyOnWriteMultiset;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: VN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HandlerC1415VN extends Handler {

    /* renamed from: a */
    public final /* synthetic */ C1484WN f16226a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1415VN(C1484WN c1484wn, Looper looper) {
        super(looper);
        this.f16226a = c1484wn;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C1484WN c1484wn = this.f16226a;
        S30 s30 = c1484wn.f16891b;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            C10251bA2 c10251bA2 = c1484wn.f16892c;
            if (obj == c1484wn.f16913x) {
                if (c1484wn.f16904o == 2 || c1484wn.m7915h()) {
                    c1484wn.f16913x = null;
                    if (obj2 instanceof Exception) {
                        c10251bA2.m10606R((Exception) obj2, false);
                        return;
                    }
                    try {
                        s30.mo6622f((byte[]) obj2);
                        c10251bA2.f21692b = null;
                        HashSet hashSet = (HashSet) c10251bA2.f21691a;
                        AbstractC12315ns0 m32843q = AbstractC12315ns0.m32843q(hashSet);
                        hashSet.clear();
                        C11663js0 listIterator = m32843q.listIterator(0);
                        while (listIterator.hasNext()) {
                            C1484WN c1484wn2 = (C1484WN) listIterator.next();
                            if (c1484wn2.m7918k()) {
                                c1484wn2.m7914g(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        c10251bA2.m10606R(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        CopyOnWriteMultiset copyOnWriteMultiset = c1484wn.f16897h;
        if (obj == c1484wn.f16912w && c1484wn.m7915h()) {
            c1484wn.f16912w = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                c1484wn.m7917j(false, (Throwable) obj2);
                return;
            }
            try {
                byte[] mo6627k = s30.mo6627k(c1484wn.f16910u, (byte[]) obj2);
                if (c1484wn.f16911v != null && mo6627k != null && mo6627k.length != 0) {
                    c1484wn.f16911v = mo6627k;
                }
                c1484wn.f16904o = 4;
                Iterator it = copyOnWriteMultiset.elementSet().iterator();
                while (it.hasNext()) {
                    ((C8030rX) it.next()).m33830a();
                }
            } catch (Exception e2) {
                e = e2;
                c1484wn.m7917j(true, e);
            } catch (NoSuchMethodError e3) {
                e = e3;
                c1484wn.m7917j(true, e);
            }
        }
    }
}
