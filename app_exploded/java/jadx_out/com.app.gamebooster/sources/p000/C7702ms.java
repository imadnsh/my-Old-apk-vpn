package p000;

/* renamed from: ms */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7702ms extends C8065rs {

    /* renamed from: e */
    public final int f52797e;

    /* renamed from: f */
    public final int f52798f;

    public C7702ms(byte[] bArr, int i, int i2) {
        super(bArr);
        AbstractC8264us.m34998d(i, i + i2, bArr.length);
        this.f52797e = i;
        this.f52798f = i2;
    }

    @Override // p000.C8065rs, p000.AbstractC8264us
    /* renamed from: b */
    public final byte mo32544b(int i) {
        int i2 = this.f52798f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f56494d[this.f52797e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC9327Mm1.m4805l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(GD0.m2524f(i, "Index > length: ", i2, ", "));
    }

    @Override // p000.C8065rs, p000.AbstractC8264us
    /* renamed from: k */
    public final void mo32545k(int i, byte[] bArr) {
        System.arraycopy(this.f56494d, this.f52797e, bArr, 0, i);
    }

    @Override // p000.C8065rs, p000.AbstractC8264us
    /* renamed from: l */
    public final byte mo32546l(int i) {
        return this.f56494d[this.f52797e + i];
    }

    @Override // p000.C8065rs, p000.AbstractC8264us
    public final int size() {
        return this.f52798f;
    }

    @Override // p000.C8065rs
    /* renamed from: v */
    public final int mo32547v() {
        return this.f52797e;
    }
}
