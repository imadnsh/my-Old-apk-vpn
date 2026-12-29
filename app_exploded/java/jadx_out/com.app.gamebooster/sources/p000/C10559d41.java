package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: d41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10559d41 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f43053f;

    /* renamed from: g */
    public Object f43054g;

    /* renamed from: h */
    public C11048g41 f43055h;

    /* renamed from: i */
    public int f43056i;

    /* renamed from: j */
    public /* synthetic */ Object f43057j;

    /* renamed from: k */
    public final /* synthetic */ Z31 f43058k;

    /* renamed from: l */
    public final /* synthetic */ C11048g41 f43059l;

    /* renamed from: m */
    public final /* synthetic */ P32 f43060m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10559d41(Z31 z31, C11048g41 c11048g41, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f43058k = z31;
        this.f43059l = c11048g41;
        this.f43060m = (P32) function1;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [P32, kotlin.jvm.functions.Function1] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10559d41 c10559d41 = new C10559d41(this.f43058k, this.f43059l, this.f43060m, interfaceC8489yF);
        c10559d41.f43057j = obj;
        return c10559d41;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10559d41) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C11048g41 c11048g41;
        ?? r3;
        C10232b41 c10232b41;
        C11537j41 c11537j41;
        Mutex mutex;
        C11048g41 c11048g412;
        Throwable th;
        C10232b41 c10232b412;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        ?? r1 = this.f43056i;
        try {
            try {
                if (r1 == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    InterfaceC0344FG interfaceC0344FG = ((InterfaceC1218SG) this.f43057j).getCoroutineContext().get(V81.f16067h);
                    AbstractC10379bz0.m10862n(interfaceC0344FG);
                    C10232b41 c10232b413 = new C10232b41(this.f43058k, (ZA0) interfaceC0344FG);
                    c11048g41 = this.f43059l;
                    C11048g41.m29686a(c11048g41, c10232b413);
                    C11537j41 c11537j412 = c11048g41.f45370b;
                    this.f43057j = c10232b413;
                    this.f43053f = c11537j412;
                    P32 p32 = this.f43060m;
                    this.f43054g = p32;
                    this.f43055h = c11048g41;
                    this.f43056i = 1;
                    if (c11537j412.m31419e(this) != enumC1281TG) {
                        r3 = p32;
                        c10232b41 = c10232b413;
                        c11537j41 = c11537j412;
                    }
                    return enumC1281TG;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c11048g412 = (C11048g41) this.f43054g;
                    mutex = this.f43053f;
                    c10232b412 = (C10232b41) this.f43057j;
                    try {
                        AbstractC13426uh0.m34954S(obj);
                        atomicReference2 = c11048g412.f45369a;
                        while (!atomicReference2.compareAndSet(c10232b412, null) && atomicReference2.get() == c10232b412) {
                        }
                        ((C11537j41) mutex).m31421g(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = c11048g412.f45369a;
                        while (!atomicReference.compareAndSet(c10232b412, null) && atomicReference.get() == c10232b412) {
                        }
                        throw th;
                    }
                }
                C11048g41 c11048g413 = this.f43055h;
                Function1 function1 = (Function1) this.f43054g;
                ?? r5 = this.f43053f;
                c10232b41 = (C10232b41) this.f43057j;
                AbstractC13426uh0.m34954S(obj);
                c11048g41 = c11048g413;
                r3 = function1;
                c11537j41 = r5;
                this.f43057j = c10232b41;
                this.f43053f = mutex;
                this.f43054g = c11048g41;
                this.f43055h = null;
                this.f43056i = 2;
                Object invoke = r3.invoke(this);
                if (invoke != enumC1281TG) {
                    c11048g412 = c11048g41;
                    obj = invoke;
                    c10232b412 = c10232b41;
                    atomicReference2 = c11048g412.f45369a;
                    while (!atomicReference2.compareAndSet(c10232b412, null)) {
                    }
                    ((C11537j41) mutex).m31421g(null);
                    return obj;
                }
                return enumC1281TG;
            } catch (Throwable th3) {
                c11048g412 = c11048g41;
                th = th3;
                c10232b412 = c10232b41;
                atomicReference = c11048g412.f45369a;
                while (!atomicReference.compareAndSet(c10232b412, null)) {
                }
                throw th;
            }
            mutex = c11537j41;
        } catch (Throwable th4) {
            ((C11537j41) r1).m31421g(null);
            throw th4;
        }
    }
}
