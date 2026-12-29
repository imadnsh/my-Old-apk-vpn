package p000;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import java.security.MessageDigest;

/* renamed from: vg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13586vg0 implements Id2 {

    /* renamed from: b */
    public final Id2 f59247b;

    public C13586vg0(Id2 id2) {
        H02.m2941p(id2, "Argument must not be null");
        this.f59247b = id2;
    }

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        if (obj instanceof C13586vg0) {
            return this.f59247b.equals(((C13586vg0) obj).f59247b);
        }
        return false;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return this.f59247b.hashCode();
    }

    @Override // p000.Id2
    public final JH1 transform(Context context, JH1 jh1, int i, int i2) {
        C13260tg0 c13260tg0 = (C13260tg0) jh1.get();
        JH1 c0726Ko = new C0726Ko(ComponentCallbacks2C2920a.m16008a(context).f26585a, ((C8666Ag0) c13260tg0.f57889a.f5867b).f428l);
        Id2 id2 = this.f59247b;
        JH1 transform = id2.transform(context, c0726Ko, i, i2);
        if (!c0726Ko.equals(transform)) {
            c0726Ko.recycle();
        }
        ((C8666Ag0) c13260tg0.f57889a.f5867b).m266c(id2, (Bitmap) transform.get());
        return jh1;
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f59247b.updateDiskCacheKey(messageDigest);
    }
}
