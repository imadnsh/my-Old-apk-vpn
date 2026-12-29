package p000;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* renamed from: zc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class InputConnectionC14225zc1 implements InputConnection {

    /* renamed from: a */
    public final C8150t7 f61906a;

    /* renamed from: b */
    public InputConnectionC10098aE1 f61907b;

    public InputConnectionC14225zc1(InputConnectionC10098aE1 inputConnectionC10098aE1, C8150t7 c8150t7) {
        this.f61906a = c8150t7;
        this.f61907b = inputConnectionC10098aE1;
    }

    /* renamed from: a */
    public final void m36333a(InputConnectionC10098aE1 inputConnectionC10098aE1) {
        inputConnectionC10098aE1.closeConnection();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.beginBatchEdit();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.clearMetaKeyStates(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            if (inputConnectionC10098aE1 != null) {
                m36333a(inputConnectionC10098aE1);
                this.f61907b = null;
            }
            this.f61906a.invoke(this);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.commitCompletion(completionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.commitContent(inputContentInfo, i, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.commitCorrection(correctionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.commitText(charSequence, i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.deleteSurroundingText(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.deleteSurroundingTextInCodePoints(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.m9235b();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.finishComposingText();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.getCursorCapsMode(i);
        }
        return 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.getExtractedText(extractedTextRequest, i);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.getSelectedText(i);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.getTextAfterCursor(i, i2);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.getTextBeforeCursor(i, i2);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.performContextMenuAction(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.performEditorAction(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.performPrivateCommand(str, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.requestCursorUpdates(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.sendKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.setComposingRegion(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.setComposingText(charSequence, i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        InputConnectionC10098aE1 inputConnectionC10098aE1 = this.f61907b;
        if (inputConnectionC10098aE1 != null) {
            return inputConnectionC10098aE1.setSelection(i, i2);
        }
        return false;
    }
}
