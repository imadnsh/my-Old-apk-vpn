package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: h9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6675h9 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f46127i;

    /* renamed from: j */
    public final /* synthetic */ ArrayList f46128j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6675h9(int i, ArrayList arrayList) {
        super(1);
        this.f46127i = i;
        this.f46128j = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f46127i) {
            case 0:
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                ArrayList arrayList = this.f46128j;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    AbstractC10674do1.m28913q(abstractC10674do1, (AbstractC10837eo1) arrayList.get(i), 0, 0);
                }
                break;
            case 1:
                AbstractC10674do1 abstractC10674do12 = (AbstractC10674do1) obj;
                ArrayList arrayList2 = this.f46128j;
                int m7475H = Uv2.m7475H(arrayList2);
                if (m7475H >= 0) {
                    int i2 = 0;
                    while (true) {
                        AbstractC10674do1.m28913q(abstractC10674do12, (AbstractC10837eo1) arrayList2.get(i2), 0, 0);
                        if (i2 != m7475H) {
                            i2++;
                        }
                    }
                }
                break;
            case 2:
                AbstractC10674do1 abstractC10674do13 = (AbstractC10674do1) obj;
                ArrayList arrayList3 = this.f46128j;
                int size2 = arrayList3.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    abstractC10674do13.m28918k((AbstractC10837eo1) arrayList3.get(i3), 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                break;
            default:
                AbstractC10674do1 abstractC10674do14 = (AbstractC10674do1) obj;
                ArrayList arrayList4 = this.f46128j;
                int size3 = arrayList4.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    AbstractC10674do1.m28914t(abstractC10674do14, (AbstractC10837eo1) arrayList4.get(i4), 0, 0);
                }
                break;
        }
        return Ti2.f14964a;
    }
}
