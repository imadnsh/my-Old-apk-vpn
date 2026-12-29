package p000;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;

/* renamed from: z01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC14135z01 {

    /* renamed from: a */
    public static final PointF f61590a = new PointF();

    /* renamed from: a */
    public static PointF m36258a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* renamed from: b */
    public static float m36259b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    /* renamed from: c */
    public static int m36260c(int i) {
        return Math.max(0, Math.min(255, i));
    }

    /* renamed from: d */
    public static int m36261d(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    /* renamed from: e */
    public static void m36262e(HS1 hs1, Path path) {
        Path path2;
        path.reset();
        PointF pointF = hs1.f5798b;
        ArrayList arrayList = hs1.f5797a;
        path.moveTo(pointF.x, pointF.y);
        float f = pointF.x;
        float f2 = pointF.y;
        PointF pointF2 = f61590a;
        pointF2.set(f, f2);
        int i = 0;
        while (i < arrayList.size()) {
            C1219SH c1219sh = (C1219SH) arrayList.get(i);
            PointF pointF3 = c1219sh.f13765a;
            PointF pointF4 = c1219sh.f13766b;
            PointF pointF5 = c1219sh.f13767c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (hs1.f5799c) {
            path3.close();
        }
    }

    /* renamed from: f */
    public static float m36263f(float f, float f2, float f3) {
        return AbstractC0804Lz.m4586c(f2, f, f3, f);
    }

    /* renamed from: g */
    public static void m36264g(XF0 xf0, int i, ArrayList arrayList, XF0 xf02, ZF0 zf0) {
        if (xf0.m8171a(i, zf0.getName())) {
            String name = zf0.getName();
            XF0 xf03 = new XF0(xf02);
            xf03.f17537a.add(name);
            XF0 xf04 = new XF0(xf03);
            xf04.f17538b = zf0;
            arrayList.add(xf04);
        }
    }
}
