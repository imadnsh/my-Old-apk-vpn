package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MT1 {

    /* renamed from: a */
    public final List f9369a;

    public MT1(List list) {
        List list2 = list;
        this.f9369a = AbstractC8207tz.m34825u1(list2);
        if (list.isEmpty()) {
            throw new IllegalArgumentException("[RNScreens] At least one detent must be provided.");
        }
        if (list.size() > 3) {
            throw new IllegalArgumentException("[RNScreens] Maximum of 3 detents supported.");
        }
        if (list.size() == 1) {
            double doubleValue = ((Number) list.get(0)).doubleValue();
            if ((FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE > doubleValue || doubleValue > 1.0d) && doubleValue != -1.0d) {
                throw new IllegalArgumentException(("[RNScreens] Detent value must be within 0.0 and 1.0, or SHEET_FIT_TO_CONTENTS should be defined, got " + doubleValue + ".").toString());
            }
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            double doubleValue2 = ((Number) it.next()).doubleValue();
            if (FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE > doubleValue2 || doubleValue2 > 1.0d) {
                throw new IllegalArgumentException(("[RNScreens] Detent values must be within 0.0 and 1.0, got " + doubleValue2 + ".").toString());
            }
        }
        if (!list.equals(AbstractC8207tz.m34818n1(list2))) {
            throw new IllegalArgumentException("[RNScreens] Detents must be sorted in ascending order.");
        }
    }

    /* renamed from: d */
    public static int m4733d(DM1 dm1) {
        AbstractC10379bz0.m10865q(dm1, "screen");
        KM1 contentWrapper = dm1.getContentWrapper();
        if (contentWrapper == null) {
            return 0;
        }
        Integer valueOf = Integer.valueOf(contentWrapper.getHeight());
        if (!contentWrapper.isLaidOut() && contentWrapper.getHeight() <= 0 && contentWrapper.getWidth() <= 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    /* renamed from: a */
    public final int m4734a(int i, int i2, boolean z) {
        List list = this.f9369a;
        if (list.size() < 3) {
            throw new IllegalStateException("[RNScreens] At least 3 detents required for expandedOffsetFromTop.");
        }
        int doubleValue = (int) ((1 - ((Number) list.get(2)).doubleValue()) * i);
        if (z) {
            i2 = 0;
        }
        return doubleValue + i2;
    }

    /* renamed from: b */
    public final int m4735b(int i, int i2) {
        double doubleValue = ((Number) this.f9369a.get(i)).doubleValue();
        if (doubleValue != -1.0d) {
            return (int) (doubleValue * i2);
        }
        throw new IllegalArgumentException("[RNScreens] FIT_TO_CONTENTS is not supported by heightAt.");
    }

    /* renamed from: c */
    public final int m4736c(int i) {
        return m4735b(this.f9369a.size() - 1, i);
    }

    /* renamed from: e */
    public final int m4737e(int i) {
        int size = this.f9369a.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    throw new IllegalArgumentException(GD0.m2524f(size, "[RNScreens] Invalid detentCount/index combination ", i, " / "));
                }
                if (i == -1) {
                    return 5;
                }
                if (i == 0) {
                    return 4;
                }
                if (i == 1) {
                    return 6;
                }
                if (i != 2) {
                    throw new IllegalArgumentException(GD0.m2524f(size, "[RNScreens] Invalid detentCount/index combination ", i, " / "));
                }
            } else {
                if (i == -1) {
                    return 5;
                }
                if (i == 0) {
                    return 4;
                }
                if (i != 1) {
                    throw new IllegalArgumentException(GD0.m2524f(size, "[RNScreens] Invalid detentCount/index combination ", i, " / "));
                }
            }
        } else {
            if (i == -1) {
                return 5;
            }
            if (i != 0) {
                throw new IllegalArgumentException(GD0.m2524f(size, "[RNScreens] Invalid detentCount/index combination ", i, " / "));
            }
        }
        return 3;
    }
}
