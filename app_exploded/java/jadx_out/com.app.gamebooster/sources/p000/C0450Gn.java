package p000;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* renamed from: Gn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0450Gn implements Yg2, InterfaceC10975fg0, InterfaceC12500oy1 {

    /* renamed from: a */
    public final JavaScriptTypedArray f5238a;

    public C0450Gn(JavaScriptTypedArray javaScriptTypedArray) {
        AbstractC10379bz0.m10865q(javaScriptTypedArray, "rawArray");
        this.f5238a = javaScriptTypedArray;
    }

    @Override // p000.Yg2
    /* renamed from: a */
    public final int mo270a() {
        return this.f5238a.mo270a();
    }

    @Override // p000.InterfaceC12500oy1
    /* renamed from: b */
    public final JavaScriptTypedArray mo271b() {
        return this.f5238a;
    }

    @Override // p000.Yg2
    /* renamed from: d */
    public final int mo272d() {
        return this.f5238a.mo272d();
    }

    @Override // p000.InterfaceC10975fg0
    public final Object get(int i) {
        if (i < 0 || i >= getLength()) {
            throw new IndexOutOfBoundsException();
        }
        return Long.valueOf(this.f5238a.read8Byte(i * 8));
    }

    @Override // p000.Yg2
    public final int getLength() {
        return this.f5238a.getLength();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C6732i1(this);
    }

    @Override // p000.Yg2
    public final ByteBuffer toDirectBuffer() {
        return this.f5238a.toDirectBuffer();
    }

    @Override // p000.Yg2
    public final void write(byte[] bArr, int i, int i2) {
        this.f5238a.write(bArr, i, i2);
    }
}
