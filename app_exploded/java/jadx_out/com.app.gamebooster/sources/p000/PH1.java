package p000;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.MenuItem;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.speedchecker.android.sdk.Public.EDebug;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PH1 implements KL1, InterfaceC8429xJ, IO1, InterfaceC11185gv2, Nw2, OnCompleteListener {

    /* renamed from: a */
    public Object f11464a;

    /* renamed from: b */
    public Object f11465b;

    public /* synthetic */ PH1(Object obj, Object obj2) {
        this.f11464a = obj;
        this.f11465b = obj2;
    }

    @Override // p000.Nw2
    /* renamed from: a */
    public void mo1236a(String str) {
        EDebug.m27038l("@ AkamaiTest::requestPeriodicLocation:onFailed(): " + str);
    }

    @Override // p000.IO1
    /* renamed from: b */
    public void mo1148b(TimestampAdjuster timestampAdjuster, InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
    }

    @Override // p000.InterfaceC8429xJ
    /* renamed from: c */
    public void mo4094c(Exception exc) {
        JX1 jx1 = (JX1) this.f11465b;
        U01 u01 = (U01) this.f11464a;
        U01 u012 = jx1.f7211f;
        if (u012 == null || u012 != u01) {
            return;
        }
        JX1 jx12 = (JX1) this.f11465b;
        U01 u013 = (U01) this.f11464a;
        RunnableC8496yM runnableC8496yM = jx12.f7207b;
        C8294vJ c8294vJ = jx12.f7212g;
        InterfaceC8493yJ interfaceC8493yJ = u013.f15134c;
        runnableC8496yM.mo3819c(c8294vJ, exc, interfaceC8493yJ, interfaceC8493yJ.mo2373e());
    }

    @Override // p000.KL1
    /* renamed from: d */
    public Object mo4111d(LL1 ll1, Object obj) {
        return ((Function2) this.f11464a).invoke(ll1, obj);
    }

    @Override // p000.KL1
    /* renamed from: e */
    public Object mo4112e(Object obj) {
        return ((Function1) this.f11465b).invoke(obj);
    }

    @Override // p000.InterfaceC8429xJ
    /* renamed from: f */
    public void mo4095f(Object obj) {
        JX1 jx1 = (JX1) this.f11465b;
        U01 u01 = (U01) this.f11464a;
        U01 u012 = jx1.f7211f;
        if (u012 == null || u012 != u01) {
            return;
        }
        JX1 jx12 = (JX1) this.f11465b;
        U01 u013 = (U01) this.f11464a;
        C7741nU c7741nU = jx12.f7206a.f59011p;
        if (obj != null && c7741nU.m32725a(u013.f15134c.mo2373e())) {
            jx12.f7210e = obj;
            jx12.f7207b.m36075l(2);
        } else {
            RunnableC8496yM runnableC8496yM = jx12.f7207b;
            KF0 kf0 = u013.f15132a;
            InterfaceC8493yJ interfaceC8493yJ = u013.f15134c;
            runnableC8496yM.mo3818a(kf0, obj, interfaceC8493yJ, interfaceC8493yJ.mo2373e(), jx12.f7212g);
        }
    }

    /* renamed from: g */
    public boolean m5580g(Tu2 tu2) {
        boolean containsKey;
        synchronized (this.f11464a) {
            containsKey = ((LinkedHashMap) this.f11465b).containsKey(tu2);
        }
        return containsKey;
    }

    /* renamed from: h */
    public synchronized List m5581h(String str) {
        List list;
        try {
            if (!((ArrayList) this.f11464a).contains(str)) {
                ((ArrayList) this.f11464a).add(str);
            }
            list = (List) ((HashMap) this.f11465b).get(str);
            if (list == null) {
                list = new ArrayList();
                ((HashMap) this.f11465b).put(str, list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return list;
    }

    /* renamed from: i */
    public synchronized ArrayList m5582i(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f11464a).iterator();
        while (it.hasNext()) {
            List<OH1> list = (List) ((HashMap) this.f11465b).get((String) it.next());
            if (list != null) {
                for (OH1 oh1 : list) {
                    if ((oh1.f10798a.isAssignableFrom(cls) && cls2.isAssignableFrom(oh1.f10799b)) && !arrayList.contains(oh1.f10799b)) {
                        arrayList.add(oh1.f10799b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public RZ1 m5583j(Tu2 tu2) {
        RZ1 rz1;
        synchronized (this.f11464a) {
            rz1 = (RZ1) ((LinkedHashMap) this.f11465b).remove(tu2);
        }
        return rz1;
    }

    /* renamed from: k */
    public List m5584k(String str) {
        List m34825u1;
        AbstractC10379bz0.m10865q(str, "workSpecId");
        synchronized (this.f11464a) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f11465b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (AbstractC10379bz0.m10859k(((Tu2) entry.getKey()).f15078a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.f11465b).remove((Tu2) it.next());
                }
                m34825u1 = AbstractC8207tz.m34825u1(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return m34825u1;
    }

    /* renamed from: l */
    public void m5585l(MenuItem menuItem, C12522p52 c12522p52) {
        AbstractC10379bz0.m10865q(menuItem, "menuItem");
        AbstractC10379bz0.m10865q(c12522p52, "tabsScreen");
        AbstractC10568d71 abstractC10568d71 = (AbstractC10568d71) ((C0858Mp) this.f11465b).findViewById(menuItem.getItemId());
        menuItem.setContentDescription(c12522p52.getTabBarItemAccessibilityLabel());
        abstractC10568d71.setTag(c12522p52.getTabBarItemTestID());
    }

    /* renamed from: m */
    public RZ1 m5586m(Tu2 tu2) {
        RZ1 rz1;
        synchronized (this.f11464a) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f11465b;
                Object obj = linkedHashMap.get(tu2);
                if (obj == null) {
                    obj = new RZ1(tu2);
                    linkedHashMap.put(tu2, obj);
                }
                rz1 = (RZ1) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rz1;
    }

    @Override // p000.Nw2
    /* renamed from: n */
    public void mo1250n(Location location) {
        ((C6773ig) this.f11465b).f47235a = location;
        if (location == null) {
            EDebug.m27038l("AkamaiTest::Can't get user location");
            ((C6773ig) this.f11465b).m30355c(true);
            return;
        }
        EDebug.m27038l("AkamaiTest::Got location");
        String string = ((Bundle) ((C6773ig) this.f11465b).f47242h).getString("protocol");
        if (string == null) {
            ((C6773ig) this.f11465b).m30355c(true);
            return;
        }
        if (string.contentEquals("UDP")) {
            C6773ig c6773ig = (C6773ig) this.f11465b;
            Context context = (Context) this.f11464a;
            EDebug.m27038l("AkamaiTest::startUDPTest()");
            Bundle bundle = (Bundle) c6773ig.f47242h;
            QU1 qu1 = new QU1(c6773ig);
            Qy2 qy2 = new Qy2();
            qy2.f12820d = true;
            qy2.f12826j = 10000;
            qy2.f12829m = 0;
            qy2.f12830n = 0;
            qy2.f12831o = 0;
            qy2.f12817a = qu1;
            if (bundle != null) {
                Context applicationContext = context.getApplicationContext();
                qy2.f12822f = bundle.getString("host", "us-east-1.nagatest.name");
                qy2.f12823g = bundle.getInt("port", 9999);
                int i = bundle.getInt("testDuration", 360);
                qy2.f12824h = i;
                int i2 = bundle.getInt("sleep", 25);
                qy2.f12825i = i2;
                qy2.f12821e = bundle.getShort("payloadLength", (short) 47);
                qy2.f12832p = bundle.getString("city", "");
                int i3 = i * 1000;
                qy2.f12833q = new C12990ry2[(i3 / i2) + 100];
                bundle.putInt("pingCount", 10 + i);
                bundle.putInt("pingDeadline", i3 + 10000);
                qy2.f12818b = new Iw2(applicationContext, bundle);
            }
            c6773ig.f47237c = qy2;
            qy2.start();
            C6773ig c6773ig2 = (C6773ig) this.f11465b;
            Thread thread = new Thread(new RunnableC1172RZ(6));
            c6773ig2.f47240f = thread;
            thread.start();
            return;
        }
        if (!string.contentEquals("TCP")) {
            EDebug.m27038l("@ AkamaiTest::Wrong protocol! Exit!");
            ((C6773ig) this.f11465b).m30355c(true);
            return;
        }
        C6773ig c6773ig3 = (C6773ig) this.f11465b;
        Context context2 = (Context) this.f11464a;
        EDebug.m27038l("AkamaiTest::startTCPTest()");
        Bundle bundle2 = (Bundle) c6773ig3.f47242h;
        CY1 cy1 = new CY1(c6773ig3);
        C12332nx2 c12332nx2 = new C12332nx2();
        c12332nx2.f53650d = true;
        c12332nx2.f53656j = 10000;
        c12332nx2.f53659m = null;
        c12332nx2.f53660n = 0;
        c12332nx2.f53661o = 0;
        c12332nx2.f53662p = 0;
        c12332nx2.f53647a = cy1;
        if (bundle2 != null) {
            Context applicationContext2 = context2.getApplicationContext();
            c12332nx2.f53651e = bundle2.getString("host", "us-east-1.nagatest.name");
            c12332nx2.f53652f = bundle2.getInt("port", 9999);
            int i4 = bundle2.getInt("testDuration", 120);
            c12332nx2.f53653g = i4;
            int i5 = bundle2.getInt("sleep", 200);
            c12332nx2.f53654h = i5;
            c12332nx2.f53655i = bundle2.getShort("payloadLength", (short) 47);
            if (bundle2.containsKey("tcpNoDelay")) {
                c12332nx2.f53659m = Boolean.valueOf(bundle2.getBoolean("tcpNoDelay", true));
            }
            c12332nx2.f53663q = bundle2.getString("city", "");
            int i6 = i4 * 1000;
            c12332nx2.f53664r = new C12990ry2[(i6 / i5) + 100];
            bundle2.putInt("pingCount", 10 + i4);
            bundle2.putInt("pingDeadline", i6 + 10000);
            c12332nx2.f53648b = new Iw2(applicationContext2, bundle2);
        }
        c6773ig3.f47238d = c12332nx2;
        c12332nx2.start();
        C6773ig c6773ig4 = (C6773ig) this.f11465b;
        Thread thread2 = new Thread(new RunnableC1172RZ(6));
        c6773ig4.f47240f = thread2;
        thread2.start();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        C13847xC2 c13847xC2 = (C13847xC2) this.f11464a;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f11465b;
        synchronized (c13847xC2.f60221f) {
            c13847xC2.f60220e.remove(taskCompletionSource);
        }
    }

    public /* synthetic */ PH1(boolean z, Object obj, Object obj2) {
        this.f11465b = obj;
        this.f11464a = obj2;
    }

    @Override // p000.IO1
    /* renamed from: a */
    public void mo1147a(ParsableByteArray parsableByteArray) {
        C10158af2 c10158af2 = (C10158af2) this.f11465b;
        SparseArray sparseArray = c10158af2.f20211i;
        ParsableBitArray parsableBitArray = (ParsableBitArray) this.f11464a;
        if (parsableByteArray.readUnsignedByte() == 0 && (parsableByteArray.readUnsignedByte() & 128) != 0) {
            parsableByteArray.skipBytes(6);
            int bytesLeft = parsableByteArray.bytesLeft() / 4;
            for (int i = 0; i < bytesLeft; i++) {
                parsableByteArray.readBytes(parsableBitArray, 4);
                int readBits = parsableBitArray.readBits(16);
                parsableBitArray.skipBits(3);
                if (readBits == 0) {
                    parsableBitArray.skipBits(13);
                } else {
                    int readBits2 = parsableBitArray.readBits(13);
                    if (sparseArray.get(readBits2) == null) {
                        sparseArray.put(readBits2, new JO1(new CK0(c10158af2, readBits2)));
                        c10158af2.f20217o++;
                    }
                }
            }
            if (c10158af2.f20203a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    public PH1(int i) {
        switch (i) {
            case 3:
                this.f11464a = new Object();
                this.f11465b = new LinkedHashMap();
                break;
            case 7:
                this.f11464a = new X31(new Reference[16]);
                this.f11465b = new ReferenceQueue();
                break;
            case 9:
                QU1 qu1 = new QU1();
                qu1.f12499a = new int[2];
                this.f11464a = qu1;
                this.f11465b = new C14213zX1(qu1);
                break;
            default:
                this.f11464a = new ArrayList();
                this.f11465b = new HashMap();
                break;
        }
    }
}
