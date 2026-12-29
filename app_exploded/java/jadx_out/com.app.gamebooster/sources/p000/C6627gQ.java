package p000;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: gQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6627gQ extends TrackSelectionParameters.Builder {

    /* renamed from: a */
    public boolean f45587a;

    /* renamed from: b */
    public boolean f45588b;

    /* renamed from: c */
    public boolean f45589c;

    /* renamed from: d */
    public boolean f45590d;

    /* renamed from: e */
    public boolean f45591e;

    /* renamed from: f */
    public boolean f45592f;

    /* renamed from: g */
    public boolean f45593g;

    /* renamed from: h */
    public final SparseArray f45594h;

    /* renamed from: i */
    public final SparseBooleanArray f45595i;

    public C6627gQ() {
        this.f45594h = new SparseArray();
        this.f45595i = new SparseBooleanArray();
        m29769a();
    }

    /* renamed from: a */
    public final void m29769a() {
        this.f45587a = true;
        this.f45588b = true;
        this.f45589c = true;
        this.f45590d = true;
        this.f45591e = true;
        this.f45592f = true;
        this.f45593g = true;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder addOverride(TrackSelectionOverride trackSelectionOverride) {
        super.addOverride(trackSelectionOverride);
        return this;
    }

    /* renamed from: b */
    public final void m29770b(TrackSelectionParameters trackSelectionParameters) {
        super.set(trackSelectionParameters);
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters build() {
        return new C6693hQ(this);
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder clearOverride(TrackGroup trackGroup) {
        super.clearOverride(trackGroup);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder clearOverrides() {
        super.clearOverrides();
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder clearOverridesOfType(int i) {
        super.clearOverridesOfType(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder clearVideoSizeConstraints() {
        super.clearVideoSizeConstraints();
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder clearViewportSizeConstraints() {
        super.clearViewportSizeConstraints();
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder set(TrackSelectionParameters trackSelectionParameters) {
        super.set(trackSelectionParameters);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setDisabledTrackTypes(Set set) {
        super.setDisabledTrackTypes(set);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setForceHighestSupportedBitrate(boolean z) {
        super.setForceHighestSupportedBitrate(z);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setForceLowestBitrate(boolean z) {
        super.setForceLowestBitrate(z);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setIgnoredTextSelectionFlags(int i) {
        super.setIgnoredTextSelectionFlags(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMaxAudioBitrate(int i) {
        super.setMaxAudioBitrate(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMaxAudioChannelCount(int i) {
        super.setMaxAudioChannelCount(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMaxVideoBitrate(int i) {
        super.setMaxVideoBitrate(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMaxVideoFrameRate(int i) {
        super.setMaxVideoFrameRate(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMaxVideoSize(int i, int i2) {
        super.setMaxVideoSize(i, i2);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMaxVideoSizeSd() {
        super.setMaxVideoSizeSd();
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMinVideoBitrate(int i) {
        super.setMinVideoBitrate(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMinVideoFrameRate(int i) {
        super.setMinVideoFrameRate(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setMinVideoSize(int i, int i2) {
        super.setMinVideoSize(i, i2);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setOverrideForType(TrackSelectionOverride trackSelectionOverride) {
        super.setOverrideForType(trackSelectionOverride);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredAudioLanguage(String str) {
        super.setPreferredAudioLanguage(str);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredAudioLanguages(String[] strArr) {
        super.setPreferredAudioLanguages(strArr);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredAudioMimeType(String str) {
        super.setPreferredAudioMimeType(str);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredAudioMimeTypes(String[] strArr) {
        super.setPreferredAudioMimeTypes(strArr);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredAudioRoleFlags(int i) {
        super.setPreferredAudioRoleFlags(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredTextLanguage(String str) {
        super.setPreferredTextLanguage(str);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context) {
        super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredTextLanguages(String[] strArr) {
        super.setPreferredTextLanguages(strArr);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredTextRoleFlags(int i) {
        super.setPreferredTextRoleFlags(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredVideoMimeType(String str) {
        super.setPreferredVideoMimeType(str);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredVideoMimeTypes(String[] strArr) {
        super.setPreferredVideoMimeTypes(strArr);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setPreferredVideoRoleFlags(int i) {
        super.setPreferredVideoRoleFlags(i);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setSelectUndeterminedTextLanguage(boolean z) {
        super.setSelectUndeterminedTextLanguage(z);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setTrackTypeDisabled(int i, boolean z) {
        super.setTrackTypeDisabled(i, z);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setViewportSize(int i, int i2, boolean z) {
        super.setViewportSize(i, i2, z);
        return this;
    }

    @Override // androidx.media3.common.TrackSelectionParameters.Builder
    public final TrackSelectionParameters.Builder setViewportSizeToPhysicalDisplaySize(Context context, boolean z) {
        super.setViewportSizeToPhysicalDisplaySize(context, z);
        return this;
    }

    public C6627gQ(Context context) {
        super(context);
        this.f45594h = new SparseArray();
        this.f45595i = new SparseBooleanArray();
        m29769a();
    }

    public C6627gQ(C6693hQ c6693hQ) {
        super(c6693hQ);
        this.f45587a = c6693hQ.f46284a;
        this.f45588b = c6693hQ.f46285b;
        this.f45589c = c6693hQ.f46286c;
        this.f45590d = c6693hQ.f46287d;
        this.f45591e = c6693hQ.f46288e;
        this.f45592f = c6693hQ.f46289f;
        this.f45593g = c6693hQ.f46290g;
        SparseArray sparseArray = c6693hQ.f46291h;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.f45594h = sparseArray2;
        this.f45595i = c6693hQ.f46292i.clone();
    }
}
