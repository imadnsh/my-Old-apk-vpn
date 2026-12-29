package p000;

import com.app.gamebooster.MainApplication;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.UIManagerProvider;
import io.sentry.react.expo.C7326a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VA1 extends AbstractC8366wP {

    /* renamed from: f */
    public static final /* synthetic */ int f16110f = 0;

    /* renamed from: c */
    public final C11762kV0 f16111c;

    /* renamed from: d */
    public final ArrayList f16112d;

    /* renamed from: e */
    public final C1969bi f16113e;

    public VA1(MainApplication mainApplication, C11762kV0 c11762kV0) {
        super(mainApplication);
        this.f16111c = c11762kV0;
        C13497v42 c13497v42 = D40.f2413b;
        List m33290r = AbstractC12586pY0.m33290r();
        ArrayList arrayList = new ArrayList();
        Iterator it = m33290r.iterator();
        while (it.hasNext()) {
            List mo7083a = ((InterfaceC9699Tj1) it.next()).mo7083a();
            AbstractC10379bz0.m10864p(mo7083a, "createReactNativeHostHandlers(...)");
            AbstractC8539yz.m36252x0(mo7083a, arrayList);
        }
        this.f16112d = arrayList;
        this.f16113e = new C1969bi(0);
    }

    @Override // p000.UA1
    /* renamed from: b */
    public final boolean mo7288b() {
        this.f16111c.getClass();
        return true;
    }

    @Override // p000.UA1
    /* renamed from: c */
    public final TA1 mo7289c() {
        this.f16111c.getClass();
        return new TA1(0);
    }

    @Override // p000.UA1
    public final C12207nA1 createReactInstanceManager() {
        boolean mo7290d = mo7290d();
        ArrayList arrayList = this.f16112d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C7326a) it.next()).getClass();
        }
        C12207nA1 createReactInstanceManager = super.createReactInstanceManager();
        AbstractC10379bz0.m10864p(createReactInstanceManager, "createReactInstanceManager(...)");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((C7326a) it2.next()).getClass();
        }
        createReactInstanceManager.f52988r.add(new H40(this, mo7290d, 1));
        Field declaredField = UA1.class.getDeclaredField("mReactInstanceManager");
        declaredField.setAccessible(true);
        declaredField.set(this.f16111c, createReactInstanceManager);
        return createReactInstanceManager;
    }

    @Override // p000.UA1
    /* renamed from: d */
    public final boolean mo7290d() {
        Boolean bool = (Boolean) AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(this.f16112d), new SB0(27)));
        if (bool != null) {
            return bool.booleanValue();
        }
        this.f16111c.getClass();
        return false;
    }

    /* renamed from: g */
    public final Object m7591g(String str) {
        C1969bi c1969bi = this.f16113e;
        Method method = (Method) c1969bi.get(str);
        if (method == null) {
            method = UA1.class.getDeclaredMethod(str, null);
            method.setAccessible(true);
            c1969bi.put(str, method);
        }
        return method.invoke(this.f16111c, null);
    }

    @Override // p000.UA1
    public final String getBundleAssetName() {
        String str = (String) AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(this.f16112d), new WA1(this, 1)));
        return str == null ? (String) m7591g("getBundleAssetName") : str;
    }

    @Override // p000.UA1
    public final InterfaceC0697KS getDevSupportManagerFactory() {
        InterfaceC0697KS interfaceC0697KS = (InterfaceC0697KS) AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(this.f16112d), new SB0(26)));
        return interfaceC0697KS == null ? (InterfaceC0697KS) m7591g("getDevSupportManagerFactory") : interfaceC0697KS;
    }

    @Override // p000.UA1
    public final String getJSBundleFile() {
        String str = (String) AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(this.f16112d), new WA1(this, 0)));
        return str == null ? (String) m7591g("getJSBundleFile") : str;
    }

    @Override // p000.UA1
    public final String getJSMainModuleName() {
        return (String) m7591g("getJSMainModuleName");
    }

    @Override // p000.UA1
    public final JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        JavaScriptExecutorFactory javaScriptExecutorFactory = (JavaScriptExecutorFactory) AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(this.f16112d), new SB0(28)));
        return javaScriptExecutorFactory == null ? (JavaScriptExecutorFactory) m7591g("getJavaScriptExecutorFactory") : javaScriptExecutorFactory;
    }

    @Override // p000.UA1
    public final List getPackages() {
        return (List) m7591g("getPackages");
    }

    @Override // p000.AbstractC8366wP, p000.UA1
    public final AbstractC12702qB1 getReactPackageTurboModuleManagerDelegateBuilder() {
        return (AbstractC12702qB1) m7591g("getReactPackageTurboModuleManagerDelegateBuilder");
    }

    @Override // p000.UA1
    public final SE1 getRedBoxHandler() {
        if (m7591g("getRedBoxHandler") == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // p000.AbstractC8366wP, p000.UA1
    public final UIManagerProvider getUIManagerProvider() {
        return (UIManagerProvider) m7591g("getUIManagerProvider");
    }
}
