package p000;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: gd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11130gd1 extends P32 implements Function2 {

    /* renamed from: f */
    public Iterator f45707f;

    /* renamed from: g */
    public C11430iS0 f45708g;

    /* renamed from: h */
    public int f45709h;

    /* renamed from: i */
    public final /* synthetic */ List f45710i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC11322hn0 f45711j;

    /* renamed from: k */
    public final /* synthetic */ C10641dd1 f45712k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11130gd1(List<C11430iS0> list, InterfaceC11322hn0 interfaceC11322hn0, C10641dd1 c10641dd1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45710i = list;
        this.f45711j = interfaceC11322hn0;
        this.f45712k = c10641dd1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11130gd1(this.f45710i, this.f45711j, this.f45712k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11130gd1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0043 -> B:7:0x0027). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        C11430iS0 c11430iS0;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45709h;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            it = this.f45710i.iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c11430iS0 = this.f45708g;
            it = this.f45707f;
            try {
                AbstractC13426uh0.m34954S(obj);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                String str = "failed to emit " + c11430iS0.f47116b + ": " + e2.getMessage();
                int i2 = C10641dd1.f43481j;
                this.f45712k.m28844d(str);
            }
        }
        while (it.hasNext()) {
            c11430iS0 = (C11430iS0) it.next();
            InterfaceC11322hn0 interfaceC11322hn0 = this.f45711j;
            this.f45707f = it;
            this.f45708g = c11430iS0;
            this.f45709h = 1;
            if (interfaceC11322hn0.mo30126a(c11430iS0, this) == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return Ti2.f14964a;
    }
}
