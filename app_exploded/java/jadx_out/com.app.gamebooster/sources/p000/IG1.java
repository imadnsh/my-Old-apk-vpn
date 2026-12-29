package p000;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Parcel;
import android.util.Base64;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import androidx.core.widget.RemoteViewsCompatService;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IG1 implements RemoteViewsService.RemoteViewsFactory {

    /* renamed from: e */
    public static final C1253Sp f6260e = new C1253Sp(new long[0], new RemoteViews[0]);

    /* renamed from: a */
    public final RemoteViewsCompatService f6261a;

    /* renamed from: b */
    public final int f6262b;

    /* renamed from: c */
    public final int f6263c;

    /* renamed from: d */
    public C1253Sp f6264d = f6260e;

    public IG1(RemoteViewsCompatService remoteViewsCompatService, int i, int i2) {
        this.f6261a = remoteViewsCompatService;
        this.f6262b = i;
        this.f6263c = i2;
    }

    /* renamed from: a */
    public final void m3440a() {
        Long l;
        RemoteViewsCompatService remoteViewsCompatService = this.f6261a;
        SharedPreferences sharedPreferences = remoteViewsCompatService.getSharedPreferences("androidx.core.widget.prefs.RemoteViewsCompat", 0);
        AbstractC10379bz0.m10864p(sharedPreferences, "context.getSharedPrefere…S_FILENAME, MODE_PRIVATE)");
        StringBuilder sb = new StringBuilder();
        int i = this.f6262b;
        sb.append(i);
        sb.append(':');
        sb.append(this.f6263c);
        C1253Sp c1253Sp = null;
        String string = sharedPreferences.getString(sb.toString(), null);
        if (string == null) {
            AbstractC6925S.m30769z("RemoteViewsCompatServic", "No collection items were stored for widget " + i);
        } else {
            byte[] decode = Base64.decode(string, 0);
            AbstractC10379bz0.m10864p(decode, "decode(hexString, Base64.DEFAULT)");
            Parcel obtain = Parcel.obtain();
            AbstractC10379bz0.m10864p(obtain, "obtain()");
            try {
                obtain.unmarshall(decode, 0, decode.length);
                obtain.setDataPosition(0);
                C8170tQ c8170tQ = new C8170tQ(obtain);
                obtain.recycle();
                if (AbstractC10379bz0.m10859k(Build.VERSION.INCREMENTAL, (String) c8170tQ.f57689c)) {
                    try {
                        l = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? AbstractC7595lF.m32170f(remoteViewsCompatService.getPackageManager().getPackageInfo(remoteViewsCompatService.getPackageName(), 0)) : r1.versionCode);
                    } catch (PackageManager.NameNotFoundException e) {
                        AbstractC6925S.m30752i("RemoteViewsCompatServic", "Couldn't retrieve version code for " + remoteViewsCompatService.getPackageManager(), e);
                        l = null;
                    }
                    if (l == null) {
                        AbstractC6925S.m30769z("RemoteViewsCompatServic", "Couldn't get version code, not using stored collection items for widget " + i);
                    } else {
                        if (l.longValue() != c8170tQ.f57687a) {
                            AbstractC6925S.m30769z("RemoteViewsCompatServic", "App version code has changed, not using stored collection items for widget " + i);
                        } else {
                            try {
                                byte[] bArr = (byte[]) c8170tQ.f57688b;
                                AbstractC10379bz0.m10865q(bArr, "bytes");
                                obtain = Parcel.obtain();
                                AbstractC10379bz0.m10864p(obtain, "obtain()");
                                try {
                                    obtain.unmarshall(bArr, 0, bArr.length);
                                    obtain.setDataPosition(0);
                                    C1253Sp c1253Sp2 = new C1253Sp(obtain);
                                    obtain.recycle();
                                    c1253Sp = c1253Sp2;
                                } finally {
                                }
                            } catch (Throwable th) {
                                AbstractC6925S.m30752i("RemoteViewsCompatServic", "Unable to deserialize stored collection items for widget " + i, th);
                            }
                        }
                    }
                } else {
                    AbstractC6925S.m30769z("RemoteViewsCompatServic", "Android version code has changed, not using stored collection items for widget " + i);
                }
            } finally {
            }
        }
        if (c1253Sp == null) {
            c1253Sp = f6260e;
        }
        this.f6264d = c1253Sp;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getCount() {
        return ((long[]) this.f6264d.f14143d).length;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final long getItemId(int i) {
        try {
            return ((long[]) this.f6264d.f14143d)[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return -1L;
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final /* bridge */ /* synthetic */ RemoteViews getLoadingView() {
        return null;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getViewAt(int i) {
        try {
            return ((RemoteViews[]) this.f6264d.f14144e)[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return new RemoteViews(this.f6261a.getPackageName(), 2131559060);
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getViewTypeCount() {
        return this.f6264d.f14141b;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final boolean hasStableIds() {
        return this.f6264d.f14142c;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onCreate() {
        m3440a();
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDataSetChanged() {
        m3440a();
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDestroy() {
    }
}
