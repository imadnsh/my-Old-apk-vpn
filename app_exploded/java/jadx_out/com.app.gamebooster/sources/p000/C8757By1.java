package p000;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: By1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8757By1 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f1447f;

    /* renamed from: g */
    public P32 f1448g;

    /* renamed from: h */
    public int f1449h;

    /* renamed from: i */
    public int f1450i;

    /* renamed from: j */
    public /* synthetic */ Object f1451j;

    /* renamed from: k */
    public final /* synthetic */ C9513Py1 f1452k;

    /* renamed from: l */
    public final /* synthetic */ P32 f1453l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C8757By1(C9513Py1 c9513Py1, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f1452k = c9513Py1;
        this.f1453l = (P32) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8757By1 c8757By1 = new C8757By1(this.f1452k, this.f1453l, interfaceC8489yF);
        c8757By1.f1451j = obj;
        return c8757By1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8757By1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C11537j41 c11537j41;
        ?? r4;
        int i;
        Mutex mutex;
        Throwable th;
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f1451j;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i2 = this.f1450i;
        try {
            if (i2 == 0) {
                AbstractC13426uh0.m34954S(obj);
                c11537j41 = this.f1452k.f12082o;
                this.f1451j = interfaceC1218SG;
                this.f1447f = c11537j41;
                P32 p32 = this.f1453l;
                this.f1448g = p32;
                this.f1449h = 0;
                this.f1450i = 1;
                if (c11537j41.m31419e(this) != enumC1281TG) {
                    r4 = p32;
                    i = 0;
                }
                return enumC1281TG;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = this.f1447f;
                try {
                    AbstractC13426uh0.m34954S(obj);
                    ((C11537j41) mutex).m31421g(null);
                    return Ti2.f14964a;
                } catch (Throwable th2) {
                    th = th2;
                    ((C11537j41) mutex).m31421g(null);
                    throw th;
                }
            }
            i = this.f1449h;
            Function2 function2 = (Function2) this.f1448g;
            ?? r6 = this.f1447f;
            AbstractC13426uh0.m34954S(obj);
            c11537j41 = r6;
            r4 = function2;
            this.f1451j = null;
            this.f1447f = c11537j41;
            this.f1448g = null;
            this.f1449h = i;
            this.f1450i = 2;
            if (r4.invoke(interfaceC1218SG, this) != enumC1281TG) {
                mutex = c11537j41;
                ((C11537j41) mutex).m31421g(null);
                return Ti2.f14964a;
            }
            return enumC1281TG;
        } catch (Throwable th3) {
            mutex = c11537j41;
            th = th3;
            ((C11537j41) mutex).m31421g(null);
            throw th;
        }
    }
}
