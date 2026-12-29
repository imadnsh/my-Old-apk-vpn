package p000;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ei2 implements Yg2, InterfaceC10975fg0, InterfaceC12500oy1 {

    /* renamed from: a */
    public final JavaScriptTypedArray f3605a;

    public Ei2(JavaScriptTypedArray javaScriptTypedArray) {
        AbstractC10379bz0.m10865q(javaScriptTypedArray, "rawArray");
        this.f3605a = javaScriptTypedArray;
    }

    @Override // p000.Yg2
    /* renamed from: a */
    public final int mo270a() {
        return this.f3605a.mo270a();
    }

    @Override // p000.InterfaceC12500oy1
    /* renamed from: b */
    public final JavaScriptTypedArray mo271b() {
        return this.f3605a;
    }

    @Override // p000.Yg2
    /* renamed from: d */
    public final int mo272d() {
        return this.f3605a.mo272d();
    }

    @Override // p000.InterfaceC10975fg0
    public final Object get(int i) {
        if (i >= 0) {
            JavaScriptTypedArray javaScriptTypedArray = this.f3605a;
            if (i < javaScriptTypedArray.getLength()) {
                return new C13591vh2(javaScriptTypedArray.readByte(i));
            }
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // p000.Yg2
    public final int getLength() {
        return this.f3605a.getLength();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C6732i1(this);
    }

    @Override // p000.Yg2
    public final ByteBuffer toDirectBuffer() {
        return this.f3605a.toDirectBuffer();
    }

    @Override // p000.Yg2
    public final void write(byte[] bArr, int i, int i2) {
        this.f3605a.write(bArr, i, i2);
    }
}
