package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: U6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1335U6 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ ArrayList f15191i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC12584pX0 f15192j;

    /* renamed from: k */
    public final /* synthetic */ float f15193k;

    /* renamed from: l */
    public final /* synthetic */ int f15194l;

    /* renamed from: m */
    public final /* synthetic */ ArrayList f15195m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335U6(ArrayList arrayList, InterfaceC12584pX0 interfaceC12584pX0, float f, int i, ArrayList arrayList2) {
        super(1);
        this.f15191i = arrayList;
        this.f15192j = interfaceC12584pX0;
        this.f15193k = f;
        this.f15194l = i;
        this.f15195m = arrayList2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC12584pX0 interfaceC12584pX0;
        AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
        ArrayList arrayList = this.f15191i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) arrayList.get(i);
            int size2 = list.size();
            int[] iArr = new int[size2];
            int i2 = 0;
            while (true) {
                interfaceC12584pX0 = this.f15192j;
                if (i2 >= size2) {
                    break;
                }
                iArr[i2] = ((AbstractC10837eo1) list.get(i2)).f44409a + (i2 < Uv2.m7475H(list) ? interfaceC12584pX0.mo1649G(this.f15193k) : 0);
                i2++;
            }
            U81 u81 = AbstractC0785Lh.f8812b;
            int[] iArr2 = new int[size2];
            for (int i3 = 0; i3 < size2; i3++) {
                iArr2[i3] = 0;
            }
            u81.mo3275e(interfaceC12584pX0, this.f15194l, iArr, interfaceC12584pX0.getLayoutDirection(), iArr2);
            int size3 = list.size();
            for (int i4 = 0; i4 < size3; i4++) {
                abstractC10674do1.m28918k((AbstractC10837eo1) list.get(i4), iArr2[i4], ((Number) this.f15195m.get(i)).intValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
        return Ti2.f14964a;
    }
}
