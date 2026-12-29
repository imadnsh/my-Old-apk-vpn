package p000;

import android.content.ComponentName;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.LinkedList;

/* renamed from: JI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0612JI extends AbstractServiceConnectionC1087QI {

    /* renamed from: b */
    public final ReactApplicationContext f7009b;

    /* renamed from: c */
    public String f7010c;

    /* renamed from: d */
    public final C9568Qz0 f7011d = new C9568Qz0(11);

    /* renamed from: e */
    public final C9568Qz0 f7012e = new C9568Qz0(11);

    public C0612JI(ReactApplicationContext reactApplicationContext) {
        this.f7009b = reactApplicationContext;
    }

    /* renamed from: a */
    public final void m3780a() {
        if (this.f7010c != null) {
            this.f7009b.unbindService(this);
        }
        this.f7010c = null;
        C9568Qz0 c9568Qz0 = this.f7011d;
        c9568Qz0.f12838b = null;
        ((LinkedList) c9568Qz0.f12837a).clear();
        C9568Qz0 c9568Qz02 = this.f7012e;
        c9568Qz02.f12838b = null;
        ((LinkedList) c9568Qz02.f12837a).clear();
    }

    /* renamed from: b */
    public final void m3781b(String str) {
        String str2 = this.f7010c;
        if (str2 != null && !str2.equals(str)) {
            m3780a();
        }
        if (str.equals(this.f7010c)) {
            return;
        }
        AbstractC0411GI.m2544a(this.f7009b, str, this);
        this.f7010c = str;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        AbstractC10379bz0.m10865q(componentName, "componentName");
        String packageName = componentName.getPackageName();
        AbstractC10379bz0.m10864p(packageName, "getPackageName(...)");
        if (AbstractC10379bz0.m10859k(packageName, this.f7010c)) {
            m3780a();
        }
    }

    @Override // p000.AbstractServiceConnectionC1087QI
    public final void onCustomTabsServiceConnected(ComponentName componentName, AbstractC0411GI abstractC0411GI) {
        AbstractC10379bz0.m10865q(componentName, "componentName");
        String packageName = componentName.getPackageName();
        AbstractC10379bz0.m10864p(packageName, "getPackageName(...)");
        if (packageName.equals(this.f7010c)) {
            this.f7011d.m6136F(abstractC0411GI);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC10379bz0.m10865q(componentName, "componentName");
        String packageName = componentName.getPackageName();
        AbstractC10379bz0.m10864p(packageName, "getPackageName(...)");
        if (AbstractC10379bz0.m10859k(packageName, this.f7010c)) {
            m3780a();
        }
    }
}
