package p000;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;

/* renamed from: Pe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1043Pe implements DL1 {

    /* renamed from: a */
    public final /* synthetic */ int f11728a;

    /* renamed from: b */
    public final Object f11729b;

    public C1043Pe(EL1 el1) {
        this.f11728a = 1;
        this.f11729b = new LinkedHashSet();
        el1.m1859c("androidx.savedstate.Restarter", this);
    }

    @Override // p000.DL1
    /* renamed from: a */
    public final Bundle mo155a() {
        switch (this.f11728a) {
            case 0:
                Bundle bundle = new Bundle();
                ((AppCompatActivity) this.f11729b).m9374g().getClass();
                return bundle;
            default:
                Bundle m29569i = C10987fk0.m29569i((Pair[]) Arrays.copyOf(new Pair[0], 0));
                List m34825u1 = AbstractC8207tz.m34825u1((LinkedHashSet) this.f11729b);
                m29569i.putStringArrayList("classes_to_restore", m34825u1 instanceof ArrayList ? (ArrayList) m34825u1 : new ArrayList<>(m34825u1));
                return m29569i;
        }
    }

    public C1043Pe(AppCompatActivity appCompatActivity) {
        this.f11728a = 0;
        this.f11729b = appCompatActivity;
    }
}
