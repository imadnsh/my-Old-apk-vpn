package p000;

import android.content.Context;
import android.net.Uri;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IY0 implements V01 {

    /* renamed from: a */
    public final /* synthetic */ int f6445a;

    /* renamed from: b */
    public final Context f6446b;

    public IY0(Context context, int i) {
        this.f6445a = i;
        switch (i) {
            case 1:
                this.f6446b = context.getApplicationContext();
                break;
            case 2:
                this.f6446b = context.getApplicationContext();
                break;
            default:
                this.f6446b = context;
                break;
        }
    }

    @Override // p000.V01
    /* renamed from: a */
    public final boolean mo296a(Object obj) {
        switch (this.f6445a) {
            case 0:
                return AbstractC10216az0.m10527w((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return AbstractC10216az0.m10527w(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return AbstractC10216az0.m10527w(uri2) && uri2.getPathSegments().contains("video");
        }
    }

    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        Long l;
        switch (this.f6445a) {
            case 0:
                Uri uri = (Uri) obj;
                return new U01(new C9685Tc1(uri), new HY0(0, this.f6446b, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                C9685Tc1 c9685Tc1 = new C9685Tc1(uri2);
                Context context = this.f6446b;
                return new U01(c9685Tc1, C0550IK.m3454c(context, uri2, new C13316ty2(context.getContentResolver())));
            default:
                Uri uri3 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) c8721Bg1.m711a(Pm2.f11875d)) == null || l.longValue() != -1) {
                    return null;
                }
                C9685Tc1 c9685Tc12 = new C9685Tc1(uri3);
                Context context2 = this.f6446b;
                return new U01(c9685Tc12, C0550IK.m3454c(context2, uri3, new C0941O5(context2.getContentResolver(), 1)));
        }
    }
}
