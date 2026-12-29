package p000;

import com.adapty.internal.utils.HashingHelper;
import java.security.MessageDigest;

/* renamed from: Rj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9591Rj1 {

    /* renamed from: a */
    public static final C9591Rj1 f13307a = new C9591Rj1();

    /* renamed from: b */
    public static final C10428cG1 f13308b = new C10428cG1("^[a-f0-9]{64}$");

    private C9591Rj1() {
    }

    /* renamed from: a */
    public static String m6470a(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(HashingHelper.SHA_256);
        byte[] bytes = str.getBytes(AbstractC6595fw.f45310a);
        AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC10379bz0.m10862n(digest);
        return AbstractC7626li.m32267E0(digest, "", C9537Qj1.f12634i, 30);
    }
}
