package p000;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: ah0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10162ah0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f20239f;

    /* renamed from: g */
    public /* synthetic */ Object f20240g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC10488ch0 f20241h;

    /* renamed from: i */
    public final /* synthetic */ Context f20242i;

    /* renamed from: j */
    public final /* synthetic */ int[] f20243j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10162ah0(AbstractC10488ch0 abstractC10488ch0, Context context, int[] iArr, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f20241h = abstractC10488ch0;
        this.f20242i = context;
        this.f20243j = iArr;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10162ah0 c10162ah0 = new C10162ah0(this.f20241h, this.f20242i, this.f20243j, interfaceC8489yF);
        c10162ah0.f20240g = obj;
        return c10162ah0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10162ah0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f20239f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f20240g;
            AbstractC10488ch0 abstractC10488ch0 = this.f20241h;
            Context context = this.f20242i;
            AbstractC10488ch0.m11122a(abstractC10488ch0, interfaceC1218SG, context);
            int[] iArr = this.f20243j;
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i2 : iArr) {
                arrayList.add(AbstractC13263th0.m34710c(interfaceC1218SG, new C10016Zg0(abstractC10488ch0, context, i2, null)));
            }
            this.f20239f = 1;
            if ((arrayList.isEmpty() ? C12994s00.f56619a : new C7758nl((InterfaceC8235uQ[]) arrayList.toArray(new InterfaceC8235uQ[0])).m32808a(this)) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
