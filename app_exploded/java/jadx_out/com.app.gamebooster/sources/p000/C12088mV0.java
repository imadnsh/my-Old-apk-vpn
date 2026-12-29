package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Util;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactRawTextManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.ReactVirtualTextViewManager;
import com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Pair;

/* renamed from: mV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C12088mV0 implements Provider, InterfaceC13009s50, ZX0, Nd2, InterfaceC14266zq0, InterfaceC12820qw1, UIConstantsProviderBinding.DefaultEventTypesProvider, InterfaceC8372wV, InterfaceC14025yK1, Consumer {

    /* renamed from: a */
    public final /* synthetic */ int f52492a;

    public /* synthetic */ C12088mV0(int i) {
        this.f52492a = i;
    }

    @Override // p000.InterfaceC14266zq0
    /* renamed from: a */
    public boolean mo3195a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((C11906lL1) obj).f51501b.release();
    }

    @Override // p000.Nd2
    public Object apply(Object obj) {
        switch (this.f52492a) {
            case 18:
                return ((MessagingClientEventExtension) obj).toByteArray();
            default:
                Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rawQuery.moveToNext()) {
                        C0495HS m8248a = C1572Xk.m8248a();
                        m8248a.m3168R(rawQuery.getString(1));
                        m8248a.f5795c = AbstractC10686ds1.m28931b(rawQuery.getInt(2));
                        String string = rawQuery.getString(3);
                        m8248a.f5794b = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(m8248a.m3183l());
                    }
                    return arrayList;
                } finally {
                    rawQuery.close();
                }
        }
    }

    @Override // p000.InterfaceC8372wV
    /* renamed from: c */
    public double mo5718c(double d) {
        return d;
    }

    @Override // p000.InterfaceC13009s50
    /* renamed from: e */
    public InterfaceC12354o50[] mo3197e() {
        int i = this.f52492a;
        C1162RP c1162rp = C1162RP.f13097b;
        switch (i) {
            case 15:
                return new InterfaceC12354o50[]{new ZW0(2, c1162rp)};
            case 20:
                return new InterfaceC12354o50[]{new C13816x21(16, c1162rp)};
            case 21:
                return new InterfaceC12354o50[]{new C14228zd1()};
            default:
                return new InterfaceC12354o50[]{new C11510iv1()};
        }
    }

    @Override // p000.ZX0
    /* renamed from: f */
    public int mo7958f(Object obj) {
        NX0 nx0 = (NX0) obj;
        switch (this.f52492a) {
            case 16:
                String str = nx0.f10236a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (Util.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return nx0.f10236a.startsWith("OMX.google") ? 1 : 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.inject.Provider
    public Object get() {
        switch (this.f52492a) {
            case 0:
                return new ReactSafeAreaViewManager();
            case 1:
                return new ReactScrollViewManager(null, 1, 0 == true ? 1 : 0);
            case 2:
                return new ReactSwitchManager();
            case 3:
                return new SwipeRefreshLayoutManager();
            case 4:
                return new FrescoBasedReactTextInlineImageViewManager(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            case 5:
                return new ReactImageManager(null, null, null, 7, null);
            case 6:
                return new ReactDrawerLayoutManager();
            case 7:
                return new ReactModalHostManager();
            case 8:
                return new ReactRawTextManager();
            case 9:
                return new ReactTextInputManager();
            case 10:
                int i = 1;
                return ((JA1) AbstractC1676ZI.f19141f).enablePreparedTextLayout() ? new PreparedLayoutTextViewManager(null, i, 0 == true ? 1 : 0) : new ReactTextViewManager(0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
            case 11:
                return new ReactViewManager();
            case 12:
                return new ReactVirtualTextViewManager();
            case 13:
                return new ReactUnimplementedViewManager();
            case 14:
                return new ReactHorizontalScrollViewManager(null, 1, 0 == true ? 1 : 0);
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            default:
                return new RNGestureHandlerButtonViewManager();
            case 24:
                return new RNGestureHandlerRootViewManager();
        }
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.DefaultEventTypesProvider
    public NativeMap getDefaultEventTypes() {
        C11066gA1 c11066gA1 = ReactInstance.f26829h;
        WritableNativeMap makeNativeMap = Arguments.makeNativeMap((Map<String, Object>) AbstractC10949fW0.m29437j0(new Pair("bubblingEventTypes", Ih2.f6538a), new Pair("directEventTypes", Ih2.f6539b)));
        AbstractC10379bz0.m10864p(makeNativeMap, "makeNativeMap(...)");
        return makeNativeMap;
    }
}
