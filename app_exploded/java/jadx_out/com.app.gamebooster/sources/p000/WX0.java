package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import androidx.media3.common.C1848C;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import com.facebook.react.bridge.UIManager;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.internal.CheckableImageButton;
import com.ironsource.C3585Qa;
import com.ironsource.C4929c3;
import com.ironsource.InterfaceC4967e3;
import com.qmdeve.blurview.widget.BlurSwitchButtonView;
import com.reactnativegooglesignin.RNGoogleSigninModule;
import com.speedchecker.android.sdk.Workers.PassiveWorker;
import expo.modules.storereview.RMTaskException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class WX0 implements ZX0, OnSuccessListener, Gh2, InterfaceC8396wt, InterfaceC4967e3, InterfaceC10671dn1, OnCompleteListener, BlurSwitchButtonView.OnCheckedChangeListener, Bh2, CO1, ListenerSet.Event, ListenerSet.IterationFinishedEvent, InterfaceC7643lw, Consumer, InterfaceC12035m71, Pj2, InterfaceC13171t42, EventListener.Factory {

    /* renamed from: a */
    public final /* synthetic */ int f17002a;

    /* renamed from: b */
    public final /* synthetic */ Object f17003b;

    public /* synthetic */ WX0(Object obj, int i) {
        this.f17002a = i;
        this.f17003b = obj;
    }

    @Override // com.ironsource.InterfaceC4967e3
    /* renamed from: a */
    public C4929c3 mo7957a(boolean z) {
        C4929c3 m19382a;
        m19382a = C3585Qa.m19382a((C3585Qa) this.f17003b, z);
        return m19382a;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f17002a) {
            case 21:
                T22 t22 = (T22) this.f17003b;
                C1346UH c1346uh = (C1346UH) obj;
                S22 s22 = new S22(c1346uh.f15308b, Z81.m8819v(c1346uh.f15307a, c1346uh.f15309c));
                t22.f14350c.add(s22);
                long j = t22.f14357j;
                if (j == C1848C.TIME_UNSET || c1346uh.f15308b >= j) {
                    t22.m6905d(s22);
                    break;
                }
                break;
            default:
                ((C11500is0) this.f17003b).m29208a((C1346UH) obj);
                break;
        }
    }

    @Override // p000.InterfaceC8396wt
    public Object attachCompleter(C8265ut c8265ut) {
        c8265ut.m35005a(new C13574vc0(101, Hs2.m3329b(((PassiveWorker) this.f17003b).getApplicationContext()), 0));
        return "Completer";
    }

    @Override // p000.Gh2
    /* renamed from: b */
    public String mo1579b(String str) {
        return ((UIManager) this.f17003b).resolveCustomDirectEventName(str);
    }

    @Override // p000.CO1
    /* renamed from: c */
    public boolean mo1176c() {
        C13545vO1.m35126k((C13545vO1) this.f17003b);
        return false;
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        EventListener m37016asFactory$lambda8;
        m37016asFactory$lambda8 = Util.m37016asFactory$lambda8((EventListener) this.f17003b, call);
        return m37016asFactory$lambda8;
    }

    @Override // p000.Bh2
    /* renamed from: d */
    public void mo717d(N61 n61) {
        C12401oN1 c12401oN1 = (C12401oN1) this.f17003b;
        if (n61 == null) {
            return;
        }
        View resolveView = n61.resolveView(c12401oN1.f44793a);
        if (resolveView instanceof HM1) {
            ((HM1) resolveView).m3075g();
        }
    }

    @Override // p000.InterfaceC7643lw
    /* renamed from: e */
    public void mo4877e() {
        CheckableImageButton checkableImageButton = ((LZ1) this.f17003b).f8753d;
        AbstractC14007yB2.m36024b0(checkableImageButton, checkableImageButton.getContentDescription());
    }

    @Override // p000.InterfaceC13171t42
    public Object execute() {
        SQLiteDatabase m150c;
        int i = this.f17002a;
        Object obj = this.f17003b;
        switch (i) {
            case 26:
                AK1 ak1 = (AK1) ((InterfaceC0998Ox) obj);
                ak1.getClass();
                int i2 = C1522Wx.f17314e;
                C1320Ts c1320Ts = new C1320Ts(11);
                c1320Ts.f15038b = null;
                c1320Ts.f15039c = new ArrayList();
                c1320Ts.f15041e = null;
                c1320Ts.f15040d = "";
                HashMap hashMap = new HashMap();
                m150c = ak1.m150c();
                m150c.beginTransaction();
                try {
                    C1522Wx c1522Wx = (C1522Wx) AK1.m148C(m150c.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new C1531X5(ak1, hashMap, c1320Ts, 13));
                    m150c.setTransactionSuccessful();
                    return c1522Wx;
                } finally {
                }
            case 27:
                AK1 ak12 = (AK1) ((H20) obj);
                long mo943b = ak12.f171b.mo943b() - ak12.f173d.f10413d;
                m150c = ak12.m150c();
                m150c.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(mo943b)};
                    Cursor rawQuery = m150c.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            ak12.m153i(rawQuery.getInt(0), VR0.MESSAGE_TOO_OLD, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = m150c.delete("events", "timestamp_ms < ?", strArr);
                    m150c.setTransactionSuccessful();
                    m150c.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
            default:
                AK1 ak13 = (AK1) ((C14250zk2) obj).f62007i;
                m150c = ak13.m150c();
                m150c.beginTransaction();
                try {
                    m150c.compileStatement("DELETE FROM log_event_dropped").execute();
                    m150c.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + ak13.f171b.mo943b()).execute();
                    m150c.setTransactionSuccessful();
                    return null;
                } finally {
                }
        }
    }

    @Override // p000.ZX0
    /* renamed from: f */
    public int mo7958f(Object obj) {
        Format format = (Format) this.f17003b;
        NX0 nx0 = (NX0) obj;
        String str = nx0.f10237b;
        return ((str.equals(format.sampleMimeType) || str.equals(AbstractC10137aY0.m9278b(format))) && nx0.m4997c(format, false)) ? 1 : 0;
    }

    /* renamed from: g */
    public void m7959g() {
        switch (this.f17002a) {
            case 17:
                C6471e3 c6471e3 = (C6471e3) this.f17003b;
                synchronized (VW1.f16303c) {
                    VW1.f16309i = AbstractC8207tz.m34807c1((Iterable) VW1.f16309i, c6471e3);
                }
                VW1.m7641a();
                return;
            default:
                Function2 function2 = (Function2) this.f17003b;
                synchronized (VW1.f16303c) {
                    VW1.f16308h = AbstractC8207tz.m34807c1((Iterable) VW1.f16308h, function2);
                }
                return;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f17002a) {
            case 14:
                ((Player.Listener) obj).onTracksChanged((Tracks) this.f17003b);
                break;
            default:
                ((Player.Listener) obj).onMediaMetadataChanged((MediaMetadata) this.f17003b);
                break;
        }
    }

    @Override // com.qmdeve.blurview.widget.BlurSwitchButtonView.OnCheckedChangeListener
    public void onCheckedChanged(boolean z) {
        C14165zA1 c14165zA1 = (C14165zA1) this.f17003b;
        if (c14165zA1.f61709c) {
            c14165zA1.setChecked(c14165zA1.f61708b, false);
            return;
        }
        if (c14165zA1.f61708b != z) {
            c14165zA1.f61708b = z;
            Function1 function1 = c14165zA1.f61707a;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f17002a) {
            case 10:
                ((RNGoogleSigninModule) this.f17003b).lambda$signInSilently$0(task);
                break;
            default:
                InterfaceC11830kt1 interfaceC11830kt1 = (InterfaceC11830kt1) this.f17003b;
                AbstractC10379bz0.m10865q(task, "result");
                if (!task.isSuccessful()) {
                    interfaceC11830kt1.mo8870f(new RMTaskException());
                    break;
                } else {
                    interfaceC11830kt1.resolve((Object) null);
                    break;
                }
        }
    }

    @Override // p000.InterfaceC10671dn1
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PermissionRequest permissionRequest;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        GeolocationPermissions.Callback callback;
        String str;
        AbstractC12002lw1 abstractC12002lw1 = (AbstractC12002lw1) this.f17003b;
        ArrayList arrayList5 = abstractC12002lw1.f51963i;
        abstractC12002lw1.f51962h = false;
        boolean z = false;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str2 = strArr[i2];
            boolean z2 = iArr[i2] == 0;
            if (str2.equals("android.permission.ACCESS_FINE_LOCATION") && (callback = abstractC12002lw1.f51960f) != null && (str = abstractC12002lw1.f51961g) != null) {
                if (z2) {
                    callback.invoke(str, true, false);
                } else {
                    callback.invoke(str, false, false);
                }
                abstractC12002lw1.f51960f = null;
                abstractC12002lw1.f51961g = null;
            }
            if (str2.equals("android.permission.RECORD_AUDIO")) {
                if (z2 && (arrayList4 = abstractC12002lw1.f51959e) != null) {
                    arrayList4.add("android.webkit.resource.AUDIO_CAPTURE");
                }
                z = true;
            }
            if (str2.equals("android.permission.CAMERA")) {
                if (z2 && (arrayList3 = abstractC12002lw1.f51959e) != null) {
                    arrayList3.add("android.webkit.resource.VIDEO_CAPTURE");
                }
                z = true;
            }
            if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (z2 && (arrayList2 = abstractC12002lw1.f51959e) != null) {
                    arrayList2.add("android.webkit.resource.PROTECTED_MEDIA_ID");
                }
                z = true;
            }
        }
        if (z && (permissionRequest = abstractC12002lw1.f51958d) != null && (arrayList = abstractC12002lw1.f51959e) != null) {
            permissionRequest.grant((String[]) arrayList.toArray(new String[0]));
            abstractC12002lw1.f51958d = null;
            abstractC12002lw1.f51959e = null;
        }
        if (arrayList5.isEmpty()) {
            return true;
        }
        abstractC12002lw1.m32341a(arrayList5);
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((Q51) this.f17003b).invoke(obj);
    }

    @Override // p000.Pj2
    /* renamed from: a */
    public Object mo1162a() {
        throw new IllegalArgumentException(AbstractC9327Mm1.m4809p((Class) this.f17003b, "Cannot allocate "));
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((SimpleBasePlayer) this.f17003b).lambda$new$0((Player.Listener) obj, flagSet);
    }
}
