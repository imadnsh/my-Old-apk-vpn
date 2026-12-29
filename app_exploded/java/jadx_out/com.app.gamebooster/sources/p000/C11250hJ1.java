package p000;

import android.R;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.work.impl.WorkDatabase_Impl;
import com.app.gamebooster.MainActivity;
import io.sentry.AbstractC6855S1;
import io.sentry.InterfaceC7262p0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: hJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C11250hJ1 implements InterfaceC0232DV, X22, InterfaceC13470uv2, Nw2, InterfaceC12866rB2 {

    /* renamed from: a */
    public Object f46215a;

    /* renamed from: b */
    public final Object f46216b;

    public C11250hJ1(C12555pI1 c12555pI1) {
        this.f46216b = c12555pI1;
    }

    /* renamed from: c */
    public static C10651dg2 m30025c(List list) {
        return list.isEmpty() ? C10651dg2.f43523c : new C10651dg2(list);
    }

    @Override // p000.X22
    /* renamed from: I */
    public int mo66I() {
        return 1;
    }

    @Override // p000.Nw2
    /* renamed from: a */
    public void mo1236a(String str) {
        ((Dh2) this.f46215a).mo1236a(str);
        ((C11686jz2) this.f46216b).mo5075a();
    }

    @Override // p000.InterfaceC0232DV
    /* renamed from: b */
    public void mo1522b() {
        C12547pE1 c12547pE1 = (C12547pE1) this.f46215a;
        synchronized (c12547pE1) {
            c12547pE1.f54660c = c12547pE1.f54658a.length;
        }
    }

    /* renamed from: d */
    public void mo30026d() {
        View rootView = ((ViewGroup) ((MainActivity) this.f46215a).findViewById(R.id.content)).getRootView();
        ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
        if (viewGroup != null) {
            viewGroup.addView((ViewGroup) ((C13497v42) this.f46216b).getValue());
        }
    }

    /* renamed from: e */
    public void m30027e(String str, String str2, Function1 function1) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) ((Q71) this.f46216b).f12243a;
        YT1 yt1 = new YT1(this, str, str2);
        function1.invoke(yt1);
        String str3 = (String) this.f46215a;
        ArrayList arrayList = yt1.f18592b;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).f51157a);
        }
        String str4 = (String) yt1.f18593c.f51157a;
        AbstractC10379bz0.m10865q(str4, "ret");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('(');
        sb.append(AbstractC8207tz.m34802X0(arrayList2, "", null, null, OF1.f10750i, 30));
        sb.append(')');
        if (str4.length() > 1) {
            str4 = AbstractC9327Mm1.m4803j(';', "L", str4);
        }
        sb.append(str4);
        String sb2 = sb.toString();
        AbstractC10379bz0.m10865q(str3, "internalName");
        AbstractC10379bz0.m10865q(sb2, "jvmDescriptor");
        String str5 = str3 + FilenameUtils.EXTENSION_SEPARATOR + sb2;
        C13262tg2 c13262tg2 = (C13262tg2) yt1.f18593c.f51158b;
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((C13262tg2) ((Pair) it2.next()).f51158b);
        }
        linkedHashMap.put(str5, new C9497Pq1(c13262tg2, arrayList3, yt1.f18591a));
    }

    @Override // p000.InterfaceC0232DV
    /* renamed from: g */
    public void mo1523g(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap) {
        IOException iOException = ((I20) this.f46216b).f6161b;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            interfaceC0655Jo.mo3905b(bitmap);
            throw iOException;
        }
    }

    /* renamed from: h */
    public int m30028h(String str) {
        int i;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f46215a;
        AbstractC10379bz0.m10865q(concurrentHashMap, "<this>");
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(str);
                if (num2 != null) {
                    i = num2.intValue();
                } else {
                    int andIncrement = ((AtomicInteger) this.f46216b).getAndIncrement();
                    concurrentHashMap.putIfAbsent(str, Integer.valueOf(andIncrement));
                    i = andIncrement;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    /* renamed from: i */
    public ViewGroup mo30029i() {
        return (ViewGroup) ((C13497v42) this.f46216b).getValue();
    }

    /* renamed from: j */
    public ArrayList m30030j(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f46215a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkTagDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            m35348e.mo30087a0(1);
        } else {
            m35348e.mo30084J(1, str);
        }
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            ArrayList arrayList = new ArrayList(m34696Q.getCount());
            while (m34696Q.moveToNext()) {
                arrayList.add(m34696Q.isNull(0) ? null : m34696Q.getString(0));
            }
            return arrayList;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* renamed from: k */
    public void mo30031k() {
        ViewParent parent = mo30029i().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(mo30029i());
        }
    }

    /* renamed from: l */
    public int m30032l(int i) {
        TypedValue typedValue = new TypedValue();
        ((C8290vF) this.f46215a).getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: m */
    public void m30033m(VideoSize videoSize) {
        Handler handler = (Handler) this.f46215a;
        if (handler != null) {
            handler.post(new QI1(27, this, videoSize));
        }
    }

    @Override // p000.Nw2
    /* renamed from: n */
    public void mo1250n(Location location) {
        ((Dh2) this.f46215a).mo1250n(location);
        ((C11686jz2) this.f46216b).mo5075a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x03b3, code lost:
    
        r0.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0119, code lost:
    
        if (")".equals(p000.C13135ss2.m34451b(r11, r6)) == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31, types: [int] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // p000.X22
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo67r(byte[] r21, int r22, int r23, p000.W22 r24, androidx.media3.common.util.Consumer r25) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11250hJ1.mo67r(byte[], int, int, W22, androidx.media3.common.util.Consumer):void");
    }

    @Override // p000.InterfaceC12866rB2
    public Object zza() {
        return new C12869rC2(((C7437iw) ((Dh2) this.f46215a).f2856a).f49648a, (C13521vC2) ((InterfaceC12866rB2) this.f46216b).zza());
    }

    public /* synthetic */ C11250hJ1(Object obj, Object obj2) {
        this.f46215a = obj;
        this.f46216b = obj2;
    }

    public C11250hJ1(WorkDatabase_Impl workDatabase_Impl) {
        this.f46215a = workDatabase_Impl;
        this.f46216b = new C6759iR(workDatabase_Impl, false, 6);
        new K42(workDatabase_Impl, 19);
    }

    public C11250hJ1(C11686jz2 c11686jz2, Dh2 dh2) {
        this.f46216b = c11686jz2;
        this.f46215a = dh2;
    }

    public C11250hJ1(MainActivity mainActivity) {
        this.f46215a = mainActivity;
        this.f46216b = AbstractC13019s81.m34078U(new C7684ma(this, 26));
    }

    public C11250hJ1(int i) {
        switch (i) {
            case 5:
                this.f46215a = new ConcurrentHashMap();
                this.f46216b = new AtomicInteger(0);
                break;
            case 6:
            default:
                this.f46215a = new LinkedHashMap();
                this.f46216b = new LinkedHashMap();
                break;
            case 7:
                this.f46215a = new ParsableByteArray();
                this.f46216b = new C13135ss2();
                break;
        }
    }

    public C11250hJ1(Handler handler, InterfaceC10835en2 interfaceC10835en2) {
        this.f46215a = (Handler) Assertions.checkNotNull(handler);
        this.f46216b = interfaceC10835en2;
    }

    public C11250hJ1(Q71 q71, String str) {
        AbstractC10379bz0.m10865q(str, "className");
        this.f46216b = q71;
        this.f46215a = str;
    }
}
