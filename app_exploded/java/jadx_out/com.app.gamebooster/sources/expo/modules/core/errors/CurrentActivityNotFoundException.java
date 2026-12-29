package expo.modules.core.errors;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class CurrentActivityNotFoundException extends CodedException {
    public CurrentActivityNotFoundException() {
        super("Current activity not found. Make sure to call this method while your application is in foreground.");
    }

    @Override // expo.modules.core.errors.CodedException
    /* renamed from: a */
    public final String mo29222a() {
        return "E_CURRENT_ACTIVITY_NOT_FOUND";
    }
}
