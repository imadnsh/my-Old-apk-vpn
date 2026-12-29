package p000;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import kotlin.Pair;

/* renamed from: qA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12699qA1 implements LifecycleEventListener, ActivityEventListener {

    /* renamed from: a */
    public final WeakReference f55374a;

    public C12699qA1(C6709hg c6709hg) {
        this.f55374a = new WeakReference(c6709hg);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        AbstractC10379bz0.m10865q(activity, "activity");
        C6709hg c6709hg = (C6709hg) this.f55374a.get();
        if (c6709hg != null) {
            C6773ig c6773ig = (C6773ig) c6709hg.f46458i.f12837a;
            String str = (String) ((HashMap) c6773ig.f47236b).get(Integer.valueOf(i));
            if (str != null) {
                if (((HashMap) c6773ig.f47239e).get(str) != null) {
                    throw new ClassCastException();
                }
                if (((HashMap) c6773ig.f47238d).get(str) != null) {
                    throw new ClassCastException();
                }
                ((Bundle) c6773ig.f47242h).putParcelable(str, new C0204D4(i2, intent));
            }
            D11 d11 = c6709hg.f46451b.f55444c;
            A20 a20 = A20.f20g;
            C9147Jd1 c9147Jd1 = new C9147Jd1(i, i2, intent);
            d11.getClass();
            if (d11.m1433a(a20, activity, c9147Jd1)) {
                return;
            }
            Iterator it = d11.iterator();
            while (it.hasNext()) {
            }
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        C6709hg c6709hg = (C6709hg) this.f55374a.get();
        if (c6709hg != null) {
            Activity m30094a = c6709hg.m30094a();
            if (m30094a != null) {
                if (!(m30094a instanceof AppCompatActivity)) {
                    Activity m30094a2 = c6709hg.m30094a();
                    throw new IllegalStateException(AbstractC8323vk.m35202m("Current Activity is of incorrect class, expected AppCompatActivity, received ", m30094a2 != null ? m30094a2.getLocalClassName() : null).toString());
                }
                C9568Qz0 c9568Qz0 = c6709hg.f46458i;
                c9568Qz0.getClass();
                C6773ig c6773ig = (C6773ig) c9568Qz0.f12837a;
                c6773ig.getClass();
                C0495HS c0495hs = new C0495HS((AppCompatActivity) m30094a);
                ArrayList<String> arrayList = (ArrayList) c6773ig.f47241g;
                AbstractC10379bz0.m10865q(arrayList, "value");
                Bundle bundle = (Bundle) c0495hs.f5794b;
                bundle.putStringArrayList("launchedKeys", arrayList);
                HashMap hashMap = (HashMap) c6773ig.f47237c;
                AbstractC10379bz0.m10865q(hashMap, "value");
                Pair[] pairArr = (Pair[]) AbstractC10949fW0.m29445r0(hashMap).toArray(new Pair[0]);
                bundle.putBundle("keyToRequestCode", C10987fk0.m29569i((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
                HashMap hashMap2 = (HashMap) c6773ig.f47240f;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    if (((ArrayList) c6773ig.f47241g).contains((String) entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Pair[] pairArr2 = (Pair[]) AbstractC10949fW0.m29445r0(linkedHashMap).toArray(new Pair[0]);
                bundle.putBundle("keyToParamsForFallbackCallback", C10987fk0.m29569i((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length)));
                Bundle bundle2 = (Bundle) c6773ig.f47242h;
                AbstractC10379bz0.m10865q(bundle2, "value");
                bundle.putBundle("pendingResult", bundle2);
                Random random = (Random) c6773ig.f47235a;
                AbstractC10379bz0.m10865q(random, "value");
                bundle.putSerializable("random", random);
                SharedPreferences.Editor edit = ((SharedPreferences) c0495hs.f5793a).edit();
                Parcel obtain = Parcel.obtain();
                obtain.writeBundle(bundle);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                String encodeToString = Base64.encodeToString(marshall, 0);
                AbstractC10379bz0.m10864p(encodeToString, "encodeToString(...)");
                edit.putString("bundle", encodeToString);
                edit.putLong("expire", new Date().getTime() + 300000);
                edit.commit();
            }
            c6709hg.f46451b.f55444c.m1435d(A20.f18e);
            c6709hg.f46453d = true;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        C6709hg c6709hg = (C6709hg) this.f55374a.get();
        if (c6709hg != null) {
            c6709hg.f46451b.f55444c.m1435d(A20.f17d);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        C6709hg c6709hg = (C6709hg) this.f55374a.get();
        if (c6709hg != null) {
            C12722qK1 c12722qK1 = c6709hg.f46451b;
            Activity m30094a = c6709hg.m30094a();
            if (m30094a == null) {
                return;
            }
            if (!(m30094a instanceof AppCompatActivity)) {
                Activity m30094a2 = c6709hg.m30094a();
                throw new IllegalStateException(AbstractC8323vk.m35202m("Current Activity is of incorrect class, expected AppCompatActivity, received ", m30094a2 != null ? m30094a2.getLocalClassName() : null).toString());
            }
            if (c6709hg.f46453d) {
                c6709hg.f46453d = false;
                Iterator it = c12722qK1.f55444c.iterator();
                while (it.hasNext()) {
                    ((C13650w11) it.next()).f59470b.getClass();
                }
            }
            C9568Qz0 c9568Qz0 = c6709hg.f46458i;
            AppCompatActivity appCompatActivity = (AppCompatActivity) m30094a;
            c9568Qz0.getClass();
            C11197gz2 c11197gz2 = (C11197gz2) c9568Qz0.f12838b;
            c11197gz2.getClass();
            c11197gz2.f45980c = new WeakReference(appCompatActivity);
            appCompatActivity.runOnUiThread(new RunnableC7579l(9, c11197gz2, appCompatActivity));
            c12722qK1.f55444c.m1435d(A20.f16c);
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public final void onNewIntent(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        C6709hg c6709hg = (C6709hg) this.f55374a.get();
        if (c6709hg != null) {
            D11 d11 = c6709hg.f46451b.f55444c;
            A20 a20 = A20.f19f;
            d11.getClass();
            if (d11.m1433a(a20, intent, null)) {
                return;
            }
            Iterator it = d11.iterator();
            while (it.hasNext()) {
            }
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public final void onUserLeaveHint(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        C6709hg c6709hg = (C6709hg) this.f55374a.get();
        if (c6709hg != null) {
            c6709hg.f46451b.f55444c.m1435d(A20.f21h);
        }
    }
}
