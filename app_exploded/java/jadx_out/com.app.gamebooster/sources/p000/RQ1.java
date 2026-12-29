package p000;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.android.play.core.hsdp.service.HsdpShimActivity;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.safedk.android.utils.Logger;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RQ1 implements J42, InterfaceC12628pm2, C50, InterfaceC11511iv2, InterfaceC12786ql0 {

    /* renamed from: e */
    public static int f13108e = -1;

    /* renamed from: a */
    public final Object f13109a;

    /* renamed from: b */
    public Object f13110b;

    /* renamed from: c */
    public Object f13111c;

    /* renamed from: d */
    public Object f13112d;

    public /* synthetic */ RQ1(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f13109a = obj;
        this.f13110b = obj2;
        this.f13111c = obj3;
        this.f13112d = obj4;
    }

    /* renamed from: n */
    public static boolean m6382n(String str, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (AbstractC13814x12.m35631y0(lowerCase, (String) it.next(), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public static ArrayList m6383o(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
            arrayList2.add(lowerCase);
        }
        return arrayList2;
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m6384xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: b */
    public long mo5003b(AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        int mo32239b = abstractC7902pd.mo32239b();
        long j = 0;
        for (int i = 0; i < mo32239b; i++) {
            j = Math.max(j, ((InterfaceC7970qd) this.f13109a).get(i).mo32153e(abstractC7902pd.mo32238a(i), abstractC7902pd2.mo32238a(i), abstractC7902pd3.mo32238a(i)));
        }
        return j;
    }

    /* renamed from: c */
    public void m6385c(String str) {
        K42 k42 = (K42) this.f13111c;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f13109a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkProgressDao") : null;
        workDatabase_Impl.assertNotSuspendingTransaction();
        A32 m2469a = k42.m2469a();
        if (str == null) {
            m2469a.mo30087a0(1);
        } else {
            m2469a.mo30084J(1, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            m2469a.mo76n();
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
        }
    }

    /* renamed from: d */
    public void m6386d() {
        K42 k42 = (K42) this.f13112d;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f13109a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkProgressDao") : null;
        workDatabase_Impl.assertNotSuspendingTransaction();
        A32 m2469a = k42.m2469a();
        workDatabase_Impl.beginTransaction();
        try {
            m2469a.mo76n();
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
        }
    }

    /* renamed from: e */
    public C12679q32 m6387e(AbstractC0939O3 abstractC0939O3) {
        ArrayList arrayList = (ArrayList) this.f13111c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C12679q32 c12679q32 = (C12679q32) arrayList.get(i);
            if (c12679q32 != null && c12679q32.f55287b == abstractC0939O3) {
                return c12679q32;
            }
        }
        C12679q32 c12679q322 = new C12679q32((Context) this.f13110b, abstractC0939O3);
        arrayList.add(c12679q322);
        return c12679q322;
    }

    /* renamed from: f */
    public I42 m6388f(Tu2 tu2) {
        String str = tu2.f15078a;
        int i = tu2.f15079b;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f13109a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        I42 i42 = null;
        String string = null;
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.SystemIdInfoDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            m35348e.mo30087a0(1);
        } else {
            m35348e.mo30084J(1, str);
        }
        m35348e.mo30085R(2, i);
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            int m34329E = AbstractC13100sh0.m34329E(m34696Q, "work_spec_id");
            int m34329E2 = AbstractC13100sh0.m34329E(m34696Q, "generation");
            int m34329E3 = AbstractC13100sh0.m34329E(m34696Q, "system_id");
            if (m34696Q.moveToFirst()) {
                if (!m34696Q.isNull(m34329E)) {
                    string = m34696Q.getString(m34329E);
                }
                i42 = new I42(string, m34696Q.getInt(m34329E2), m34696Q.getInt(m34329E3));
            }
            return i42;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* renamed from: g */
    public AbstractC12305no2 m6389g(String str, XD0 xd0) {
        AbstractC12305no2 abstractC12305no2;
        AbstractC12305no2 create;
        AbstractC10379bz0.m10865q(xd0, "modelClass");
        AbstractC10379bz0.m10865q(str, "key");
        synchronized (((C10084a91) this.f13112d)) {
            try {
                C13286to2 c13286to2 = (C13286to2) this.f13109a;
                c13286to2.getClass();
                abstractC12305no2 = (AbstractC12305no2) c13286to2.f58010a.get(str);
                if (xd0.mo8166g(abstractC12305no2)) {
                    InterfaceC12960ro2 interfaceC12960ro2 = (InterfaceC12960ro2) this.f13110b;
                    if (interfaceC12960ro2 instanceof IL1) {
                        IL1 il1 = (IL1) interfaceC12960ro2;
                        AbstractC10379bz0.m10862n(abstractC12305no2);
                        il1.getClass();
                        HN0 hn0 = il1.f6328d;
                        if (hn0 != null) {
                            EL1 el1 = il1.f6329e;
                            AbstractC10379bz0.m10862n(el1);
                            LV1.m4385i(abstractC12305no2, el1, hn0);
                        }
                    }
                    AbstractC10379bz0.m10863o(abstractC12305no2, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    C11697k31 c11697k31 = new C11697k31((AbstractC8161tH) this.f13111c);
                    c11697k31.f57637a.put(AbstractC10216az0.f21598e, str);
                    InterfaceC12960ro2 interfaceC12960ro22 = (InterfaceC12960ro2) this.f13110b;
                    AbstractC10379bz0.m10865q(interfaceC12960ro22, "factory");
                    try {
                        try {
                            create = interfaceC12960ro22.create(xd0, c11697k31);
                        } catch (AbstractMethodError unused) {
                            create = interfaceC12960ro22.create(AbstractC13019s81.m34065H(xd0), c11697k31);
                        }
                    } catch (AbstractMethodError unused2) {
                        create = interfaceC12960ro22.create(AbstractC13019s81.m34065H(xd0));
                    }
                    abstractC12305no2 = create;
                    C13286to2 c13286to22 = (C13286to2) this.f13109a;
                    c13286to22.getClass();
                    AbstractC10379bz0.m10865q(abstractC12305no2, "viewModel");
                    AbstractC12305no2 abstractC12305no22 = (AbstractC12305no2) c13286to22.f58010a.put(str, abstractC12305no2);
                    if (abstractC12305no22 != null) {
                        abstractC12305no22.clear$lifecycle_viewmodel_release();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC12305no2;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new Xu2((Executor) ((Provider) this.f13109a).get(), (H20) ((Provider) this.f13110b).get(), (C10252bB0) ((C12555pI1) this.f13111c).get(), (InterfaceC13334u42) ((Provider) this.f13112d).get());
    }

    /* renamed from: h */
    public void m6390h(C11348hv2 c11348hv2) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f13109a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkProgressDao") : null;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((C6759iR) this.f13110b).m33125q(c11348hv2);
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
        }
    }

    /* renamed from: j */
    public void m6391j(I42 i42) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f13109a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.SystemIdInfoDao") : null;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((C6759iR) this.f13110b).m33125q(i42);
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
        }
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: l */
    public AbstractC7902pd mo6045l(AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        if (((AbstractC7902pd) this.f13112d) == null) {
            this.f13112d = abstractC7902pd3.mo32240c();
        }
        AbstractC7902pd abstractC7902pd4 = (AbstractC7902pd) this.f13112d;
        if (abstractC7902pd4 == null) {
            AbstractC10379bz0.m10851d0("endVelocityVector");
            throw null;
        }
        int mo32239b = abstractC7902pd4.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            AbstractC7902pd abstractC7902pd5 = (AbstractC7902pd) this.f13112d;
            if (abstractC7902pd5 == null) {
                AbstractC10379bz0.m10851d0("endVelocityVector");
                throw null;
            }
            abstractC7902pd5.mo32242e(((InterfaceC7970qd) this.f13109a).get(i).mo32150b(abstractC7902pd.mo32238a(i), abstractC7902pd2.mo32238a(i), abstractC7902pd3.mo32238a(i)), i);
        }
        AbstractC7902pd abstractC7902pd6 = (AbstractC7902pd) this.f13112d;
        if (abstractC7902pd6 != null) {
            return abstractC7902pd6;
        }
        AbstractC10379bz0.m10851d0("endVelocityVector");
        throw null;
    }

    /* renamed from: m */
    public boolean m6392m(InterfaceC10161ag2 interfaceC10161ag2) {
        AbstractC10379bz0.m10865q(interfaceC10161ag2, "descriptor");
        if (AbstractC10379bz0.m10859k((InterfaceC10161ag2) this.f13110b, interfaceC10161ag2)) {
            return true;
        }
        RQ1 rq1 = (RQ1) this.f13109a;
        return rq1 != null ? rq1.m6392m(interfaceC10161ag2) : false;
    }

    @Override // p000.InterfaceC12786ql0
    public void onAffordanceEnded() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // p000.InterfaceC12786ql0
    public void onAffordanceStarted() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // p000.InterfaceC12786ql0
    public void onDeepLinkStarted() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // p000.InterfaceC12786ql0
    public void onDismissed(Bundle bundle) {
        HsdpShimActivity hsdpShimActivity = (HsdpShimActivity) this.f13112d;
        if (Log.isLoggable("HsdpShimActivity", 4)) {
            Log.i("HsdpShimActivity", "HSDP service based UI dismissed. hasBeenShown=" + hsdpShimActivity.f27297b);
        }
        boolean z = bundle.getBoolean("dldpRedirect", false);
        if (!hsdpShimActivity.f27297b && !z) {
            Log.i("HsdpShimActivity", "Ignore dismiss before shown (likely temporary reuse cleanup)");
            return;
        }
        Log.i("HsdpShimActivity", "Finish the shim activity.");
        hsdpShimActivity.f27296a = null;
        hsdpShimActivity.finish();
    }

    @Override // p000.InterfaceC12786ql0
    public void onError(Bundle bundle) {
        AbstractC6925S.m30751h("HsdpShimActivity", "HSDP service based UI error: " + String.valueOf(bundle) + ". Finish the shim activity.");
        String str = (String) this.f13109a;
        String str2 = (String) this.f13110b;
        Map map = (Map) this.f13111c;
        HsdpShimActivity hsdpShimActivity = (HsdpShimActivity) this.f13112d;
        m6384xcc933c3a(hsdpShimActivity, Xo2.m8274c(str, str2, map), 0);
        hsdpShimActivity.f27296a = null;
        hsdpShimActivity.f27297b = false;
        hsdpShimActivity.finish();
    }

    @Override // p000.InterfaceC12786ql0
    public void onShown(Bundle bundle) {
        Log.i("HsdpShimActivity", "HSDP service based UI shown");
        ((HsdpShimActivity) this.f13112d).f27297b = true;
    }

    /* renamed from: p */
    public boolean m6393p(AbstractC0939O3 abstractC0939O3, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f13109a).onActionItemClicked(m6387e(abstractC0939O3), new MenuItemC14216zZ0((Context) this.f13110b, (InterfaceMenuItemC13331u32) menuItem));
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: q */
    public AbstractC7902pd mo251q(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        if (((AbstractC7902pd) this.f13111c) == null) {
            this.f13111c = abstractC7902pd3.mo32240c();
        }
        AbstractC7902pd abstractC7902pd4 = (AbstractC7902pd) this.f13111c;
        if (abstractC7902pd4 == null) {
            AbstractC10379bz0.m10851d0("velocityVector");
            throw null;
        }
        int mo32239b = abstractC7902pd4.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            AbstractC7902pd abstractC7902pd5 = (AbstractC7902pd) this.f13111c;
            if (abstractC7902pd5 == null) {
                AbstractC10379bz0.m10851d0("velocityVector");
                throw null;
            }
            abstractC7902pd5.mo32242e(((InterfaceC7970qd) this.f13109a).get(i).mo32152d(j, abstractC7902pd.mo32238a(i), abstractC7902pd2.mo32238a(i), abstractC7902pd3.mo32238a(i)), i);
        }
        AbstractC7902pd abstractC7902pd6 = (AbstractC7902pd) this.f13111c;
        if (abstractC7902pd6 != null) {
            return abstractC7902pd6;
        }
        AbstractC10379bz0.m10851d0("velocityVector");
        throw null;
    }

    /* renamed from: r */
    public boolean m6394r(AbstractC0939O3 abstractC0939O3, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f13109a;
        C12679q32 m6387e = m6387e(abstractC0939O3);
        C10456cU1 c10456cU1 = (C10456cU1) this.f13112d;
        Menu menu2 = (Menu) c10456cU1.get(menu);
        if (menu2 == null) {
            menu2 = new MZ0((Context) this.f13110b, (MenuC12588pZ0) menu);
            c10456cU1.put(menu, menu2);
        }
        return callback.onCreateActionMode(m6387e, menu2);
    }

    /* renamed from: s */
    public void m6395s() {
        int itemCount;
        C14213zX1 c14213zX1 = (C14213zX1) this.f13110b;
        C13340u62 c13340u62 = (C13340u62) this.f13109a;
        Go2 go2 = (Go2) this.f13112d;
        int i = R.id.accessibilityActionPageLeft;
        AbstractC13935xn2.m35854n(R.id.accessibilityActionPageLeft, go2);
        AbstractC13935xn2.m35850j(0, go2);
        AbstractC13935xn2.m35854n(R.id.accessibilityActionPageRight, go2);
        AbstractC13935xn2.m35850j(0, go2);
        AbstractC13935xn2.m35854n(R.id.accessibilityActionPageUp, go2);
        AbstractC13935xn2.m35850j(0, go2);
        AbstractC13935xn2.m35854n(R.id.accessibilityActionPageDown, go2);
        AbstractC13935xn2.m35850j(0, go2);
        if (go2.getAdapter() == null || (itemCount = go2.getAdapter().getItemCount()) == 0 || !go2.f5276r) {
            return;
        }
        if (go2.getOrientation() != 0) {
            if (go2.f5262d < itemCount - 1) {
                AbstractC13935xn2.m35855o(go2, new C1267T2(R.id.accessibilityActionPageDown, (String) null), c13340u62);
            }
            if (go2.f5262d > 0) {
                AbstractC13935xn2.m35855o(go2, new C1267T2(R.id.accessibilityActionPageUp, (String) null), c14213zX1);
                return;
            }
            return;
        }
        boolean z = go2.f5265g.m10410C() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (go2.f5262d < itemCount - 1) {
            AbstractC13935xn2.m35855o(go2, new C1267T2(i2, (String) null), c13340u62);
        }
        if (go2.f5262d > 0) {
            AbstractC13935xn2.m35855o(go2, new C1267T2(i, (String) null), c14213zX1);
        }
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: t */
    public AbstractC7902pd mo254t(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        if (((AbstractC7902pd) this.f13110b) == null) {
            this.f13110b = abstractC7902pd.mo32240c();
        }
        AbstractC7902pd abstractC7902pd4 = (AbstractC7902pd) this.f13110b;
        if (abstractC7902pd4 == null) {
            AbstractC10379bz0.m10851d0("valueVector");
            throw null;
        }
        int mo32239b = abstractC7902pd4.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            AbstractC7902pd abstractC7902pd5 = (AbstractC7902pd) this.f13110b;
            if (abstractC7902pd5 == null) {
                AbstractC10379bz0.m10851d0("valueVector");
                throw null;
            }
            abstractC7902pd5.mo32242e(((InterfaceC7970qd) this.f13109a).get(i).mo32151c(j, abstractC7902pd.mo32238a(i), abstractC7902pd2.mo32238a(i), abstractC7902pd3.mo32238a(i)), i);
        }
        AbstractC7902pd abstractC7902pd6 = (AbstractC7902pd) this.f13110b;
        if (abstractC7902pd6 != null) {
            return abstractC7902pd6;
        }
        AbstractC10379bz0.m10851d0("valueVector");
        throw null;
    }

    /* renamed from: u */
    public void m6396u(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        double m34148B = AbstractC13032sC2.m34148B(viewGroup.getWidth());
        double m34148B2 = AbstractC13032sC2.m34148B(viewGroup.getHeight());
        C1032PT c1032pt = new C1032PT(m34148B, m34148B2);
        if (c1032pt.equals((C1032PT) this.f13110b)) {
            return;
        }
        this.f13110b = c1032pt;
        S92 s92 = (S92) this.f13109a;
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("height", m34148B2);
        createMap.putDouble("width", m34148B);
        T92.m6943b(s92, "KeyboardController::windowDidResize", createMap);
    }

    public RQ1(HsdpShimActivity hsdpShimActivity, String str, String str2, HashMap hashMap) {
        this.f13109a = str;
        this.f13110b = str2;
        this.f13111c = hashMap;
        this.f13112d = hsdpShimActivity;
    }

    public RQ1(C8224uF c8224uF) {
        this.f13109a = c8224uF;
        C11037g02 m2690d = AbstractC8978Ga2.m2690d(Boolean.TRUE);
        this.f13110b = m2690d;
        this.f13111c = new C13360uD1(m2690d);
    }

    public RQ1(List list, List list2, List list3, List list4) {
        this.f13109a = m6383o(list);
        this.f13110b = m6383o(list2);
        this.f13111c = m6383o(list3);
        this.f13112d = m6383o(list4);
    }

    public RQ1(S92 s92) {
        this.f13109a = s92;
        this.f13110b = new C1032PT(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    public RQ1() {
        this.f13109a = new C1969bi(0);
        this.f13110b = new SparseArray();
        this.f13111c = new ST0((Object) null);
        this.f13112d = new C1969bi(0);
    }

    public RQ1(InterfaceC1218SG interfaceC1218SG, C8150t7 c8150t7, C8430xK c8430xK) {
        this.f13109a = interfaceC1218SG;
        this.f13110b = c8430xK;
        this.f13111c = AbstractC13426uh0.m34960a(Integer.MAX_VALUE, 6, null);
        this.f13112d = new Q71(5);
        ZA0 za0 = (ZA0) interfaceC1218SG.getCoroutineContext().get(V81.f16067h);
        if (za0 != null) {
            za0.mo8849A(new C6471e3(17, c8150t7, this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RQ1(WorkDatabase_Impl workDatabase_Impl, int i) {
        switch (i) {
            case 12:
                this.f13109a = workDatabase_Impl;
                this.f13110b = new C6759iR(workDatabase_Impl, false, 4);
                this.f13111c = new K42(workDatabase_Impl, 2);
                this.f13112d = new K42(workDatabase_Impl, 3);
                break;
            default:
                this.f13109a = workDatabase_Impl;
                this.f13110b = new C6759iR(workDatabase_Impl, false, 2);
                this.f13111c = new K42(workDatabase_Impl, 0 == true ? 1 : 0);
                this.f13112d = new K42(workDatabase_Impl, 1);
                break;
        }
    }

    public RQ1(C13286to2 c13286to2, InterfaceC12960ro2 interfaceC12960ro2, AbstractC8161tH abstractC8161tH) {
        AbstractC10379bz0.m10865q(c13286to2, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(interfaceC12960ro2, "factory");
        AbstractC10379bz0.m10865q(abstractC8161tH, "defaultExtras");
        this.f13109a = c13286to2;
        this.f13110b = interfaceC12960ro2;
        this.f13111c = abstractC8161tH;
        this.f13112d = new C10084a91();
    }

    public RQ1(Context context, ActionMode.Callback callback) {
        this.f13110b = context;
        this.f13109a = callback;
        this.f13111c = new ArrayList();
        this.f13112d = new C10456cU1(0);
    }

    public RQ1(InterfaceC7970qd interfaceC7970qd) {
        this.f13109a = interfaceC7970qd;
    }

    public RQ1(InterfaceC11877l90 interfaceC11877l90) {
        this(new GU1(interfaceC11877l90));
    }

    public RQ1(Go2 go2) {
        this.f13112d = go2;
        this.f13109a = new C13340u62(this);
        this.f13110b = new C14213zX1(this);
    }
}
