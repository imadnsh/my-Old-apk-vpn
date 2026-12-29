package p000;

import android.os.SystemClock;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;

/* renamed from: d20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10552d20 {
    private static final C10062a20 Companion = new C10062a20();
    private static int uniqueIdCounter;
    private InterfaceC10225b20 eventAnimationDriverMatchSpecCached;
    private boolean isInitialized;
    private int surfaceId;
    private long timestampMs;
    private final int uniqueID;
    private int viewTag;

    public AbstractC10552d20() {
        int i = uniqueIdCounter;
        uniqueIdCounter = i + 1;
        this.uniqueID = i;
    }

    public boolean canCoalesce() {
        return true;
    }

    public AbstractC10552d20 coalesce(AbstractC10552d20 abstractC10552d20) {
        return this.timestampMs >= (abstractC10552d20 != null ? abstractC10552d20.timestampMs : 0L) ? this : abstractC10552d20;
    }

    @InterfaceC7607lR
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        AbstractC10379bz0.m10865q(rCTEventEmitter, "rctEventEmitter");
        rCTEventEmitter.receiveEvent(this.viewTag, internal_getEventNameCompat(), getEventData());
    }

    public void dispatchModern(RCTModernEventEmitter rCTModernEventEmitter) {
        AbstractC10379bz0.m10865q(rCTModernEventEmitter, "rctEventEmitter");
        int i = this.surfaceId;
        if (i != -1) {
            rCTModernEventEmitter.receiveEvent(i, this.viewTag, internal_getEventNameCompat(), canCoalesce(), getCoalescingKey(), getEventData(), getEventCategory());
        } else {
            dispatch(rCTModernEventEmitter);
        }
    }

    public final void dispose() {
        this.isInitialized = false;
        onDispose();
    }

    public boolean experimental_isSynchronous() {
        return false;
    }

    public short getCoalescingKey() {
        return (short) 0;
    }

    public InterfaceC10225b20 getEventAnimationDriverMatchSpec() {
        if (this.eventAnimationDriverMatchSpecCached == null) {
            this.eventAnimationDriverMatchSpecCached = new C10388c20(this);
        }
        return this.eventAnimationDriverMatchSpecCached;
    }

    public int getEventCategory() {
        return 2;
    }

    public WritableMap getEventData() {
        return null;
    }

    public abstract String getEventName();

    public final int getSurfaceId() {
        return this.surfaceId;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final int getUniqueID() {
        return this.uniqueID;
    }

    public final int getViewTag() {
        return this.viewTag;
    }

    public final void init(int i, int i2) {
        init(i, i2, SystemClock.uptimeMillis());
    }

    public final boolean internal_experimental_isSynchronous$ReactAndroid_release() {
        return experimental_isSynchronous();
    }

    public final int internal_getEventCategory$ReactAndroid_release() {
        return getEventCategory();
    }

    public final WritableMap internal_getEventData$ReactAndroid_release() {
        return getEventData();
    }

    public final String internal_getEventNameCompat() {
        return getEventName();
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    public void onDispose() {
    }

    public AbstractC10552d20(int i) {
        int i2 = uniqueIdCounter;
        uniqueIdCounter = i2 + 1;
        this.uniqueID = i2;
        init(i);
    }

    @InterfaceC7607lR
    public final void init(int i) {
        init(-1, i);
    }

    public final void init(int i, int i2, long j) {
        this.surfaceId = i;
        this.viewTag = i2;
        this.timestampMs = j;
        this.isInitialized = true;
    }

    public AbstractC10552d20(int i, int i2) {
        int i3 = uniqueIdCounter;
        uniqueIdCounter = i3 + 1;
        this.uniqueID = i3;
        init(i, i2);
    }
}
