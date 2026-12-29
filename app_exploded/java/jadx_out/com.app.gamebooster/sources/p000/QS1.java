package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QS1 extends WS1 {

    /* renamed from: c */
    public final /* synthetic */ ArrayList f12486c;

    /* renamed from: d */
    public final /* synthetic */ Matrix f12487d;

    public QS1(ArrayList arrayList, Matrix matrix) {
        this.f12486c = arrayList;
        this.f12487d = matrix;
    }

    @Override // p000.WS1
    /* renamed from: a */
    public final void mo6037a(Matrix matrix, C13553vS1 c13553vS1, int i, Canvas canvas) {
        Iterator it = this.f12486c.iterator();
        while (it.hasNext()) {
            ((WS1) it.next()).mo6037a(this.f12487d, c13553vS1, i, canvas);
        }
    }
}
