package p000;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* renamed from: hx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11352hx0 implements Yg2, InterfaceC10975fg0, InterfaceC12500oy1 {

    /* renamed from: a */
    public final JavaScriptTypedArray f46719a;

    public C11352hx0(JavaScriptTypedArray javaScriptTypedArray) {
        AbstractC10379bz0.m10865q(javaScriptTypedArray, "rawArray");
        this.f46719a = javaScriptTypedArray;
    }

    @Override // p000.Yg2
    /* renamed from: a */
    public final int mo270a() {
        return this.f46719a.mo270a();
    }

    @Override // p000.InterfaceC12500oy1
    /* renamed from: b */
    public final JavaScriptTypedArray mo271b() {
        return this.f46719a;
    }

    @Override // p000.Yg2
    /* renamed from: d */
    public final int mo272d() {
        return this.f46719a.mo272d();
    }

    @Override // p000.InterfaceC10975fg0
    public final Object get(int i) {
        if (i < 0 || i >= getLength()) {
            throw new IndexOutOfBoundsException();
        }
        return Short.valueOf(this.f46719a.read2Byte(i * 2));
    }

    @Override // p000.Yg2
    public final int getLength() {
        return this.f46719a.getLength();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C6732i1(this);
    }

    @Override // p000.Yg2
    public final ByteBuffer toDirectBuffer() {
        return this.f46719a.toDirectBuffer();
    }

    @Override // p000.Yg2
    public final void write(byte[] bArr, int i, int i2) {
        this.f46719a.write(bArr, i, i2);
    }
}
