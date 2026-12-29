package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.media3.common.PlaybackException;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Tc2 implements InterfaceC10839ep0, InterfaceC9810Vl0 {

    /* renamed from: m */
    public static final C1304a f14846m = new C1304a(null);

    /* renamed from: n */
    public static int f14847n = -99;

    /* renamed from: o */
    public static Class f14848o;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f14849a;

    /* renamed from: b */
    public final InterfaceC8790Co0 f14850b;

    /* renamed from: c */
    public final InterfaceC9976Yn0 f14851c;

    /* renamed from: d */
    public final C7875pD f14852d;

    /* renamed from: e */
    public final C9280Lq0 f14853e;

    /* renamed from: f */
    public Uc2 f14854f;

    /* renamed from: g */
    public Object f14855g;

    /* renamed from: h */
    public Method f14856h;

    /* renamed from: i */
    public Method f14857i;

    /* renamed from: j */
    public final ArrayList f14858j;

    /* renamed from: k */
    public boolean f14859k;

    /* renamed from: l */
    public boolean f14860l;

    /* renamed from: Tc2$a */
    public static final class C1304a {
        public /* synthetic */ C1304a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static final Method m7037a(C1304a c1304a, Class cls) {
            c1304a.getClass();
            AbstractC10379bz0.m10862n(cls);
            Method[] methods = cls.getMethods();
            AbstractC10379bz0.m10864p(methods, "getMethods(...)");
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 4 && AbstractC10379bz0.m10859k(parameterTypes[0], Integer.TYPE) && AbstractC10379bz0.m10859k(parameterTypes[1], String.class) && AbstractC10379bz0.m10859k(parameterTypes[2], String.class) && AbstractC10379bz0.m10859k(parameterTypes[3], String.class)) {
                    return method;
                }
            }
            return null;
        }

        /* renamed from: b */
        public static final Method m7038b(C1304a c1304a, Class cls) {
            c1304a.getClass();
            AbstractC10379bz0.m10862n(cls);
            Method[] methods = cls.getMethods();
            AbstractC10379bz0.m10864p(methods, "getMethods(...)");
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?> returnType = method.getReturnType();
                if (parameterTypes.length == 4 && AbstractC10379bz0.m10859k(parameterTypes[0], Integer.TYPE) && AbstractC10379bz0.m10859k(parameterTypes[1], String.class) && AbstractC10379bz0.m10859k(parameterTypes[2], String.class) && AbstractC10379bz0.m10859k(parameterTypes[3], Bundle.class) && AbstractC10379bz0.m10859k(returnType, Bundle.class)) {
                    return method;
                }
            }
            return null;
        }

        private C1304a() {
        }
    }

    public Tc2(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC8790Co0 interfaceC8790Co0, InterfaceC9976Yn0 interfaceC9976Yn0, C7875pD c7875pD, C9280Lq0 c9280Lq0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "_prefs");
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "_operationRepo");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        this.f14849a = interfaceC9864Wl0;
        this.f14850b = interfaceC8790Co0;
        this.f14851c = interfaceC9976Yn0;
        this.f14852d = c7875pD;
        this.f14853e = c9280Lq0;
        this.f14858j = new ArrayList();
        this.f14859k = true;
    }

    /* renamed from: a */
    public final void m7035a(ArrayList arrayList, ArrayList arrayList2) {
        InterfaceC8790Co0 interfaceC8790Co0 = this.f14850b;
        ArrayList arrayList3 = this.f14858j;
        C9280Lq0 c9280Lq0 = this.f14853e;
        try {
            if (this.f14857i == null) {
                Method m7038b = C1304a.m7038b(f14846m, f14848o);
                this.f14857i = m7038b;
                AbstractC10379bz0.m10862n(m7038b);
                m7038b.setAccessible(true);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
            Method method = this.f14857i;
            AbstractC10379bz0.m10862n(method);
            Object obj = this.f14855g;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f14849a).f38468e;
            AbstractC10379bz0.m10862n(context);
            Object invoke = method.invoke(obj, 3, context.getPackageName(), "inapp", bundle);
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle2 = (Bundle) invoke;
            if (bundle2.getInt("RESPONSE_CODE") == 0) {
                ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AbstractC10379bz0.m10862n(stringArrayList);
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = new JSONObject(it.next());
                    String string = jSONObject.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    String string2 = jSONObject.getString("price_currency_code");
                    BigDecimal divide = new BigDecimal(jSONObject.getString("price_amount_micros")).divide(new BigDecimal(PlaybackException.CUSTOM_ERROR_CODE_BASE));
                    AbstractC10379bz0.m10864p(divide, "divide(...)");
                    AbstractC10379bz0.m10862n(string);
                    AbstractC10379bz0.m10862n(string2);
                    linkedHashMap.put(string, new C11673jv1(string, string2, divide));
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (linkedHashMap.containsKey(str)) {
                        Object obj2 = linkedHashMap.get(str);
                        AbstractC10379bz0.m10862n(obj2);
                        arrayList4.add(obj2);
                    }
                }
                if (arrayList4.isEmpty()) {
                    return;
                }
                H02.m2946u(this.f14851c, new Zc2(((C7791oD) this.f14852d.m32482a()).getAppId(), ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId(), this.f14859k, new BigDecimal(0), arrayList4));
                arrayList3.addAll(arrayList2);
                ((C11987lr1) interfaceC8790Co0).m32329e(arrayList3.toString(), "GTPlayerPurchases", "purchaseTokens");
                ((C11987lr1) interfaceC8790Co0).m32329e(Boolean.TRUE, "GTPlayerPurchases", "ExistingPurchases");
                this.f14859k = false;
                this.f14860l = false;
            }
        } catch (Throwable th) {
            PS0.m5640g("Failed to track IAP purchases", th);
        }
    }

    /* renamed from: b */
    public final void m7036b() {
        if (this.f14854f != null) {
            if (this.f14855g == null || this.f14860l) {
                return;
            }
            new Thread(new RunnableC10740eA1(this, 25)).start();
            return;
        }
        Uc2 uc2 = new Uc2(this);
        this.f14854f = uc2;
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage("com.android.vending");
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f14849a).f38468e;
        AbstractC10379bz0.m10862n(context);
        context.getApplicationContext().bindService(intent, uc2, 1);
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: g */
    public final void mo3149g() {
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
        m7036b();
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        InterfaceC8790Co0 interfaceC8790Co0 = this.f14850b;
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f14849a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context);
        f14846m.getClass();
        if (f14847n == -99) {
            f14847n = context.checkCallingOrSelfPermission("com.android.vending.BILLING");
        }
        try {
            if (f14847n == 0) {
                f14848o = Class.forName("com.android.vending.billing.IInAppBillingService");
            }
            if (f14847n == 0) {
                try {
                    JSONArray jSONArray = new JSONArray(((C11987lr1) interfaceC8790Co0).m32327c("GTPlayerPurchases", "purchaseTokens", "[]"));
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        this.f14858j.add(jSONArray.get(i).toString());
                    }
                    boolean z = jSONArray.length() == 0;
                    this.f14859k = z;
                    if (z) {
                        Boolean m32326b = ((C11987lr1) interfaceC8790Co0).m32326b("GTPlayerPurchases", "ExistingPurchases", Boolean.TRUE);
                        AbstractC10379bz0.m10862n(m32326b);
                        this.f14859k = m32326b.booleanValue();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                viewTreeObserverOnGlobalLayoutListenerC5477a.m24992b(this);
                m7036b();
            }
        } catch (Throwable unused) {
            f14847n = 0;
        }
    }
}
