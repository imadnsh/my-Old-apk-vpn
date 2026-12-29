package p000;

import android.os.Build;
import android.view.View;
import com.app.gamebooster.MainActivity;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QU1 implements InterfaceC0873N3, InterfaceC12628pm2, Hx2 {

    /* renamed from: a */
    public Object f12499a;

    public /* synthetic */ QU1(Object obj) {
        this.f12499a = obj;
    }

    @Override // p000.InterfaceC12628pm2, p000.InterfaceC12136mm2
    /* renamed from: a */
    public boolean mo5002a() {
        ((RQ1) this.f12499a).getClass();
        return false;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: b */
    public long mo5003b(AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return ((RQ1) this.f12499a).mo5003b(abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
    }

    /* renamed from: c */
    public JSONObject m6043c(View view) {
        int[] iArr = (int[]) this.f12499a;
        if (view == null) {
            return Wx2.m8087a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(iArr);
        return Wx2.m8087a(iArr[0], iArr[1], width, height);
    }

    /* renamed from: d */
    public C8803Cu1 m6044d(int i) {
        return (C8803Cu1) ((List) this.f12499a).get(i);
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: l */
    public AbstractC7902pd mo6045l(AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return ((RQ1) this.f12499a).mo6045l(abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: q */
    public AbstractC7902pd mo251q(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return ((RQ1) this.f12499a).mo251q(j, abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: t */
    public AbstractC7902pd mo254t(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return ((RQ1) this.f12499a).mo254t(j, abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
    }

    public QU1(C9127Iu1 c9127Iu1) {
        AbstractC10379bz0.m10865q(c9127Iu1, "typeTable");
        List list = c9127Iu1.f6682c;
        if ((c9127Iu1.f6681b & 1) == 1) {
            int i = c9127Iu1.f6683d;
            AbstractC10379bz0.m10864p(list, "getTypeList(...)");
            List list2 = list;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    Uv2.m7523p0();
                    throw null;
                }
                C8803Cu1 c8803Cu1 = (C8803Cu1) obj;
                if (i2 >= i) {
                    c8803Cu1.getClass();
                    C8749Bu1 m1414p = C8803Cu1.m1414p(c8803Cu1);
                    m1414p.f1389d |= 2;
                    m1414p.f1391f = true;
                    c8803Cu1 = m1414p.m923e();
                    if (!c8803Cu1.isInitialized()) {
                        throw new UninitializedMessageException();
                    }
                }
                arrayList.add(c8803Cu1);
                i2 = i3;
            }
            list = arrayList;
        }
        AbstractC10379bz0.m10864p(list, "run(...)");
        this.f12499a = list;
    }

    @Override // p000.Hx2
    /* renamed from: a */
    public void mo1237a(boolean z) {
        EDebug.m27038l("AkamaiTest::UDP test finished!");
        C6773ig c6773ig = (C6773ig) this.f12499a;
        C6773ig.m30352a(c6773ig, (Qy2) c6773ig.f47237c);
    }

    public QU1(MainActivity mainActivity) {
        C11250hJ1 c11250hJ1;
        if (Build.VERSION.SDK_INT >= 31) {
            c11250hJ1 = new C13239tY1(mainActivity);
        } else {
            c11250hJ1 = new C11250hJ1(mainActivity);
        }
        c11250hJ1.mo30026d();
        this.f12499a = c11250hJ1;
    }
}
