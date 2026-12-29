package p000;

import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* renamed from: eT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10780eT0 {

    /* renamed from: a */
    public final C9280Lq0 f44103a;

    /* renamed from: b */
    public final Rk2 f44104b;

    /* renamed from: c */
    public final InterfaceC9976Yn0 f44105c;

    /* renamed from: d */
    public final C7791oD f44106d;

    /* renamed from: e */
    public final Object f44107e;

    /* renamed from: eT0$a */
    public static final class C6499a {

        /* renamed from: a */
        public final String f44108a;

        /* renamed from: b */
        public final String f44109b;

        /* renamed from: c */
        public final String f44110c;

        /* renamed from: d */
        public final String f44111d;

        public C6499a(String str, String str2, String str3, String str4) {
            AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
            AbstractC10379bz0.m10865q(str2, "newIdentityOneSignalId");
            AbstractC10379bz0.m10865q(str3, "externalId");
            this.f44108a = str;
            this.f44109b = str2;
            this.f44110c = str3;
            this.f44111d = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6499a)) {
                return false;
            }
            C6499a c6499a = (C6499a) obj;
            return AbstractC10379bz0.m10859k(this.f44108a, c6499a.f44108a) && AbstractC10379bz0.m10859k(this.f44109b, c6499a.f44109b) && AbstractC10379bz0.m10859k(this.f44110c, c6499a.f44110c) && AbstractC10379bz0.m10859k(this.f44111d, c6499a.f44111d);
        }

        public final int hashCode() {
            int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f44108a.hashCode() * 31, 31, this.f44109b), 31, this.f44110c);
            String str = this.f44111d;
            return m34585c + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LoginEnqueueContext(appId=");
            sb.append(this.f44108a);
            sb.append(", newIdentityOneSignalId=");
            sb.append(this.f44109b);
            sb.append(", externalId=");
            sb.append(this.f44110c);
            sb.append(", existingOneSignalId=");
            return GD0.m2531m(sb, this.f44111d, ')');
        }
    }

    public C10780eT0(C9280Lq0 c9280Lq0, Rk2 rk2, InterfaceC9976Yn0 interfaceC9976Yn0, C7791oD c7791oD, QD0 qd0, Object obj) {
        AbstractC10379bz0.m10865q(c9280Lq0, "identityModelStore");
        AbstractC10379bz0.m10865q(rk2, "userSwitcher");
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "operationRepo");
        AbstractC10379bz0.m10865q(c7791oD, "configModel");
        AbstractC10379bz0.m10865q(qd0, "jwtTokenStore");
        AbstractC10379bz0.m10865q(obj, "lock");
        this.f44103a = c9280Lq0;
        this.f44104b = rk2;
        this.f44105c = interfaceC9976Yn0;
        this.f44106d = c7791oD;
        this.f44107e = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m29114a(p000.C10780eT0.C6499a r11, p000.AbstractC0017AF r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof p000.C10943fT0
            if (r0 == 0) goto L13
            r0 = r12
            fT0 r0 = (p000.C10943fT0) r0
            int r1 = r0.f44988h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44988h = r1
            goto L18
        L13:
            fT0 r0 = new fT0
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f44986f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f44988h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            p000.AbstractC13426uh0.m34954S(r12)
            goto L9b
        L28:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L30:
            p000.AbstractC13426uh0.m34954S(r12)
            oT0 r6 = new oT0
            java.lang.String r12 = r11.f44108a
            java.lang.String r2 = r11.f44109b
            java.lang.String r5 = r11.f44110c
            java.lang.String r11 = r11.f44111d
            r6.<init>(r12, r2, r5, r11)
            r0.f44988h = r4
            Yn0 r11 = r10.f44105c
            r5 = r11
            Vf1 r5 = (p000.C9799Vf1) r5
            boolean r11 = r5.m7718j(r6)
            if (r11 == 0) goto L51
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
        L4f:
            r12 = r11
            goto L98
        L51:
            fS0 r11 = p000.EnumC10941fS0.DEBUG
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "OperationRepo.enqueueAndWait(operation: "
            r12.<init>(r2)
            r12.append(r6)
            java.lang.String r2 = ", force: false)"
            r12.append(r2)
            java.lang.String r12 = r12.toString()
            p000.PS0.m5637d(r11, r12)
            java.util.UUID r11 = java.util.UUID.randomUUID()
            java.lang.String r11 = r11.toString()
            java.lang.String r12 = "toString(...)"
            p000.AbstractC10379bz0.m10864p(r11, r12)
            r6.m5843z(r11)
            Uq2 r7 = new Uq2
            r7.<init>()
            v42 r11 = r5.f16399f
            java.lang.Object r11 = r11.getValue()
            SG r11 = (p000.InterfaceC1218SG) r11
            ag1 r4 = new ag1
            r9 = 0
            r8 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            r12 = 3
            p000.AbstractC13263th0.m34687G(r11, r3, r3, r4, r12)
            jr r11 = r7.f15767a
            java.lang.Object r11 = r11.mo129d(r0)
            goto L4f
        L98:
            if (r12 != r1) goto L9b
            return r1
        L9b:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r11 = r12.booleanValue()
            if (r11 != 0) goto La8
            java.lang.String r11 = "Could not login user"
            p000.PS0.m5640g(r11, r3)
        La8:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10780eT0.m29114a(eT0$a, AF):java.lang.Object");
    }
}
