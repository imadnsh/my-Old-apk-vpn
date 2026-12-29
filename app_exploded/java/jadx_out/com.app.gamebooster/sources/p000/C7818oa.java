package p000;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: oa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7818oa implements InterfaceC1218SG {

    /* renamed from: a */
    public final View f54060a;

    /* renamed from: b */
    public final O82 f54061b;

    /* renamed from: c */
    public final InterfaceC1218SG f54062c;

    /* renamed from: d */
    public final AtomicReference f54063d = new AtomicReference(null);

    public C7818oa(View view, O82 o82, InterfaceC1218SG interfaceC1218SG) {
        this.f54060a = view;
        this.f54061b = o82;
        this.f54062c = interfaceC1218SG;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m33016a(p000.C10931fN0 r6, p000.AbstractC0017AF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p000.C7618la
            if (r0 == 0) goto L13
            r0 = r7
            la r0 = (p000.C7618la) r0
            int r1 = r0.f51650h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51650h = r1
            goto L18
        L13:
            la r0 = new la
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f51648f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f51650h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2b:
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4e
        L2f:
            p000.AbstractC13426uh0.m34954S(r7)
            e3 r7 = new e3
            r2 = 3
            r7.<init>(r2, r6, r5)
            na r6 = new na
            r2 = 0
            r6.<init>(r5, r2)
            r0.f51650h = r3
            BR1 r3 = new BR1
            java.util.concurrent.atomic.AtomicReference r4 = r5.f54063d
            r3.<init>(r7, r4, r6, r2)
            java.lang.Object r6 = p000.AbstractC1676ZI.m8934m(r3, r0)
            if (r6 != r1) goto L4e
            return
        L4e:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7818oa.m33016a(fN0, AF):void");
    }

    @Override // p000.InterfaceC1218SG
    public final InterfaceC0481HG getCoroutineContext() {
        return this.f54062c.getCoroutineContext();
    }
}
