package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import io.sentry.android.replay.viewhierarchy.AbstractC7112g;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.C12994s00;
import p000.C7967qa;
import p000.Hu2;
import p000.OM0;

/* renamed from: io.sentry.android.replay.util.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7096d implements Closeable {

    /* renamed from: a */
    public final Object f48520a;

    /* renamed from: b */
    public final Object f48521b;

    /* renamed from: c */
    public final Object f48522c;

    public C7096d() {
        OM0 om0 = OM0.f10863c;
        this.f48520a = AbstractC13019s81.m34079V(om0, C7095c.f48517j);
        this.f48521b = AbstractC13019s81.m34079V(om0, new Hu2(this, 3));
        this.f48522c = AbstractC13019s81.m34079V(om0, C7095c.f48518k);
    }

    /* renamed from: c */
    public final List m30947c(Bitmap bitmap, AbstractC7112g abstractC7112g, Matrix matrix) {
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList();
        Canvas canvas = new Canvas(bitmap);
        if (matrix != null) {
            canvas.setMatrix(matrix);
        }
        abstractC7112g.m30952a(new C7967qa(this, bitmap, matrix, arrayList, canvas, 2));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ?? r0 = this.f48520a;
        if (!r0.isInitialized() || ((Bitmap) r0.getValue()).isRecycled()) {
            return;
        }
        ((Bitmap) r0.getValue()).recycle();
    }
}
