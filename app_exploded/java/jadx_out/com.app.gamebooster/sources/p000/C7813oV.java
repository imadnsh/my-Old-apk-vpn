package p000;

import android.graphics.PointF;
import com.vungle.ads.internal.task.C6282f;

/* renamed from: oV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7813oV implements Nl2 {

    /* renamed from: a */
    public static final C7813oV f54028a = new C7813oV();

    /* renamed from: b */
    public static final C9568Qz0 f54029b = C9568Qz0.m6130w("t", C6282f.f42590e, "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // p000.Nl2
    /* renamed from: i */
    public final Object mo3552i(AbstractC12704qC0 abstractC12704qC0, float f) {
        PointF pointF;
        PointF pointF2;
        abstractC12704qC0.beginObject();
        String str = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = true;
        int i4 = 3;
        String str2 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        while (abstractC12704qC0.hasNext()) {
            switch (abstractC12704qC0.mo2243i(f54029b)) {
                case 0:
                    str = abstractC12704qC0.nextString();
                    break;
                case 1:
                    str2 = abstractC12704qC0.nextString();
                    break;
                case 2:
                    pointF = pointF3;
                    f2 = (float) abstractC12704qC0.nextDouble();
                    pointF3 = pointF;
                    break;
                case 3:
                    PointF pointF5 = pointF3;
                    pointF2 = pointF4;
                    int nextInt = abstractC12704qC0.nextInt();
                    i4 = (nextInt > 2 || nextInt < 0) ? 3 : AbstractC0804Lz.m4583B(3)[nextInt];
                    pointF3 = pointF5;
                    pointF4 = pointF2;
                    break;
                case 4:
                    i = abstractC12704qC0.nextInt();
                    break;
                case 5:
                    pointF = pointF3;
                    f3 = (float) abstractC12704qC0.nextDouble();
                    pointF3 = pointF;
                    break;
                case 6:
                    pointF = pointF3;
                    f4 = (float) abstractC12704qC0.nextDouble();
                    pointF3 = pointF;
                    break;
                case 7:
                    i2 = GC0.m2508a(abstractC12704qC0);
                    break;
                case 8:
                    i3 = GC0.m2508a(abstractC12704qC0);
                    break;
                case 9:
                    pointF = pointF3;
                    f5 = (float) abstractC12704qC0.nextDouble();
                    pointF3 = pointF;
                    break;
                case 10:
                    z = abstractC12704qC0.mo2239e();
                    break;
                case 11:
                    abstractC12704qC0.beginArray();
                    pointF2 = pointF4;
                    PointF pointF6 = new PointF(((float) abstractC12704qC0.nextDouble()) * f, ((float) abstractC12704qC0.nextDouble()) * f);
                    abstractC12704qC0.endArray();
                    pointF3 = pointF6;
                    pointF4 = pointF2;
                    break;
                case 12:
                    abstractC12704qC0.beginArray();
                    pointF = pointF3;
                    pointF4 = new PointF(((float) abstractC12704qC0.nextDouble()) * f, ((float) abstractC12704qC0.nextDouble()) * f);
                    abstractC12704qC0.endArray();
                    pointF3 = pointF;
                    break;
                default:
                    abstractC12704qC0.mo2244p();
                    abstractC12704qC0.skipValue();
                    break;
            }
        }
        abstractC12704qC0.endObject();
        C7742nV c7742nV = new C7742nV();
        c7742nV.f53235a = str;
        c7742nV.f53236b = str2;
        c7742nV.f53237c = f2;
        c7742nV.f53238d = i4;
        c7742nV.f53239e = i;
        c7742nV.f53240f = f3;
        c7742nV.f53241g = f4;
        c7742nV.f53242h = i2;
        c7742nV.f53243i = i3;
        c7742nV.f53244j = f5;
        c7742nV.f53245k = z;
        c7742nV.f53246l = pointF3;
        c7742nV.f53247m = pointF4;
        return c7742nV;
    }
}
