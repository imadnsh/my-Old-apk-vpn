package p000;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.Player;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.AbstractC1905q;

/* renamed from: gp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11166gp1 extends AbstractC1898j {

    /* renamed from: i */
    public final String[] f45854i;

    /* renamed from: j */
    public final String[] f45855j;

    /* renamed from: k */
    public final Drawable[] f45856k;

    /* renamed from: l */
    public final /* synthetic */ C12307np1 f45857l;

    public C11166gp1(C12307np1 c12307np1, String[] strArr, Drawable[] drawableArr) {
        this.f45857l = c12307np1;
        this.f45854i = strArr;
        this.f45855j = new String[strArr.length];
        this.f45856k = drawableArr;
    }

    /* renamed from: a */
    public final boolean m29843a(int i) {
        C12307np1 c12307np1 = this.f45857l;
        Player player = c12307np1.f53507j0;
        if (player == null) {
            return false;
        }
        if (i == 0) {
            return player.isCommandAvailable(13);
        }
        if (i != 1) {
            return true;
        }
        return player.isCommandAvailable(30) && c12307np1.f53507j0.isCommandAvailable(29);
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final int getItemCount() {
        return this.f45854i.length;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final void onBindViewHolder(AbstractC1905q abstractC1905q, int i) {
        C11003fp1 c11003fp1 = (C11003fp1) abstractC1905q;
        if (m29843a(i)) {
            c11003fp1.itemView.setLayoutParams(new AE1(-1, -2));
        } else {
            c11003fp1.itemView.setLayoutParams(new AE1(0, 0));
        }
        TextView textView = c11003fp1.f45216b;
        ImageView imageView = c11003fp1.f45218d;
        TextView textView2 = c11003fp1.f45217c;
        textView.setText(this.f45854i[i]);
        String str = this.f45855j[i];
        if (str == null) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(str);
        }
        Drawable drawable = this.f45856k[i];
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final AbstractC1905q onCreateViewHolder(ViewGroup viewGroup, int i) {
        C12307np1 c12307np1 = this.f45857l;
        return new C11003fp1(c12307np1, LayoutInflater.from(c12307np1.getContext()).inflate(2131558751, viewGroup, false));
    }
}
