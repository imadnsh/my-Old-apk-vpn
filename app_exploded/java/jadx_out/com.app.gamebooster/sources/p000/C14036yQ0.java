package p000;

import java.util.Map;

/* renamed from: yQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14036yQ0 extends AbstractRunnableC13322u02 {

    /* renamed from: f */
    public final /* synthetic */ int f61108f = 1;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC14111ys1 f61109g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC13623vs1 f61110h;

    /* renamed from: i */
    public final /* synthetic */ Object f61111i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13460us1 f61112j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14036yQ0(AbstractC7491jm abstractC7491jm, InterfaceC14111ys1 interfaceC14111ys1, InterfaceC13623vs1 interfaceC13623vs1, W92 w92) {
        super(abstractC7491jm, interfaceC14111ys1, interfaceC13623vs1, "BackgroundThreadHandoffProducer");
        this.f61111i = abstractC7491jm;
        this.f61109g = interfaceC14111ys1;
        this.f61110h = interfaceC13623vs1;
        this.f61112j = w92;
    }

    /* renamed from: h */
    private final void m36089h(Object obj) {
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: b */
    public final void mo1882b(Object obj) {
        switch (this.f61108f) {
            case 0:
                F00.m2050e((F00) obj);
                break;
            case 1:
                C0025AN.m164h((C0025AN) obj);
                break;
        }
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: c */
    public Map mo1883c(Object obj) {
        switch (this.f61108f) {
            case 1:
                return C13133ss0.m34448a("createdThumbnail", String.valueOf(((C0025AN) obj) != null));
            default:
                return super.mo1883c(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo1884d() {
        /*
            r10 = this;
            int r0 = r10.f61108f
            r1 = 1
            java.lang.Object r2 = r10.f61111i
            us1 r3 = r10.f61112j
            vs1 r4 = r10.f61110h
            r5 = 0
            switch(r0) {
                case 0: goto L95;
                case 1: goto Le;
                default: goto Ld;
            }
        Ld:
            return r5
        Le:
            FQ0 r3 = (p000.FQ0) r3
            android.content.ContentResolver r0 = r3.f4231c
            Ir0 r2 = (p000.C9120Ir0) r2
            android.net.Uri r3 = r2.f6636b     // Catch: java.lang.IllegalArgumentException -> L1b
            java.lang.String r3 = p000.Ck2.m1379a(r0, r3)     // Catch: java.lang.IllegalArgumentException -> L1b
            goto L1c
        L1b:
            r3 = r5
        L1c:
            if (r3 == 0) goto L39
            FH1 r6 = r2.f6642h
            r7 = 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L27
            int r8 = r6.f4131a
            goto L28
        L27:
            r8 = r7
        L28:
            r9 = 96
            if (r8 > r9) goto L34
            if (r6 == 0) goto L30
            int r7 = r6.f4132b
        L30:
            if (r7 <= r9) goto L33
            goto L34
        L33:
            r1 = 3
        L34:
            android.graphics.Bitmap r1 = android.media.ThumbnailUtils.createVideoThumbnail(r3, r1)
            goto L3a
        L39:
            r1 = r5
        L3a:
            if (r1 != 0) goto L72
            android.net.Uri r1 = r2.f6636b
            java.lang.String r2 = "r"
            android.os.ParcelFileDescriptor r0 = r0.openFileDescriptor(r1, r2)     // Catch: java.lang.Throwable -> L61 java.io.FileNotFoundException -> L63
            r0.getClass()     // Catch: java.lang.Throwable -> L61 java.io.FileNotFoundException -> L63
            android.media.MediaMetadataRetriever r1 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> L61 java.io.FileNotFoundException -> L63
            r1.<init>()     // Catch: java.lang.Throwable -> L61 java.io.FileNotFoundException -> L63
            java.io.FileDescriptor r0 = r0.getFileDescriptor()     // Catch: java.lang.Throwable -> L5e java.io.FileNotFoundException -> L6b
            r1.setDataSource(r0)     // Catch: java.lang.Throwable -> L5e java.io.FileNotFoundException -> L6b
            r2 = -1
            android.graphics.Bitmap r0 = r1.getFrameAtTime(r2)     // Catch: java.lang.Throwable -> L5e java.io.FileNotFoundException -> L6b
            r1.release()     // Catch: java.io.IOException -> L5c
        L5c:
            r1 = r0
            goto L72
        L5e:
            r0 = move-exception
            r5 = r1
            goto L65
        L61:
            r0 = move-exception
            goto L65
        L63:
            r1 = r5
            goto L6b
        L65:
            if (r5 == 0) goto L6a
            r5.release()     // Catch: java.io.IOException -> L6a
        L6a:
            throw r0
        L6b:
            if (r1 == 0) goto L70
            r1.release()     // Catch: java.io.IOException -> L70
        L70:
            r0 = r5
            goto L5c
        L72:
            if (r1 != 0) goto L75
            goto L94
        L75:
            a91 r0 = p000.C10084a91.m9223l()
            ts0 r2 = p000.C13296ts0.f58034d
            int r3 = p000.C0091BN.f1010i
            BN r3 = new BN
            r3.<init>(r1, r0, r2)
            Dm r4 = (p000.C0249Dm) r4
            java.lang.String r0 = "thumbnail"
            java.lang.String r1 = "image_format"
            r4.m1593h(r0, r1)
            java.util.HashMap r0 = r4.f2892f
            r3.m30385c(r0)
            AN r5 = p000.C0025AN.m161D(r3)
        L94:
            return r5
        L95:
            zQ0 r3 = (p000.AbstractC14198zQ0) r3
            Ir0 r2 = (p000.C9120Ir0) r2
            F00 r0 = r3.mo34229d(r2)
            java.lang.String r2 = "fetch"
            java.lang.String r6 = "local"
            ys1 r7 = r10.f61109g
            if (r0 != 0) goto Lb3
            java.lang.String r0 = r3.mo34230e()
            r1 = 0
            r7.mo3609c(r4, r0, r1)
            Dm r4 = (p000.C0249Dm) r4
            r4.m1595j(r6, r2)
            goto Lcd
        Lb3:
            r0.m2051A()
            java.lang.String r3 = r3.mo34230e()
            r7.mo3609c(r4, r3, r1)
            Dm r4 = (p000.C0249Dm) r4
            r4.m1595j(r6, r2)
            r0.m2053H()
            android.graphics.ColorSpace r1 = r0.f3902j
            java.lang.String r2 = "image_color_space"
            r4.m1593h(r1, r2)
            r5 = r0
        Lcd:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14036yQ0.mo1884d():java.lang.Object");
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: f */
    public void mo1886f(Exception exc) {
        switch (this.f61108f) {
            case 1:
                super.mo1886f(exc);
                InterfaceC14111ys1 interfaceC14111ys1 = this.f61109g;
                InterfaceC13623vs1 interfaceC13623vs1 = this.f61110h;
                interfaceC14111ys1.mo3609c(interfaceC13623vs1, "VideoThumbnailProducer", false);
                ((C0249Dm) interfaceC13623vs1).m1595j("local", "video");
                break;
            default:
                super.mo1886f(exc);
                break;
        }
    }

    @Override // p000.AbstractRunnableC13322u02
    /* renamed from: g */
    public void mo1887g(Object obj) {
        switch (this.f61108f) {
            case 1:
                C0025AN c0025an = (C0025AN) obj;
                super.mo1887g(c0025an);
                boolean z = c0025an != null;
                InterfaceC14111ys1 interfaceC14111ys1 = this.f61109g;
                InterfaceC13623vs1 interfaceC13623vs1 = this.f61110h;
                interfaceC14111ys1.mo3609c(interfaceC13623vs1, "VideoThumbnailProducer", z);
                ((C0249Dm) interfaceC13623vs1).m1595j("local", "video");
                break;
            case 2:
                InterfaceC14111ys1 interfaceC14111ys12 = this.f61109g;
                InterfaceC13623vs1 interfaceC13623vs12 = this.f61110h;
                interfaceC14111ys12.mo3607a(interfaceC13623vs12, "BackgroundThreadHandoffProducer", null);
                ((W92) this.f61112j).f16774b.mo1850b((AbstractC7491jm) this.f61111i, interfaceC13623vs12);
                break;
            default:
                super.mo1887g(obj);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14036yQ0(AbstractC14198zQ0 abstractC14198zQ0, AbstractC7491jm abstractC7491jm, InterfaceC14111ys1 interfaceC14111ys1, InterfaceC13623vs1 interfaceC13623vs1, String str, C9120Ir0 c9120Ir0, InterfaceC14111ys1 interfaceC14111ys12, InterfaceC13623vs1 interfaceC13623vs12) {
        super(abstractC7491jm, interfaceC14111ys1, interfaceC13623vs1, str);
        this.f61112j = abstractC14198zQ0;
        this.f61111i = c9120Ir0;
        this.f61109g = interfaceC14111ys12;
        this.f61110h = interfaceC13623vs12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14036yQ0(FQ0 fq0, AbstractC7491jm abstractC7491jm, InterfaceC14111ys1 interfaceC14111ys1, InterfaceC13623vs1 interfaceC13623vs1, InterfaceC14111ys1 interfaceC14111ys12, InterfaceC13623vs1 interfaceC13623vs12, C9120Ir0 c9120Ir0) {
        super(abstractC7491jm, interfaceC14111ys1, interfaceC13623vs1, "VideoThumbnailProducer");
        this.f61112j = fq0;
        this.f61109g = interfaceC14111ys12;
        this.f61110h = interfaceC13623vs12;
        this.f61111i = c9120Ir0;
    }
}
