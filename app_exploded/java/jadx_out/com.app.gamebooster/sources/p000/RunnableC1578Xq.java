package p000;

import android.graphics.Bitmap;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: Xq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1578Xq implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18007a;

    /* renamed from: b */
    public final /* synthetic */ int f18008b;

    /* renamed from: c */
    public final /* synthetic */ int f18009c;

    /* renamed from: d */
    public final /* synthetic */ Object f18010d;

    public /* synthetic */ RunnableC1578Xq(int i, int i2, int i3, Object obj) {
        this.f18007a = i3;
        this.f18010d = obj;
        this.f18008b = i;
        this.f18009c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int intValue;
        switch (this.f18007a) {
            case 0:
                C1711Zq c1711Zq = (C1711Zq) this.f18010d;
                int i = this.f18008b;
                int i2 = this.f18009c;
                while (true) {
                    int i3 = c1711Zq.f19618j;
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    C13996y80 c13996y80 = c1711Zq.f19617i;
                    int i4 = c1711Zq.f19613e;
                    c13996y80.getClass();
                    C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, i4);
                    ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
                    C8700Ax0 it = m29598w0.iterator();
                    while (it.f700c) {
                        arrayList.add(Integer.valueOf(c13996y80.m35994j(it.nextInt() + i3)));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (c1711Zq.f19620l.contains(Integer.valueOf(((Number) next).intValue()))) {
                            arrayList2.add(next);
                        }
                    }
                    Set m34829y1 = AbstractC8207tz.m34829y1(arrayList2);
                    Set keySet = c1711Zq.f19614f.keySet();
                    AbstractC10379bz0.m10864p(keySet, "<get-keys>(...)");
                    ArrayDeque arrayDeque = new ArrayDeque(AbstractC11920lS1.m32219s0(keySet, m34829y1));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        int intValue2 = ((Number) it3.next()).intValue();
                        if (c1711Zq.f19614f.get(Integer.valueOf(intValue2)) == null) {
                            int i5 = c1711Zq.f19618j;
                            if (i5 == -1 || m34829y1.contains(Integer.valueOf(i5))) {
                                Integer num = (Integer) arrayDeque.pollFirst();
                                int intValue3 = num != null ? num.intValue() : -1;
                                C1645Yq c1645Yq = (C1645Yq) c1711Zq.f19614f.get(Integer.valueOf(intValue3));
                                C0025AN m168e = c1645Yq != null ? c1645Yq.f18848a.m168e() : null;
                                if (m168e == null) {
                                    AbstractC12141mo1 abstractC12141mo1 = c1711Zq.f19609a;
                                    abstractC12141mo1.getClass();
                                    C0025AN mo32539a = abstractC12141mo1.mo32539a(i, i2, Bitmap.Config.ARGB_8888);
                                    c1645Yq = new C1645Yq(mo32539a);
                                    m168e = mo32539a.clone();
                                }
                                c1645Yq.f18849b = true;
                                try {
                                    c1711Zq.m9075f(intValue2, m168e);
                                    m168e.close();
                                    c1711Zq.f19614f.remove(Integer.valueOf(intValue3));
                                    c1645Yq.f18849b = false;
                                    c1711Zq.f19614f.put(Integer.valueOf(intValue2), c1645Yq);
                                } finally {
                                }
                            }
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        intValue = (int) (c1711Zq.f19613e * 0.5f);
                    } else {
                        int size = arrayList2.size();
                        intValue = ((Number) arrayList2.get(C10987fk0.m29587r((int) (size * 0.5f), 0, size - 1))).intValue();
                    }
                    c1711Zq.f19615g = intValue;
                    c1711Zq.f19616h = false;
                    return;
                    break;
                }
                break;
            default:
                ((WindowsInsetsManager) this.f18010d).lambda$updateInsets$1(this.f18008b, this.f18009c);
                return;
        }
    }
}
