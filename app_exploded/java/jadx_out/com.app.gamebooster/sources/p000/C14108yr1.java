package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import java.util.ArrayList;

/* renamed from: yr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14108yr1 {

    /* renamed from: a */
    public static final C14108yr1 f61450a = new C14108yr1();

    /* renamed from: b */
    public static ArrayList f61451b;

    /* renamed from: c */
    public static ArrayList f61452c;

    /* renamed from: a */
    public final void m36220a(Layout layout, Canvas canvas, Path path, Paint paint) {
        AbstractC10379bz0.m10865q(layout, "layout");
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (path != null) {
            if (f61451b == null) {
                f61451b = new ArrayList();
            }
            if (f61452c == null) {
                f61452c = new ArrayList();
            }
        }
        layout.draw(canvas, f61451b, f61452c, path, paint, 0);
    }
}
