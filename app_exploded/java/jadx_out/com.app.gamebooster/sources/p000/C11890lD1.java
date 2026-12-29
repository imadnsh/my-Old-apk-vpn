package p000;

import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.util.Iterator;

/* renamed from: lD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11890lD1 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public int f51414a;

    /* renamed from: b */
    public final int f51415b;

    /* renamed from: c */
    public final /* synthetic */ ReadableMapBuffer f51416c;

    public C11890lD1(ReadableMapBuffer readableMapBuffer) {
        this.f51416c = readableMapBuffer;
        this.f51415b = readableMapBuffer.f26763c - 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f51414a <= this.f51415b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f51414a;
        this.f51414a = i + 1;
        AV0[] av0Arr = ReadableMapBuffer.f26760d;
        ReadableMapBuffer readableMapBuffer = this.f51416c;
        return new C11727kD1(readableMapBuffer, readableMapBuffer.m16166b(i));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
