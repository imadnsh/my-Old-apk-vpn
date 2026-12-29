package p000;

import android.widget.RemoteViews;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AG1 {

    /* renamed from: d */
    public static final AG1 f131d = new AG1(new long[0], new RemoteViews[0], 1);

    /* renamed from: a */
    public final long[] f132a;

    /* renamed from: b */
    public final RemoteViews[] f133b;

    /* renamed from: c */
    public final int f134c;

    public AG1(long[] jArr, RemoteViews[] remoteViewsArr, int i) {
        this.f132a = jArr;
        this.f133b = remoteViewsArr;
        this.f134c = i;
        if (jArr.length != remoteViewsArr.length) {
            throw new IllegalArgumentException("RemoteCollectionItems has different number of ids and views");
        }
        if (i < 1) {
            throw new IllegalArgumentException("View type count must be >= 1");
        }
        ArrayList arrayList = new ArrayList(remoteViewsArr.length);
        for (RemoteViews remoteViews : remoteViewsArr) {
            arrayList.add(Integer.valueOf(remoteViews.getLayoutId()));
        }
        int size = AbstractC8207tz.m34791M0(arrayList).size();
        if (size <= this.f134c) {
            return;
        }
        throw new IllegalArgumentException(("View type count is set to " + this.f134c + ", but the collection contains " + size + " different layout ids").toString());
    }
}
