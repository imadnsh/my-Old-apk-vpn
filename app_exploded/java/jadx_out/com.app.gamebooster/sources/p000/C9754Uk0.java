package p000;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: Uk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9754Uk0 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f15687f;

    /* renamed from: g */
    public C9430Ok0 f15688g;

    /* renamed from: h */
    public TE1 f15689h;

    /* renamed from: i */
    public YE1 f15690i;

    /* renamed from: j */
    public TE1 f15691j;

    /* renamed from: k */
    public int f15692k;

    /* renamed from: l */
    public final /* synthetic */ C9430Ok0 f15693l;

    /* renamed from: m */
    public final /* synthetic */ TE1 f15694m;

    /* renamed from: n */
    public final /* synthetic */ YE1 f15695n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9754Uk0(C9430Ok0 c9430Ok0, TE1 te1, YE1 ye1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15693l = c9430Ok0;
        this.f15694m = te1;
        this.f15695n = ye1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9754Uk0(this.f15693l, this.f15694m, this.f15695n, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9754Uk0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #2 {all -> 0x001e, blocks: (B:7:0x0019, B:8:0x00bc, B:10:0x00c8), top: B:6:0x0019 }] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9754Uk0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
