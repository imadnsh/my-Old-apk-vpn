package p000;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IO0 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public String f6347a;

    /* renamed from: b */
    public boolean f6348b;

    /* renamed from: c */
    public final /* synthetic */ C7826oi f6349c;

    public IO0(C7826oi c7826oi) {
        this.f6349c = c7826oi;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6347a == null && !this.f6348b) {
            String readLine = ((BufferedReader) this.f6349c.f54213b).readLine();
            this.f6347a = readLine;
            if (readLine == null) {
                this.f6348b = true;
            }
        }
        return this.f6347a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f6347a;
        this.f6347a = null;
        AbstractC10379bz0.m10862n(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
