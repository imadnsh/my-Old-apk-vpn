package p000;

/* renamed from: ns */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7768ns extends C8129ss {

    /* renamed from: e */
    public final int f53586e;

    /* renamed from: f */
    public final int f53587f;

    public C7768ns(byte[] bArr, int i, int i2) {
        super(bArr);
        C8129ss.m34446b(i, i + i2, bArr.length);
        this.f53586e = i;
        this.f53587f = i2;
    }

    @Override // p000.C8129ss
    /* renamed from: a */
    public final byte mo32836a(int i) {
        int i2 = this.f53587f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f57283b[this.f53586e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC9327Mm1.m4805l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(GD0.m2524f(i, "Index > length: ", i2, ", "));
    }

    @Override // p000.C8129ss
    /* renamed from: f */
    public final void mo32837f(int i, byte[] bArr) {
        System.arraycopy(this.f57283b, this.f53586e, bArr, 0, i);
    }

    @Override // p000.C8129ss
    /* renamed from: j */
    public final int mo32838j() {
        return this.f53586e;
    }

    @Override // p000.C8129ss
    /* renamed from: k */
    public final byte mo32839k(int i) {
        return this.f57283b[this.f53586e + i];
    }

    @Override // p000.C8129ss
    public final int size() {
        return this.f53587f;
    }
}
