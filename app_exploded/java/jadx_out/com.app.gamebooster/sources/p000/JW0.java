package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JW0 extends View.BaseSavedState {
    public static final Parcelable.Creator<JW0> CREATOR = new C0533I3(28);

    /* renamed from: a */
    public int f7198a;

    public final String toString() {
        StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" CheckedState=");
        int i = this.f7198a;
        return AbstractC0804Lz.m4595l(i != 1 ? i != 2 ? "unchecked" : ReactProgressBarViewManager.PROP_INDETERMINATE : "checked", "}", sb);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Integer.valueOf(this.f7198a));
    }
}
