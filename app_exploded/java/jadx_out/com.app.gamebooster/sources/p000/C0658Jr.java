package p000;

import android.os.Bundle;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.Label;
import androidx.media3.common.MediaItem;
import androidx.media3.common.StreamKey;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.Tracks;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Clock;

/* renamed from: Jr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0658Jr implements InterfaceC8824De0 {

    /* renamed from: a */
    public final /* synthetic */ int f7456a;

    public /* synthetic */ C0658Jr(int i) {
        this.f7456a = i;
    }

    @Override // p000.InterfaceC8824De0
    public final Object apply(Object obj) {
        switch (this.f7456a) {
            case 0:
                return ((InterfaceC12354o50) obj).mo8383e().getClass().getSimpleName();
            case 1:
                return ((Cue) obj).toSerializableBundle();
            case 2:
                return Cue.fromBundle((Bundle) obj);
            case 3:
                return ((Cue) obj).toBinderBasedBundle();
            case 4:
                long j = ((C1346UH) obj).f15308b;
                if (j == C1848C.TIME_UNSET) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 5:
                Vc2 vc2 = (Vc2) obj;
                vc2.getClass();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList(Vc2.f16374e, BundleCollectionUtil.toBundleArrayList(vc2.f16376b, new C0658Jr(22)));
                return bundle;
            case 6:
                obj.getClass();
                throw new ClassCastException();
            case 7:
                return new C1483WM((Clock) obj);
            case 8:
                return Label.fromBundle((Bundle) obj);
            case 9:
                return ((Label) obj).toBundle();
            case 10:
                C9268Lk0 c9268Lk0 = (C9268Lk0) obj;
                c9268Lk0.m4496u();
                return AbstractC12315ns0.m32843q(AbstractC10216az0.m10502J(c9268Lk0.f8877I.f16376b, new C0658Jr(23)));
            case 11:
                return ((StreamKey) obj).toBundle();
            case 12:
                return ((MediaItem.SubtitleConfiguration) obj).toBundle();
            case 13:
                return StreamKey.fromBundle((Bundle) obj);
            case 14:
                return MediaItem.SubtitleConfiguration.fromBundle((Bundle) obj);
            case 15:
                return Long.valueOf(((C1346UH) obj).f15308b);
            case 16:
                return Long.valueOf(((C1346UH) obj).f15309c);
            case 17:
                return AbstractC12315ns0.m32843q(AbstractC10216az0.m10502J(((InterfaceC12094mY0) obj).mo5010m().f16376b, new C0658Jr(23)));
            case 18:
                return (Pc2) obj;
            case 19:
                return Timeline.Window.fromBundle((Bundle) obj);
            case 20:
                return Timeline.Period.fromBundle((Bundle) obj);
            case 21:
                return Format.fromBundle((Bundle) obj);
            case 22:
                return ((TrackGroup) obj).toBundle();
            case 23:
                return Integer.valueOf(((TrackGroup) obj).type);
            case 24:
                return ((TrackSelectionOverride) obj).toBundle();
            case 25:
                return TrackSelectionOverride.fromBundle((Bundle) obj);
            case 26:
                return ((Tracks.Group) obj).toBundle();
            default:
                return Tracks.Group.fromBundle((Bundle) obj);
        }
    }
}
