package p000;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.react.modules.statusbar.StatusBarModule;
import java.util.LinkedHashMap;

/* renamed from: WY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1495WY implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f17007a;

    /* renamed from: b */
    public final /* synthetic */ Activity f17008b;

    /* renamed from: c */
    public final /* synthetic */ String f17009c;

    public /* synthetic */ RunnableC1495WY(Activity activity, String str, int i) {
        this.f17007a = i;
        this.f17008b = activity;
        this.f17009c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f17007a;
        boolean z = true;
        String str = this.f17009c;
        Activity activity = this.f17008b;
        switch (i) {
            case 0:
                LinkedHashMap linkedHashMap = AbstractC1625YY.f18654a;
                Window window = activity.getWindow();
                AbstractC10379bz0.m10864p(window, "getWindow(...)");
                Wt2 m8633a = AbstractC1625YY.m8633a(window);
                if (str.equals("light-content")) {
                    z = false;
                } else if (!str.equals("dark-content")) {
                    z = AbstractC1625YY.m8634b(activity);
                }
                m8633a.m8034b(z);
                break;
            case 1:
                LinkedHashMap linkedHashMap2 = AbstractC1625YY.f18654a;
                Window window2 = activity.getWindow();
                AbstractC10379bz0.m10864p(window2, "getWindow(...)");
                Wt2 m8633a2 = AbstractC1625YY.m8633a(window2);
                if (str.equals("light-content")) {
                    z = false;
                } else if (!str.equals("dark-content")) {
                    z = AbstractC1625YY.m8634b(activity);
                }
                m8633a2.f17239a.mo6491l(z);
                break;
            case 2:
                View decorView = activity.getWindow().getDecorView();
                AbstractC10379bz0.m10864p(decorView, "getDecorView(...)");
                Window window3 = activity.getWindow();
                C14213zX1 c14213zX1 = new C14213zX1(decorView);
                int i2 = Build.VERSION.SDK_INT;
                (i2 >= 35 ? new Ut2(window3, c14213zX1) : i2 >= 30 ? new Tt2(window3, c14213zX1) : new Rt2(window3, c14213zX1)).mo6492m(str.equals("dark"));
                break;
            default:
                StatusBarModule.setStyle$lambda$2(activity, str);
                break;
        }
    }
}
