package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: jX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11604jX1 extends P32 implements Function2 {

    /* renamed from: f */
    public P31 f50075f;

    /* renamed from: g */
    public Function1 f50076g;

    /* renamed from: h */
    public InterfaceC8203tv f50077h;

    /* renamed from: i */
    public WX0 f50078i;

    /* renamed from: j */
    public Object f50079j;

    /* renamed from: k */
    public int f50080k;

    /* renamed from: l */
    public /* synthetic */ Object f50081l;

    /* renamed from: m */
    public final /* synthetic */ InterfaceC13254te0 f50082m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11604jX1(InterfaceC13254te0 interfaceC13254te0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f50082m = interfaceC13254te0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11604jX1 c11604jX1 = new C11604jX1(this.f50082m, interfaceC8489yF);
        c11604jX1.f50081l = obj;
        return c11604jX1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C11604jX1) create((A90) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01a8 A[LOOP:0: B:17:0x00db->B:22:0x01a8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0152 A[EDGE_INSN: B:23:0x0152->B:24:0x0152 BREAK  A[LOOP:0: B:17:0x00db->B:22:0x01a8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0154 A[Catch: all -> 0x0192, TRY_LEAVE, TryCatch #1 {all -> 0x0192, blocks: (B:66:0x0119, B:20:0x0145, B:25:0x0154, B:32:0x016c, B:34:0x0175, B:71:0x0124, B:85:0x0130), top: B:65:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x018d -> B:9:0x018e). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11604jX1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
