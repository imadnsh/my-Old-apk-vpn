package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: f41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10885f41 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f44634f;

    /* renamed from: g */
    public Object f44635g;

    /* renamed from: h */
    public Object f44636h;

    /* renamed from: i */
    public C11048g41 f44637i;

    /* renamed from: j */
    public int f44638j;

    /* renamed from: k */
    public /* synthetic */ Object f44639k;

    /* renamed from: l */
    public final /* synthetic */ Z31 f44640l;

    /* renamed from: m */
    public final /* synthetic */ C11048g41 f44641m;

    /* renamed from: n */
    public final /* synthetic */ P32 f44642n;

    /* renamed from: o */
    public final /* synthetic */ Object f44643o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10885f41(Z31 z31, C11048g41 c11048g41, Function2 function2, Object obj, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44640l = z31;
        this.f44641m = c11048g41;
        this.f44642n = (P32) function2;
        this.f44643o = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10885f41 c10885f41 = new C10885f41(this.f44640l, this.f44641m, this.f44642n, this.f44643o, interfaceC8489yF);
        c10885f41.f44639k = obj;
        return c10885f41;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10885f41) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C11048g41 c11048g41;
        Object obj2;
        C10232b41 c10232b41;
        Mutex mutex;
        ?? r5;
        C11048g41 c11048g412;
        Throwable th;
        C10232b41 c10232b412;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        ?? r1 = this.f44638j;
        try {
            try {
                if (r1 == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    InterfaceC0344FG interfaceC0344FG = ((InterfaceC1218SG) this.f44639k).getCoroutineContext().get(V81.f16067h);
                    AbstractC10379bz0.m10862n(interfaceC0344FG);
                    C10232b41 c10232b413 = new C10232b41(this.f44640l, (ZA0) interfaceC0344FG);
                    c11048g41 = this.f44641m;
                    C11048g41.m29686a(c11048g41, c10232b413);
                    C11537j41 c11537j41 = c11048g41.f45370b;
                    this.f44639k = c10232b413;
                    this.f44634f = c11537j41;
                    P32 p32 = this.f44642n;
                    this.f44635g = p32;
                    Object obj3 = this.f44643o;
                    this.f44636h = obj3;
                    this.f44637i = c11048g41;
                    this.f44638j = 1;
                    if (c11537j41.m31419e(this) != enumC1281TG) {
                        obj2 = obj3;
                        c10232b41 = c10232b413;
                        mutex = c11537j41;
                        r5 = p32;
                    }
                    return enumC1281TG;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c11048g412 = (C11048g41) this.f44635g;
                    mutex = this.f44634f;
                    c10232b412 = (C10232b41) this.f44639k;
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
                        while (!atomicReference.compareAndSet(c10232b412, null)) {
                        }
                        throw th;
                    }
                }
                C11048g41 c11048g413 = this.f44637i;
                obj2 = this.f44636h;
                Function2 function2 = (Function2) this.f44635g;
                Mutex mutex2 = this.f44634f;
                c10232b41 = (C10232b41) this.f44639k;
                AbstractC13426uh0.m34954S(obj);
                c11048g41 = c11048g413;
                mutex = mutex2;
                r5 = function2;
                this.f44639k = c10232b41;
                this.f44634f = mutex;
                this.f44635g = c11048g41;
                this.f44636h = null;
                this.f44637i = null;
                this.f44638j = 2;
                Object invoke = r5.invoke(obj2, this);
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
                while (!atomicReference.compareAndSet(c10232b412, null) && atomicReference.get() == c10232b412) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((C11537j41) r1).m31421g(null);
            throw th4;
        }
    }
}
