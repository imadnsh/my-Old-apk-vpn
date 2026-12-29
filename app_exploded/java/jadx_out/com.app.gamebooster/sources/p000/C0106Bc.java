package p000;

import com.facebook.animated.gif.GifImage;

/* renamed from: Bc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0106Bc {

    /* renamed from: a */
    public static final GifImage f1172a;

    /* renamed from: b */
    public static final GifImage f1173b;

    static {
        GifImage gifImage;
        GifImage gifImage2 = null;
        try {
            gifImage = (GifImage) GifImage.class.newInstance();
        } catch (Throwable unused) {
            gifImage = null;
        }
        f1172a = gifImage;
        try {
            gifImage2 = (GifImage) Class.forName("com.facebook.animated.webp.WebPImage").newInstance();
        } catch (Throwable unused2) {
        }
        f1173b = gifImage2;
    }

    public C0106Bc(C0941O5 c0941o5, AbstractC12141mo1 abstractC12141mo1, boolean z) {
    }

    /* renamed from: a */
    public static C1326Ty m694a(String str, C10192ar0 c10192ar0, GifImage gifImage) {
        c10192ar0.getClass();
        C0173Cc c0173Cc = new C0173Cc(gifImage);
        c0173Cc.f2085b = null;
        c0173Cc.f2086c = null;
        c0173Cc.f2087d = str;
        try {
            C0173Cc c0173Cc2 = new C0173Cc(c0173Cc);
            C0025AN.m164h(c0173Cc.f2085b);
            c0173Cc.f2085b = null;
            C0025AN.m165i(c0173Cc.f2086c);
            c0173Cc.f2086c = null;
            C1326Ty c1326Ty = new C1326Ty();
            c1326Ty.f15098d = c0173Cc2;
            c1326Ty.f15099e = true;
            return c1326Ty;
        } catch (Throwable th) {
            C0025AN.m164h(c0173Cc.f2085b);
            c0173Cc.f2085b = null;
            C0025AN.m165i(c0173Cc.f2086c);
            c0173Cc.f2086c = null;
            throw th;
        }
    }
}
