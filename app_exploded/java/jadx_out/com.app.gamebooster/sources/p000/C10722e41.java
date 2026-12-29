package p000;

import androidx.compose.animation.core.MutationInterruptedException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: e41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10722e41 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f43800f;

    /* renamed from: g */
    public Object f43801g;

    /* renamed from: h */
    public C11211h41 f43802h;

    /* renamed from: i */
    public int f43803i;

    /* renamed from: j */
    public /* synthetic */ Object f43804j;

    /* renamed from: k */
    public final /* synthetic */ C11211h41 f43805k;

    /* renamed from: l */
    public final /* synthetic */ P32 f43806l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10722e41(C11211h41 c11211h41, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        EnumC10069a41 enumC10069a41 = EnumC10069a41.f19800a;
        this.f43805k = c11211h41;
        this.f43806l = (P32) function1;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [P32, kotlin.jvm.functions.Function1] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        EnumC10069a41 enumC10069a41 = EnumC10069a41.f19800a;
        C10722e41 c10722e41 = new C10722e41(this.f43805k, this.f43806l, interfaceC8489yF);
        c10722e41.f43804j = obj;
        return c10722e41;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10722e41) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v6, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C11211h41 c11211h41;
        ?? r3;
        C10395c41 c10395c41;
        C11537j41 c11537j41;
        Mutex mutex;
        C11211h41 c11211h412;
        Throwable th;
        C10395c41 c10395c412;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        ?? r1 = this.f43803i;
        try {
            try {
                if (r1 == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f43804j;
                    EnumC10069a41 enumC10069a41 = EnumC10069a41.f19800a;
                    InterfaceC0344FG interfaceC0344FG = interfaceC1218SG.getCoroutineContext().get(V81.f16067h);
                    AbstractC10379bz0.m10862n(interfaceC0344FG);
                    C10395c41 c10395c413 = new C10395c41((ZA0) interfaceC0344FG);
                    c11211h41 = this.f43805k;
                    AtomicReference atomicReference3 = c11211h41.f46033a;
                    while (true) {
                        C10395c41 c10395c414 = (C10395c41) atomicReference3.get();
                        if (c10395c414 != null) {
                            EnumC10069a41 enumC10069a412 = EnumC10069a41.f19800a;
                            if (enumC10069a412.compareTo(enumC10069a412) < 0) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        while (!atomicReference3.compareAndSet(c10395c414, c10395c413)) {
                            if (atomicReference3.get() != c10395c414) {
                                break;
                            }
                        }
                        if (c10395c414 != null) {
                            c10395c414.f22248a.mo8854c(new MutationInterruptedException());
                        }
                        C11537j41 c11537j412 = c11211h41.f46034b;
                        this.f43804j = c10395c413;
                        this.f43800f = c11537j412;
                        P32 p32 = this.f43806l;
                        this.f43801g = p32;
                        this.f43802h = c11211h41;
                        this.f43803i = 1;
                        if (c11537j412.m31419e(this) != enumC1281TG) {
                            r3 = p32;
                            c10395c41 = c10395c413;
                            c11537j41 = c11537j412;
                        }
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c11211h412 = (C11211h41) this.f43801g;
                        mutex = this.f43800f;
                        c10395c412 = (C10395c41) this.f43804j;
                        try {
                            AbstractC13426uh0.m34954S(obj);
                            atomicReference2 = c11211h412.f46033a;
                            while (!atomicReference2.compareAndSet(c10395c412, null) && atomicReference2.get() == c10395c412) {
                            }
                            ((C11537j41) mutex).m31421g(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c11211h412.f46033a;
                            while (!atomicReference.compareAndSet(c10395c412, null)) {
                            }
                            throw th;
                        }
                    }
                    C11211h41 c11211h413 = this.f43802h;
                    Function1 function1 = (Function1) this.f43801g;
                    ?? r5 = this.f43800f;
                    c10395c41 = (C10395c41) this.f43804j;
                    AbstractC13426uh0.m34954S(obj);
                    c11211h41 = c11211h413;
                    r3 = function1;
                    c11537j41 = r5;
                }
                this.f43804j = c10395c41;
                this.f43800f = mutex;
                this.f43801g = c11211h41;
                this.f43802h = null;
                this.f43803i = 2;
                Object invoke = r3.invoke(this);
                if (invoke != enumC1281TG) {
                    c11211h412 = c11211h41;
                    obj = invoke;
                    c10395c412 = c10395c41;
                    atomicReference2 = c11211h412.f46033a;
                    while (!atomicReference2.compareAndSet(c10395c412, null)) {
                    }
                    ((C11537j41) mutex).m31421g(null);
                    return obj;
                }
                return enumC1281TG;
            } catch (Throwable th3) {
                c11211h412 = c11211h41;
                th = th3;
                c10395c412 = c10395c41;
                atomicReference = c11211h412.f46033a;
                while (!atomicReference.compareAndSet(c10395c412, null) && atomicReference.get() == c10395c412) {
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
