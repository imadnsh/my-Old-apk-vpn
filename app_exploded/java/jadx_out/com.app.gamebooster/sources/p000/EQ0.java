package p000;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Size;
import java.io.File;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EQ0 extends AbstractRunnableC13322u02 {

    /* renamed from: f */
    public final /* synthetic */ InterfaceC14111ys1 f3344f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13623vs1 f3345g;

    /* renamed from: h */
    public final /* synthetic */ C9120Ir0 f3346h;

    /* renamed from: i */
    public final /* synthetic */ CancellationSignal f3347i;

    /* renamed from: j */
    public final /* synthetic */ FQ0 f3348j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EQ0(FQ0 fq0, AbstractC7491jm abstractC7491jm, InterfaceC14111ys1 interfaceC14111ys1, InterfaceC13623vs1 interfaceC13623vs1, InterfaceC14111ys1 interfaceC14111ys12, InterfaceC13623vs1 interfaceC13623vs12, C9120Ir0 c9120Ir0, CancellationSignal cancellationSignal) {
        super(abstractC7491jm, interfaceC14111ys1, interfaceC13623vs1, "LocalThumbnailBitmapSdk29Producer");
        this.f3348j = fq0;
        this.f3344f = interfaceC14111ys12;
        this.f3345g = interfaceC13623vs12;
        this.f3346h = c9120Ir0;
        this.f3347i = cancellationSignal;
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: b */
    public final void mo1882b(Object obj) {
        C0025AN.m164h((C0025AN) obj);
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: c */
    public final Map mo1883c(Object obj) {
        return C13133ss0.m34448a("createdThumbnail", String.valueOf(((C0025AN) obj) != null));
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: d */
    public final Object mo1884d() {
        String str;
        Bitmap bitmap;
        ContentResolver contentResolver = this.f3348j.f4231c;
        C9120Ir0 c9120Ir0 = this.f3346h;
        FH1 fh1 = c9120Ir0.f6642h;
        int i = fh1 != null ? fh1.f4131a : 2048;
        Uri uri = c9120Ir0.f6636b;
        Size size = new Size(i, fh1 != null ? fh1.f4132b : 2048);
        try {
            str = Ck2.m1379a(contentResolver, uri);
        } catch (IllegalArgumentException unused) {
            str = null;
        }
        CancellationSignal cancellationSignal = this.f3347i;
        if (str != null) {
            String m4148a = KY0.m4148a(str);
            bitmap = m4148a != null ? E12.m1735v0(m4148a, "video/", false) : false ? ThumbnailUtils.createVideoThumbnail(new File(str), size, cancellationSignal) : ThumbnailUtils.createImageThumbnail(new File(str), size, cancellationSignal);
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            bitmap = contentResolver.loadThumbnail(uri, size, cancellationSignal);
        }
        if (bitmap == null) {
            return null;
        }
        C10084a91 m9223l = C10084a91.m9223l();
        C13296ts0 c13296ts0 = C13296ts0.f58034d;
        int i2 = C0091BN.f1010i;
        C0091BN c0091bn = new C0091BN(bitmap, m9223l, c13296ts0);
        C0249Dm c0249Dm = (C0249Dm) this.f3345g;
        c0249Dm.m1593h("thumbnail", "image_format");
        c0091bn.m30385c(c0249Dm.f2892f);
        return C0025AN.m161D(c0091bn);
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: e */
    public final void mo1885e() {
        super.mo1885e();
        this.f3347i.cancel();
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: f */
    public final void mo1886f(Exception exc) {
        super.mo1886f(exc);
        InterfaceC14111ys1 interfaceC14111ys1 = this.f3344f;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f3345g;
        interfaceC14111ys1.mo3609c(interfaceC13623vs1, "LocalThumbnailBitmapSdk29Producer", false);
        ((C0249Dm) interfaceC13623vs1).m1595j("local", "thumbnail_bitmap");
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: g */
    public final void mo1887g(Object obj) {
        C0025AN c0025an = (C0025AN) obj;
        super.mo1887g(c0025an);
        boolean z = c0025an != null;
        InterfaceC14111ys1 interfaceC14111ys1 = this.f3344f;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f3345g;
        interfaceC14111ys1.mo3609c(interfaceC13623vs1, "LocalThumbnailBitmapSdk29Producer", z);
        ((C0249Dm) interfaceC13623vs1).m1595j("local", "thumbnail_bitmap");
    }
}
