package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import java.security.MessageDigest;

/* renamed from: RW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1169RW implements Id2 {

    /* renamed from: b */
    public final Id2 f13162b;

    /* renamed from: c */
    public final boolean f13163c;

    public C1169RW(Id2 id2, boolean z) {
        this.f13162b = id2;
        this.f13163c = z;
    }

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        if (obj instanceof C1169RW) {
            return this.f13162b.equals(((C1169RW) obj).f13162b);
        }
        return false;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return this.f13162b.hashCode();
    }

    @Override // p000.Id2
    public final JH1 transform(Context context, JH1 jh1, int i, int i2) {
        InterfaceC0655Jo interfaceC0655Jo = ComponentCallbacks2C2920a.m16008a(context).f26585a;
        Drawable drawable = (Drawable) jh1.get();
        C0726Ko m10510f = AbstractC10216az0.m10510f(interfaceC0655Jo, drawable, i, i2);
        if (m10510f != null) {
            JH1 transform = this.f13162b.transform(context, m10510f, i, i2);
            if (!transform.equals(m10510f)) {
                return new C0726Ko(context.getResources(), transform);
            }
            transform.recycle();
            return jh1;
        }
        if (!this.f13163c) {
            return jh1;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f13162b.updateDiskCacheKey(messageDigest);
    }
}
