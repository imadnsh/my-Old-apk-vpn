package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W90 implements InterfaceC13999y90 {

    /* renamed from: a */
    public final /* synthetic */ int f16766a;

    /* renamed from: b */
    public final /* synthetic */ Object f16767b;

    /* renamed from: c */
    public final /* synthetic */ Object f16768c;

    public /* synthetic */ W90(InterfaceC13999y90 interfaceC13999y90, Function2 function2, int i) {
        this.f16766a = i;
        this.f16767b = interfaceC13999y90;
        this.f16768c = function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v5, types: [Ie0, P32] */
    @Override // p000.InterfaceC13999y90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(p000.A90 r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            int r0 = r6.f16766a
            switch(r0) {
                case 0: goto L53;
                case 1: goto L39;
                case 2: goto L21;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r6.f16767b
            y90[] r0 = (p000.InterfaceC13999y90[]) r0
            LH r1 = p000.C0757LH.f8589u
            sa0 r2 = new sa0
            java.lang.Object r3 = r6.f16768c
            P32 r3 = (p000.P32) r3
            r4 = 0
            r2.<init>(r4, r3)
            java.lang.Object r7 = p000.AbstractC1609YI.m8523e(r8, r7, r1, r2, r0)
            TG r8 = p000.EnumC1281TG.f14601a
            if (r7 != r8) goto L1e
            goto L20
        L1e:
            Ti2 r7 = p000.Ti2.f14964a
        L20:
            return r7
        L21:
            java.lang.Object r0 = r6.f16767b
            y90 r0 = (p000.InterfaceC13999y90) r0
            Q90 r1 = new Q90
            java.lang.Object r2 = r6.f16768c
            r3 = 5
            r1.<init>(r7, r2, r3)
            java.lang.Object r7 = r0.collect(r1, r8)
            TG r8 = p000.EnumC1281TG.f14601a
            if (r7 != r8) goto L36
            goto L38
        L36:
            Ti2 r7 = p000.Ti2.f14964a
        L38:
            return r7
        L39:
            java.lang.Object r0 = r6.f16767b
            W90 r0 = (p000.W90) r0
            Q90 r1 = new Q90
            java.lang.Object r2 = r6.f16768c
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r3 = 3
            r1.<init>(r7, r2, r3)
            java.lang.Object r7 = r0.collect(r1, r8)
            TG r8 = p000.EnumC1281TG.f14601a
            if (r7 != r8) goto L50
            goto L52
        L50:
            Ti2 r7 = p000.Ti2.f14964a
        L52:
            return r7
        L53:
            boolean r0 = r8 instanceof p000.V90
            if (r0 == 0) goto L66
            r0 = r8
            V90 r0 = (p000.V90) r0
            int r1 = r0.f16079g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L66
            int r1 = r1 - r2
            r0.f16079g = r1
            goto L6b
        L66:
            V90 r0 = new V90
            r0.<init>(r6, r8)
        L6b:
            java.lang.Object r8 = r0.f16078f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f16079g
            r3 = 1
            if (r2 == 0) goto L86
            if (r2 != r3) goto L7e
            Q90 r7 = r0.f16081i
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L7c
            goto Laf
        L7c:
            r8 = move-exception
            goto La4
        L7e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L86:
            p000.AbstractC13426uh0.m34954S(r8)
            java.lang.Object r8 = r6.f16767b
            J90 r8 = (p000.J90) r8
            Q90 r2 = new Q90
            java.lang.Object r4 = r6.f16768c
            aK r4 = (p000.C1744aK) r4
            r5 = 1
            r2.<init>(r5, r4, r7)
            r0.f16081i = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> La2
            r0.f16079g = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> La2
            java.lang.Object r7 = r8.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> La2
            if (r7 != r1) goto Laf
            goto Lb1
        La2:
            r8 = move-exception
            r7 = r2
        La4:
            java.lang.Object r1 = r8.f51163a
            if (r1 != r7) goto Lb2
            HG r7 = r0.getContext()
            p000.AbstractC13426uh0.m34977v(r7)
        Laf:
            Ti2 r1 = p000.Ti2.f14964a
        Lb1:
            return r1
        Lb2:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.W90.collect(A90, yF):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public W90(InterfaceC13999y90[] interfaceC13999y90Arr, InterfaceC9094Ie0 interfaceC9094Ie0) {
        this.f16766a = 3;
        this.f16767b = interfaceC13999y90Arr;
        this.f16768c = (P32) interfaceC9094Ie0;
    }
}
