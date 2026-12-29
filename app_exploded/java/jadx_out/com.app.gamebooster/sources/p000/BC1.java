package p000;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.EventDispatcher;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class BC1 implements TextWatcher {

    /* renamed from: a */
    public final C13155sz1 f912a;

    /* renamed from: b */
    public final EventDispatcher f913b;

    /* renamed from: c */
    public final int f914c;

    /* renamed from: d */
    public String f915d;

    public BC1(S92 s92, C13155sz1 c13155sz1) {
        AbstractC10379bz0.m10865q(s92, "reactContext");
        this.f912a = c13155sz1;
        this.f913b = LV1.m4412z(s92, c13155sz1.getId());
        this.f914c = LV1.m4349E(s92);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        AbstractC10379bz0.m10865q(editable, "s");
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        AbstractC10379bz0.m10865q(charSequence, "s");
        this.f915d = charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        AbstractC10379bz0.m10865q(charSequence, "s");
        C13155sz1 c13155sz1 = this.f912a;
        if (c13155sz1.getDisableTextDiffing$ReactAndroid_release()) {
            return;
        }
        if (i3 == 0 && i2 == 0) {
            return;
        }
        String substring = charSequence.toString().substring(i, i + i3);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        String str = this.f915d;
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String substring2 = str.substring(i, i + i2);
        AbstractC10379bz0.m10864p(substring2, "substring(...)");
        if (i3 == i2 && substring.equals(substring2)) {
            return;
        }
        InterfaceC13159t02 stateWrapper = c13155sz1.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            int i4 = c13155sz1.f57476l + 1;
            c13155sz1.f57476l = i4;
            writableNativeMap.putInt("mostRecentEventCount", i4);
            writableNativeMap.putInt("opaqueCacheId", c13155sz1.getId());
            stateWrapper.updateState(writableNativeMap);
        }
        EventDispatcher eventDispatcher = this.f913b;
        if (eventDispatcher != null) {
            int id = c13155sz1.getId();
            String obj = charSequence.toString();
            int i5 = c13155sz1.f57476l + 1;
            c13155sz1.f57476l = i5;
            eventDispatcher.mo85g(new C13194tC1(this.f914c, id, obj, i5));
        }
    }
}
