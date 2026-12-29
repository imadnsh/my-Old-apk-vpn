package p000;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.GestureDetector;
import android.view.View;
import android.widget.RemoteViews;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: Sp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1253Sp {

    /* renamed from: a */
    public final /* synthetic */ int f14140a;

    /* renamed from: b */
    public int f14141b;

    /* renamed from: c */
    public boolean f14142c;

    /* renamed from: d */
    public final Object f14143d;

    /* renamed from: e */
    public final Object f14144e;

    public C1253Sp(long[] jArr, RemoteViews[] remoteViewsArr) {
        this.f14140a = 2;
        this.f14143d = jArr;
        this.f14144e = remoteViewsArr;
        this.f14142c = false;
        this.f14141b = 1;
        if (jArr.length != remoteViewsArr.length) {
            throw new IllegalArgumentException("RemoteCollectionItems has different number of ids and views");
        }
        ArrayList arrayList = new ArrayList(remoteViewsArr.length);
        for (RemoteViews remoteViews : remoteViewsArr) {
            arrayList.add(Integer.valueOf(remoteViews.getLayoutId()));
        }
        int size = AbstractC8207tz.m34791M0(arrayList).size();
        if (size > 1) {
            throw new IllegalArgumentException(GD0.m2526h(size, "View type count is set to 1, but the collection contains ", " different layout ids").toString());
        }
    }

    /* renamed from: a */
    public void m6790a(int i) {
        switch (this.f14140a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f14144e;
                WeakReference weakReference = bottomSheetBehavior.f26993X;
                if (weakReference != null && weakReference.get() != null) {
                    this.f14141b = i;
                    if (!this.f14142c) {
                        ((View) bottomSheetBehavior.f26993X.get()).postOnAnimation((RunnableC1464W3) this.f14143d);
                        this.f14142c = true;
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f14144e;
                WeakReference weakReference2 = sideSheetBehavior.f27158p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f14141b = i;
                    if (!this.f14142c) {
                        ((View) sideSheetBehavior.f27158p.get()).postOnAnimation((RunnableC10740eA1) this.f14143d);
                        this.f14142c = true;
                        break;
                    }
                }
                break;
        }
    }

    /* renamed from: b */
    public List m6791b(CharSequence charSequence) {
        charSequence.getClass();
        Iterator m34780f = ((C13316ty2) this.f14144e).m34780f(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            FY1 fy1 = (FY1) m34780f;
            if (!fy1.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) fy1.next());
        }
    }

    public C1253Sp(C13316ty2 c13316ty2, boolean z, AbstractC1651Yv abstractC1651Yv, int i) {
        this.f14140a = 4;
        this.f14144e = c13316ty2;
        this.f14142c = z;
        this.f14143d = abstractC1651Yv;
        this.f14141b = i;
    }

    public C1253Sp(Parcel parcel) {
        this.f14140a = 2;
        AbstractC10379bz0.m10865q(parcel, "parcel");
        int readInt = parcel.readInt();
        long[] jArr = new long[readInt];
        this.f14143d = jArr;
        parcel.readLongArray(jArr);
        Parcelable.Creator creator = RemoteViews.CREATOR;
        AbstractC10379bz0.m10864p(creator, "CREATOR");
        RemoteViews[] remoteViewsArr = new RemoteViews[readInt];
        parcel.readTypedArray(remoteViewsArr, creator);
        AbstractC7626li.m32270H0(remoteViewsArr);
        this.f14144e = remoteViewsArr;
        this.f14142c = parcel.readInt() == 1;
        this.f14141b = parcel.readInt();
    }

    public C1253Sp(SideSheetBehavior sideSheetBehavior) {
        this.f14140a = 3;
        this.f14144e = sideSheetBehavior;
        this.f14143d = new RunnableC10740eA1(this, 12);
    }

    public C1253Sp(BottomSheetBehavior bottomSheetBehavior) {
        this.f14140a = 0;
        this.f14144e = bottomSheetBehavior;
        this.f14143d = new RunnableC1464W3(this, 8);
    }

    public C1253Sp(Context context, C7719n8 c7719n8) {
        this.f14140a = 1;
        this.f14143d = c7719n8;
        this.f14141b = 0;
        this.f14144e = new GestureDetector(context, new GestureDetectorOnGestureListenerC10367bv0(this));
    }
}
