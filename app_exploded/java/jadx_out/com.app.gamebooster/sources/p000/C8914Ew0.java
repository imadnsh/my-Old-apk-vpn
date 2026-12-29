package p000;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: Ew0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8914Ew0 extends InputConnectionWrapper {

    /* renamed from: a */
    public final /* synthetic */ C7647m f3832a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8914Ew0(InputConnection inputConnection, C7647m c7647m) {
        super(inputConnection, false);
        this.f3832a = c7647m;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Bundle bundle2;
        InterfaceC1216SE interfaceC1216SE;
        T41 t41 = inputContentInfo == null ? null : new T41(new C0941O5(inputContentInfo, 18), 15);
        C8115sf c8115sf = (C8115sf) this.f3832a.f52007b;
        if ((i & 1) != 0) {
            try {
                ((InputContentInfo) ((C0941O5) t41.f14375b).f10640b).requestPermission();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((C0941O5) t41.f14375b).f10640b;
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e) {
                AbstractC6925S.m30742A("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
            }
        } else {
            bundle2 = bundle;
        }
        InputContentInfo inputContentInfo3 = (InputContentInfo) ((C0941O5) t41.f14375b).f10640b;
        ClipData clipData = new ClipData(inputContentInfo3.getDescription(), new ClipData.Item(inputContentInfo3.getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC1216SE = new C0941O5(clipData, 2);
        } else {
            C1279TE c1279te = new C1279TE();
            c1279te.f14589b = clipData;
            c1279te.f14590c = 2;
            interfaceC1216SE = c1279te;
        }
        interfaceC1216SE.mo5150a(inputContentInfo3.getLinkUri());
        interfaceC1216SE.setExtras(bundle2);
        if (AbstractC13935xn2.m35853m(c8115sf, interfaceC1216SE.build()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
