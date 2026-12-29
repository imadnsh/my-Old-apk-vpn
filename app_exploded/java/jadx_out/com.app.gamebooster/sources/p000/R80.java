package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class R80 extends S80 {

    /* renamed from: d */
    public final InterfaceC10213ay0[] f12911d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public R80(int r5, p000.InterfaceC10213ay0[] r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L35
            int r0 = r6.length
            r1 = 1
            int r0 = r0 - r1
            if (r0 != 0) goto L8
            goto L12
        L8:
            r2 = 31
        La:
            if (r2 < 0) goto L1d
            int r3 = r1 << r2
            r3 = r3 & r0
            if (r3 == 0) goto L1a
            int r1 = r1 + r2
        L12:
            r0 = 0
            r2 = 0
            r4.<init>(r5, r1, r0, r2)
            r4.f12911d = r6
            return
        L1a:
            int r2 = r2 + (-1)
            goto La
        L1d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Empty enum: "
            r0.<init>(r1)
            java.lang.Class r6 = r6.getClass()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        L35:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.R80.<init>(int, ay0[]):void");
    }

    @Override // p000.S80
    /* renamed from: d */
    public final Object mo5911d(int i) {
        int i2 = (1 << this.f13697c) - 1;
        int i3 = this.f13696b;
        int i4 = (i & (i2 << i3)) >> i3;
        for (InterfaceC10213ay0 interfaceC10213ay0 : this.f12911d) {
            if (interfaceC10213ay0.getNumber() == i4) {
                return interfaceC10213ay0;
            }
        }
        return null;
    }
}
