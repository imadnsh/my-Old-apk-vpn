package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* renamed from: xg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13912xg0 implements InterfaceC11218h62 {

    /* renamed from: a */
    public final int f60511a;

    /* renamed from: b */
    public final int f60512b;

    /* renamed from: c */
    public InterfaceC11572jH1 f60513c;

    /* renamed from: d */
    public final Handler f60514d;

    /* renamed from: e */
    public final int f60515e;

    /* renamed from: f */
    public final long f60516f;

    /* renamed from: g */
    public Bitmap f60517g;

    public C13912xg0(Handler handler, int i, long j) {
        if (!AbstractC10992fl2.m29631i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f60511a = Integer.MIN_VALUE;
        this.f60512b = Integer.MIN_VALUE;
        this.f60514d = handler;
        this.f60515e = i;
        this.f60516f = j;
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: a */
    public final InterfaceC11572jH1 mo1394a() {
        return this.f60513c;
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: b */
    public final void mo1395b(WU1 wu1) {
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: c */
    public final void mo1396c(Object obj) {
        this.f60517g = (Bitmap) obj;
        Handler handler = this.f60514d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f60516f);
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: d */
    public final void mo1397d(Drawable drawable) {
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: e */
    public final void mo1398e(Drawable drawable) {
        this.f60517g = null;
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: f */
    public final void mo1399f(WU1 wu1) {
        wu1.m7951l(this.f60511a, this.f60512b);
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: g */
    public final void mo1400g(InterfaceC11572jH1 interfaceC11572jH1) {
        this.f60513c = interfaceC11572jH1;
    }

    @Override // p000.InterfaceC11218h62
    /* renamed from: h */
    public final void mo1401h(Drawable drawable) {
    }

    @Override // p000.VN0
    public final void onDestroy() {
    }

    @Override // p000.VN0
    public final void onStart() {
    }

    @Override // p000.VN0
    public final void onStop() {
    }
}
