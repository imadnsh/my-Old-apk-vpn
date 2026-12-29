package p000;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.AbstractC1905q;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Wv2 extends AbstractC1898j {

    /* renamed from: i */
    public final HW0 f17293i;

    public Wv2(HW0 hw0) {
        this.f17293i = hw0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final int getItemCount() {
        return this.f17293i.f5812c.f43683f;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final void onBindViewHolder(AbstractC1905q abstractC1905q, int i) {
        Vv2 vv2 = (Vv2) abstractC1905q;
        HW0 hw0 = this.f17293i;
        int i2 = hw0.f5812c.f43678a.f12154c + i;
        vv2.f16581b.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        TextView textView = vv2.f16581b;
        Context context = textView.getContext();
        textView.setContentDescription(Sk2.m6775b().get(1) == i2 ? String.format(context.getString(2131952078), Integer.valueOf(i2)) : String.format(context.getString(2131952079), Integer.valueOf(i2)));
        C9076Hw0 c9076Hw0 = hw0.f5815f;
        if (Sk2.m6775b().get(1) == i2) {
            Object obj = c9076Hw0.f6091c;
        } else {
            Object obj2 = c9076Hw0.f6090b;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final AbstractC1905q onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new Vv2((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(2131559119, viewGroup, false));
    }
}
