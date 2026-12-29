package io.sentry.android.core.internal.threaddump;

import android.graphics.Bitmap;
import java.util.ArrayList;
import p000.AbstractC10379bz0;

/* renamed from: io.sentry.android.core.internal.threaddump.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6972b {

    /* renamed from: a */
    public final int f48017a;

    /* renamed from: b */
    public int f48018b;

    /* renamed from: c */
    public final Object f48019c;

    public C6972b(ArrayList arrayList) {
        this.f48019c = arrayList;
        this.f48017a = arrayList.size();
    }

    /* renamed from: a */
    public C6971a m30821a() {
        int i = this.f48018b;
        if (i < 0 || i >= this.f48017a) {
            return null;
        }
        ArrayList arrayList = (ArrayList) this.f48019c;
        this.f48018b = i + 1;
        return (C6971a) arrayList.get(i);
    }

    public C6972b(int i, int i2, Bitmap bitmap) {
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        this.f48019c = bitmap;
        this.f48017a = i;
        this.f48018b = i2;
    }
}
