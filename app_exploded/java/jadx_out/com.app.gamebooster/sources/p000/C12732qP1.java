package p000;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.TimestampAdjuster;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.C2594h1;
import com.applovin.impl.C2648m5;
import com.applovin.impl.adview.C2523l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import okhttp3.logging.HttpLoggingInterceptor;
import org.json.JSONObject;

/* renamed from: qP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C12732qP1 implements ListenerSet.Event, M82, InterfaceC13009s50, Pp2, InterfaceC9418Oe0, QueueThreadExceptionHandler, HttpLoggingInterceptor.Logger {

    /* renamed from: b */
    public static final C12732qP1 f55504b = new C12732qP1(10);

    /* renamed from: c */
    public static final C12732qP1 f55505c = new C12732qP1(11);

    /* renamed from: d */
    public static final C12732qP1 f55506d = new C12732qP1(12);

    /* renamed from: e */
    public static final C12732qP1 f55507e = new C12732qP1(13);

    /* renamed from: f */
    public static final C12732qP1 f55508f = new C12732qP1(14);

    /* renamed from: a */
    public final /* synthetic */ int f55509a;

    public /* synthetic */ C12732qP1(int i) {
        this.f55509a = i;
    }

    @Override // p000.Pp2
    /* renamed from: a */
    public Md2 mo5711a(C8380wd c8380wd) {
        return new Md2(c8380wd, C13415ud1.f58569a);
    }

    @Override // p000.InterfaceC9418Oe0
    public Object apply(Object obj) {
        Iterator it;
        Uu2 uu2;
        Uu2 uu22;
        C7876pE c7876pE;
        Vu2 vu2;
        long j;
        long j2;
        C7876pE c7876pE2;
        boolean z;
        C2523l m14288n;
        C2594h1 m14281h;
        Map m14286l;
        JSONObject m11908f;
        String m11909g;
        JSONObject m11904b;
        JSONObject m11906d;
        Double m11907e;
        switch (this.f55509a) {
            case 19:
                List list = (List) obj;
                if (list == null) {
                    return null;
                }
                List list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    C12492ov2 c12492ov2 = (C12492ov2) it2.next();
                    ArrayList arrayList2 = c12492ov2.f54429q;
                    Vu2 vu22 = c12492ov2.f54414b;
                    C8093sJ c8093sJ = !arrayList2.isEmpty() ? (C8093sJ) arrayList2.get(0) : C8093sJ.f56878c;
                    UUID fromString = UUID.fromString(c12492ov2.f54413a);
                    AbstractC10379bz0.m10864p(fromString, "fromString(id)");
                    HashSet hashSet = new HashSet(c12492ov2.f54428p);
                    C8093sJ c8093sJ2 = c12492ov2.f54415c;
                    AbstractC10379bz0.m10864p(c8093sJ, ReactProgressBarViewManager.PROP_PROGRESS);
                    int i = c12492ov2.f54420h;
                    int i2 = c12492ov2.f54425m;
                    C7876pE c7876pE3 = c12492ov2.f54419g;
                    ArrayList arrayList3 = arrayList;
                    long j3 = c12492ov2.f54416d;
                    long j4 = c12492ov2.f54417e;
                    if (j4 != 0) {
                        it = it2;
                        uu2 = new Uu2(j4, c12492ov2.f54418f);
                    } else {
                        it = it2;
                        uu2 = null;
                    }
                    Vu2 vu23 = Vu2.f16571a;
                    if (vu22 == vu23) {
                        String str = C12655pv2.f55185x;
                        if (vu22 != vu23 || i <= 0) {
                            c7876pE2 = c7876pE3;
                            z = false;
                        } else {
                            c7876pE2 = c7876pE3;
                            z = true;
                        }
                        vu2 = vu22;
                        uu22 = uu2;
                        c7876pE = c7876pE2;
                        j2 = AbstractC12163mv2.m32554a(z, i, c12492ov2.f54421i, c12492ov2.f54422j, c12492ov2.f54423k, c12492ov2.f54424l, j4 != 0, j3, c12492ov2.f54418f, j4, c12492ov2.f54426n);
                        j = j3;
                    } else {
                        uu22 = uu2;
                        c7876pE = c7876pE3;
                        vu2 = vu22;
                        j = j3;
                        j2 = Long.MAX_VALUE;
                    }
                    arrayList3.add(new Wu2(fromString, vu2, hashSet, c8093sJ2, c8093sJ, i, i2, c7876pE, j, uu22, j2, c12492ov2.f54427o));
                    arrayList = arrayList3;
                    it2 = it;
                }
                return arrayList;
            case 20:
            case 21:
            default:
                m11907e = AbstractC2546c3.m11907e((C2648m5) obj);
                return m11907e;
            case 22:
                m14288n = AbstractC2770b.m14288n((C2648m5) obj);
                return m14288n;
            case 23:
                m14281h = AbstractC2770b.m14281h((C2648m5) obj);
                return m14281h;
            case 24:
                m14286l = AbstractC2770b.m14286l((C2648m5) obj);
                return m14286l;
            case 25:
                m11908f = AbstractC2546c3.m11908f((C2648m5) obj);
                return m11908f;
            case 26:
                m11909g = AbstractC2546c3.m11909g((C2648m5) obj);
                return m11909g;
            case 27:
                m11904b = AbstractC2546c3.m11904b((C2648m5) obj);
                return m11904b;
            case 28:
                m11906d = AbstractC2546c3.m11906d((C2648m5) obj);
                return m11906d;
        }
    }

    @Override // p000.InterfaceC13009s50
    /* renamed from: e */
    public InterfaceC12354o50[] mo3197e() {
        switch (this.f55509a) {
            case 16:
                TimestampAdjuster timestampAdjuster = new TimestampAdjuster(0L);
                C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
                return new InterfaceC12354o50[]{new C10158af2(1, 1, C1162RP.f13097b, timestampAdjuster, new C7888pQ(0, C11081gG1.f45491e))};
            default:
                return new InterfaceC12354o50[]{new C10521cr2()};
        }
    }

    @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
    public void handleException(Exception exc) {
        throw new RuntimeException(exc);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }

    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public void log(String str) {
        EDebug.m27038l(str);
    }
}
