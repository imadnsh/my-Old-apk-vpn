package p000;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.AbstractC1905q;

/* renamed from: dp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10677dp1 extends AbstractC1898j {

    /* renamed from: i */
    public final String[] f43648i;

    /* renamed from: j */
    public final float[] f43649j;

    /* renamed from: k */
    public int f43650k;

    /* renamed from: l */
    public final /* synthetic */ C12307np1 f43651l;

    public C10677dp1(C12307np1 c12307np1, String[] strArr, float[] fArr) {
        this.f43651l = c12307np1;
        this.f43648i = strArr;
        this.f43649j = fArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final int getItemCount() {
        return this.f43648i.length;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final void onBindViewHolder(AbstractC1905q abstractC1905q, final int i) {
        C11329hp1 c11329hp1 = (C11329hp1) abstractC1905q;
        String[] strArr = this.f43648i;
        if (i < strArr.length) {
            c11329hp1.f46615b.setText(strArr[i]);
        }
        if (i == this.f43650k) {
            c11329hp1.itemView.setSelected(true);
            c11329hp1.f46616c.setVisibility(0);
        } else {
            c11329hp1.itemView.setSelected(false);
            c11329hp1.f46616c.setVisibility(4);
        }
        c11329hp1.itemView.setOnClickListener(new View.OnClickListener() { // from class: cp1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10677dp1 c10677dp1 = C10677dp1.this;
                C12307np1 c12307np1 = c10677dp1.f43651l;
                int i2 = c10677dp1.f43650k;
                int i3 = i;
                if (i3 != i2) {
                    c12307np1.setPlaybackSpeed(c10677dp1.f43649j[i3]);
                }
                c12307np1.f53508k.dismiss();
            }
        });
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final AbstractC1905q onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C11329hp1(LayoutInflater.from(this.f43651l.getContext()).inflate(2131558752, viewGroup, false));
    }
}
