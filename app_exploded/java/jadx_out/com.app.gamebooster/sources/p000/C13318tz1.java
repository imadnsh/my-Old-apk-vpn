package p000;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnectionWrapper;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import org.apache.commons.p027io.IOUtils;

/* renamed from: tz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13318tz1 extends InputConnectionWrapper {

    /* renamed from: a */
    public final C13155sz1 f58127a;

    /* renamed from: b */
    public final EventDispatcher f58128b;

    /* renamed from: c */
    public boolean f58129c;

    /* renamed from: d */
    public String f58130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13318tz1(C1427VZ c1427vz, ReactContext reactContext, C13155sz1 c13155sz1, EventDispatcher eventDispatcher) {
        super(c1427vz, false);
        AbstractC10379bz0.m10865q(eventDispatcher, "eventDispatcher");
        this.f58127a = c13155sz1;
        this.f58128b = eventDispatcher;
    }

    /* renamed from: a */
    public final void m34831a(String str) {
        if (AbstractC10379bz0.m10859k(str, IOUtils.LINE_SEPARATOR_UNIX)) {
            str = "Enter";
        }
        C13155sz1 c13155sz1 = this.f58127a;
        this.f58128b.mo85g(new C14059yb0(LV1.m4350F(c13155sz1), c13155sz1.getId(), str, 3));
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f58129c = true;
        return super.beginBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        AbstractC10379bz0.m10865q(charSequence, "text");
        String obj = charSequence.toString();
        if (obj.length() <= 2) {
            if (obj.length() == 0) {
                obj = "Backspace";
            }
            if (this.f58129c) {
                this.f58130d = obj;
            } else {
                m34831a(obj);
            }
        }
        return super.commitText(charSequence, i);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        m34831a("Backspace");
        return super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        this.f58129c = false;
        String str = this.f58130d;
        if (str != null) {
            m34831a(str);
            this.f58130d = null;
        }
        return super.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        AbstractC10379bz0.m10865q(keyEvent, "event");
        if (keyEvent.getAction() == 0) {
            int unicodeChar = keyEvent.getUnicodeChar();
            boolean z = false;
            if (48 <= unicodeChar && unicodeChar < 58) {
                z = true;
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 66) {
                m34831a("Enter");
            } else if (keyCode == 67) {
                m34831a("Backspace");
            } else if (z) {
                m34831a(String.valueOf(keyEvent.getNumber()));
            }
        }
        return super.sendKeyEvent(keyEvent);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        String str;
        AbstractC10379bz0.m10865q(charSequence, "text");
        C13155sz1 c13155sz1 = this.f58127a;
        int selectionStart = c13155sz1.getSelectionStart();
        int selectionEnd = c13155sz1.getSelectionEnd();
        boolean composingText = super.setComposingText(charSequence, i);
        int selectionStart2 = c13155sz1.getSelectionStart();
        boolean z = selectionStart == selectionEnd;
        boolean z2 = selectionStart2 == selectionStart;
        if (selectionStart2 < selectionStart || selectionStart2 <= 0 || (!z && z2)) {
            str = "Backspace";
        } else {
            Editable text = c13155sz1.getText();
            str = String.valueOf(text != null ? Character.valueOf(text.charAt(selectionStart2 - 1)) : null);
        }
        if (this.f58129c) {
            this.f58130d = str;
            return composingText;
        }
        m34831a(str);
        return composingText;
    }
}
