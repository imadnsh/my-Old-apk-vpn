package org.apache.commons.net.imap;

import java.io.IOException;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.imap.IMAP;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class IMAPClient extends IMAP {
    private static final char DQUOTE = '\"';
    private static final String DQUOTE_S = "\"";

    public enum FETCH_ITEM_NAMES {
        ALL,
        FAST,
        FULL,
        BODY,
        BODYSTRUCTURE,
        ENVELOPE,
        FLAGS,
        INTERNALDATE,
        RFC822,
        UID
    }

    public enum SEARCH_CRITERIA {
        ALL,
        ANSWERED,
        BCC,
        BEFORE,
        BODY,
        CC,
        DELETED,
        DRAFT,
        FLAGGED,
        FROM,
        HEADER,
        KEYWORD,
        LARGER,
        NEW,
        NOT,
        OLD,
        ON,
        OR,
        RECENT,
        SEEN,
        SENTBEFORE,
        SENTON,
        SENTSINCE,
        SINCE,
        SMALLER,
        SUBJECT,
        TEXT,
        TO,
        UID,
        UNANSWERED,
        UNDELETED,
        UNDRAFT,
        UNFLAGGED,
        UNKEYWORD,
        UNSEEN
    }

    public enum STATUS_DATA_ITEMS {
        MESSAGES,
        RECENT,
        UIDNEXT,
        UIDVALIDITY,
        UNSEEN
    }

    public boolean append(String str, String str2, String str3, String str4) throws IOException {
        StringBuilder sb = new StringBuilder(IMAP.quoteMailboxName(str));
        if (str2 != null) {
            sb.append(" ");
            sb.append(str2);
        }
        if (str3 != null) {
            sb.append(" ");
            if (str3.charAt(0) == '\"') {
                sb.append(str3);
            } else {
                sb.append(DQUOTE);
                sb.append(str3);
                sb.append(DQUOTE);
            }
        }
        sb.append(" ");
        if (str4.startsWith(DQUOTE_S) && str4.endsWith(DQUOTE_S)) {
            sb.append(str4);
            return doCommand(IMAPCommand.APPEND, sb.toString());
        }
        sb.append('{');
        sb.append(str4.getBytes(FTP.DEFAULT_CONTROL_ENCODING).length);
        sb.append('}');
        return IMAPReply.isContinuation(sendCommand(IMAPCommand.APPEND, sb.toString())) && IMAPReply.isSuccess(sendData(str4));
    }

    public boolean capability() throws IOException {
        return doCommand(IMAPCommand.CAPABILITY);
    }

    public boolean check() throws IOException {
        return doCommand(IMAPCommand.CHECK);
    }

    public boolean close() throws IOException {
        return doCommand(IMAPCommand.CLOSE);
    }

    public boolean copy(String str, String str2) throws IOException {
        IMAPCommand iMAPCommand = IMAPCommand.COPY;
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " ");
        m4816w.append(IMAP.quoteMailboxName(str2));
        return doCommand(iMAPCommand, m4816w.toString());
    }

    public boolean create(String str) throws IOException {
        return doCommand(IMAPCommand.CREATE, IMAP.quoteMailboxName(str));
    }

    public boolean delete(String str) throws IOException {
        return doCommand(IMAPCommand.DELETE, IMAP.quoteMailboxName(str));
    }

    public boolean examine(String str) throws IOException {
        return doCommand(IMAPCommand.EXAMINE, IMAP.quoteMailboxName(str));
    }

    public boolean expunge() throws IOException {
        return doCommand(IMAPCommand.EXPUNGE);
    }

    public boolean fetch(String str, String str2) throws IOException {
        return doCommand(IMAPCommand.FETCH, str + " " + str2);
    }

    public boolean list(String str, String str2) throws IOException {
        return doCommand(IMAPCommand.LIST, IMAP.quoteMailboxName(str) + " " + IMAP.quoteMailboxName(str2));
    }

    public boolean login(String str, String str2) throws IOException {
        if (getState() != IMAP.IMAPState.NOT_AUTH_STATE) {
            return false;
        }
        if (!doCommand(IMAPCommand.LOGIN, str + " " + str2)) {
            return false;
        }
        setState(IMAP.IMAPState.AUTH_STATE);
        return true;
    }

    public boolean logout() throws IOException {
        return doCommand(IMAPCommand.LOGOUT);
    }

    public boolean lsub(String str, String str2) throws IOException {
        return doCommand(IMAPCommand.LSUB, IMAP.quoteMailboxName(str) + " " + IMAP.quoteMailboxName(str2));
    }

    public boolean noop() throws IOException {
        return doCommand(IMAPCommand.NOOP);
    }

    public boolean rename(String str, String str2) throws IOException {
        return doCommand(IMAPCommand.RENAME, IMAP.quoteMailboxName(str) + " " + IMAP.quoteMailboxName(str2));
    }

    public boolean search(String str, String str2) throws IOException {
        return doCommand(IMAPCommand.SEARCH, AbstractC0804Lz.m4593j(str != null ? "CHARSET ".concat(str) : "", str2));
    }

    public boolean select(String str) throws IOException {
        return doCommand(IMAPCommand.SELECT, IMAP.quoteMailboxName(str));
    }

    public boolean status(String str, String[] strArr) throws IOException {
        if (strArr == null || strArr.length < 1) {
            throw new IllegalArgumentException("STATUS command requires at least one data item name");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(IMAP.quoteMailboxName(str));
        sb.append(" (");
        for (int i = 0; i < strArr.length; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(strArr[i]);
        }
        sb.append(")");
        return doCommand(IMAPCommand.STATUS, sb.toString());
    }

    public boolean store(String str, String str2, String str3) throws IOException {
        return doCommand(IMAPCommand.STORE, str + " " + str2 + " " + str3);
    }

    public boolean subscribe(String str) throws IOException {
        return doCommand(IMAPCommand.SUBSCRIBE, IMAP.quoteMailboxName(str));
    }

    public boolean uid(String str, String str2) throws IOException {
        return doCommand(IMAPCommand.UID, str + " " + str2);
    }

    public boolean unsubscribe(String str) throws IOException {
        return doCommand(IMAPCommand.UNSUBSCRIBE, IMAP.quoteMailboxName(str));
    }

    public boolean search(String str) throws IOException {
        return search(null, str);
    }

    @Deprecated
    public boolean append(String str, String str2, String str3) throws IOException {
        if (str2 != null) {
            str = AbstractC8323vk.m35212w(str, " ", str2);
        }
        if (str3 != null) {
            if (str3.charAt(0) == '{') {
                str = AbstractC8323vk.m35212w(str, " ", str3);
            } else {
                str = AbstractC13186t92.m34592j(str, " {", str3, "}");
            }
        }
        return doCommand(IMAPCommand.APPEND, str);
    }

    @Deprecated
    public boolean append(String str) throws IOException {
        return append(str, null, null);
    }
}
