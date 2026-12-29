.class public abstract Llr;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LOv;

.field public static final b:I

.field public static final c:I

.field public static final d:LpV;

.field public static final e:LpV;

.field public static final f:LpV;

.field public static final g:LpV;

.field public static final h:LpV;

.field public static final i:LpV;

.field public static final j:LpV;

.field public static final k:LpV;

.field public static final l:LpV;

.field public static final m:LpV;

.field public static final n:LpV;

.field public static final o:LpV;

.field public static final p:LpV;

.field public static final q:LpV;

.field public static final r:LpV;

.field public static final s:LpV;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LOv;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-wide/16 v1, -0x1

    const/4 v3, 0x0

    invoke-direct/range {v0 .. v5}, LOv;-><init>(JLOv;Ljr;I)V

    sput-object v0, Llr;->a:LOv;

    const/16 v0, 0x20

    const/16 v1, 0xc

    const-string v2, "kotlinx.coroutines.bufferedChannel.segmentSize"

    invoke-static {v0, v1, v2}, LC90;->f0(IILjava/lang/String;)I

    move-result v0

    sput v0, Llr;->b:I

    const-string v0, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations"

    const/16 v2, 0x2710

    invoke-static {v2, v1, v0}, LC90;->f0(IILjava/lang/String;)I

    move-result v0

    sput v0, Llr;->c:I

    new-instance v0, LpV;

    const-string v1, "BUFFERED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->d:LpV;

    new-instance v0, LpV;

    const-string v1, "SHOULD_BUFFER"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->e:LpV;

    new-instance v0, LpV;

    const-string v1, "S_RESUMING_BY_RCV"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->f:LpV;

    new-instance v0, LpV;

    const-string v1, "RESUMING_BY_EB"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->g:LpV;

    new-instance v0, LpV;

    const-string v1, "POISONED"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->h:LpV;

    new-instance v0, LpV;

    const-string v1, "DONE_RCV"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->i:LpV;

    new-instance v0, LpV;

    const-string v1, "INTERRUPTED_SEND"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->j:LpV;

    new-instance v0, LpV;

    const-string v1, "INTERRUPTED_RCV"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->k:LpV;

    new-instance v0, LpV;

    const-string v1, "CHANNEL_CLOSED"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->l:LpV;

    new-instance v0, LpV;

    const-string v1, "SUSPEND"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->m:LpV;

    new-instance v0, LpV;

    const-string v1, "SUSPEND_NO_WAITER"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->n:LpV;

    new-instance v0, LpV;

    const-string v1, "FAILED"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->o:LpV;

    new-instance v0, LpV;

    const-string v1, "NO_RECEIVE_RESULT"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->p:LpV;

    new-instance v0, LpV;

    const-string v1, "CLOSE_HANDLER_CLOSED"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->q:LpV;

    new-instance v0, LpV;

    const-string v1, "CLOSE_HANDLER_INVOKED"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->r:LpV;

    new-instance v0, LpV;

    const-string v1, "NO_CLOSE_CAUSE"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llr;->s:LpV;

    return-void
.end method

.method public static final a(Llu;Ljava/lang/Object;LHe0;)Z
    .locals 0

    invoke-interface {p0, p1, p2}, Llu;->a(Ljava/lang/Object;LHe0;)LpV;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p0, p1}, Llu;->q(Ljava/lang/Object;)V

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method
