package p000;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class X21 implements InterfaceC8849Dq1 {

    /* renamed from: a */
    public final LinkedList f17372a;

    public X21(ArrayList arrayList) {
        this.f17372a = new LinkedList(arrayList);
    }

    @Override // p000.InterfaceC8849Dq1
    /* renamed from: a */
    public final C0025AN mo1387a(Bitmap bitmap, AbstractC12141mo1 abstractC12141mo1) {
        LinkedList linkedList = this.f17372a;
        AbstractC10379bz0.m10865q(bitmap, "sourceBitmap");
        AbstractC10379bz0.m10865q(abstractC12141mo1, "bitmapFactory");
        C0025AN c0025an = null;
        try {
            Iterator it = linkedList.iterator();
            C0025AN c0025an2 = null;
            while (it.hasNext()) {
                c0025an = ((InterfaceC8849Dq1) it.next()).mo1387a(c0025an2 != null ? (Bitmap) c0025an2.m169p() : bitmap, abstractC12141mo1);
                C0025AN.m164h(c0025an2);
                c0025an2 = c0025an.clone();
            }
            if (c0025an != null) {
                C0025AN clone = c0025an.clone();
                c0025an.close();
                return clone;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + linkedList.size()).toString());
        } catch (Throwable th) {
            C0025AN.m164h(null);
            throw th;
        }
    }

    @Override // p000.InterfaceC8849Dq1
    /* renamed from: b */
    public final InterfaceC0993Os mo1388b() {
        LinkedList linkedList = this.f17372a;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC8849Dq1) it.next()).mo1388b());
        }
        return new F21(arrayList);
    }

    @Override // p000.InterfaceC8849Dq1
    public final String getName() {
        return AbstractC8323vk.m35203n("MultiPostProcessor (", AbstractC8207tz.m34802X0(this.f17372a, ",", null, null, null, 62), ")");
    }
}
