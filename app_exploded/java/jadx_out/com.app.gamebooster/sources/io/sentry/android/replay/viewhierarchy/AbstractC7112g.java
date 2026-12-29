package io.sentry.android.replay.viewhierarchy;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import p000.C7967qa;

/* renamed from: io.sentry.android.replay.viewhierarchy.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC7112g {

    /* renamed from: a */
    public final int f48554a;

    /* renamed from: b */
    public final int f48555b;

    /* renamed from: c */
    public final float f48556c;

    /* renamed from: d */
    public final boolean f48557d;

    /* renamed from: e */
    public final boolean f48558e;

    /* renamed from: f */
    public final Rect f48559f;

    /* renamed from: g */
    public ArrayList f48560g;

    public AbstractC7112g(int i, int i2, float f, AbstractC7112g abstractC7112g, boolean z, boolean z2, Rect rect) {
        this.f48554a = i;
        this.f48555b = i2;
        this.f48556c = f;
        this.f48557d = z;
        this.f48558e = z2;
        this.f48559f = rect;
    }

    /* renamed from: a */
    public final void m30952a(C7967qa c7967qa) {
        ArrayList arrayList;
        if (!((Boolean) c7967qa.invoke(this)).booleanValue() || (arrayList = this.f48560g) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC7112g) it.next()).m30952a(c7967qa);
        }
    }
}
