package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: zd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8582zd implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f61911a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f61912b;

    public /* synthetic */ C8582zd(int i, ArrayList arrayList) {
        this.f61911a = i;
        this.f61912b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f61911a) {
            case 0:
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                ArrayList arrayList = this.f61912b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    AbstractC10674do1.m28913q(abstractC10674do1, (AbstractC10837eo1) arrayList.get(i), 0, 0);
                }
                break;
            case 1:
                AbstractC10674do1 abstractC10674do12 = (AbstractC10674do1) obj;
                ArrayList arrayList2 = this.f61912b;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    C12747qX0 c12747qX0 = (C12747qX0) arrayList2.get(i2);
                    List list = c12747qX0.f55635b;
                    boolean z = c12747qX0.f55640g;
                    if (c12747qX0.f55644k == Integer.MIN_VALUE) {
                        AbstractC13634vw0.m35244a("position() should be called first");
                    }
                    int size3 = list.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) list.get(i3);
                        int i4 = i2;
                        long m36234c = C14125yx0.m36234c((r12[r13 + 1] & 4294967295L) | (c12747qX0.f55642i[i3 * 2] << 32), c12747qX0.f55636c);
                        if (z) {
                            AbstractC10674do1.m28917x(abstractC10674do12, abstractC10837eo1, m36234c);
                        } else {
                            AbstractC10674do1.m28915v(abstractC10674do12, abstractC10837eo1, m36234c);
                        }
                        i3++;
                        i2 = i4;
                    }
                    i2++;
                }
                break;
            default:
                AbstractC10674do1 abstractC10674do13 = (AbstractC10674do1) obj;
                ArrayList arrayList3 = this.f61912b;
                int size4 = arrayList3.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    abstractC10674do13.m28918k((AbstractC10837eo1) arrayList3.get(i5), 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                break;
        }
        return Ti2.f14964a;
    }
}
