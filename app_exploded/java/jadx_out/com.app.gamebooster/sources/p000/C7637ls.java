package p000;

/* renamed from: ls */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7637ls extends C7985qs {

    /* renamed from: e */
    public final int f51911e;

    /* renamed from: f */
    public final int f51912f;

    public C7637ls(byte[] bArr, int i, int i2) {
        super(bArr);
        C7985qs.m33702b(i, i + i2, bArr.length);
        this.f51911e = i;
        this.f51912f = i2;
    }

    @Override // p000.C7985qs
    /* renamed from: a */
    public final byte mo32333a(int i) {
        int i2 = this.f51912f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f55826b[this.f51911e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC9327Mm1.m4805l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(GD0.m2524f(i, "Index > length: ", i2, ", "));
    }

    @Override // p000.C7985qs
    /* renamed from: f */
    public final int mo32334f() {
        return this.f51911e;
    }

    @Override // p000.C7985qs
    /* renamed from: j */
    public final byte mo32335j(int i) {
        return this.f55826b[this.f51911e + i];
    }

    @Override // p000.C7985qs
    public final int size() {
        return this.f51912f;
    }
}
