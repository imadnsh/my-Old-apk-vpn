.class public final LZd;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZd$a;
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:LL11;

.field public final g:Ljava/util/concurrent/atomic/AtomicLong;

.field public final h:Ljava/util/concurrent/atomic/AtomicLong;

.field public final i:Ljava/util/concurrent/atomic/AtomicLong;

.field public final j:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LZd$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LZd$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(JJJJJLL11;)V
    .locals 1

    const-string v0, "clock"

    invoke-static {p11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LZd;->a:J

    iput-wide p3, p0, LZd;->b:J

    iput-wide p5, p0, LZd;->c:J

    iput-wide p7, p0, LZd;->d:J

    iput-wide p9, p0, LZd;->e:J

    iput-object p11, p0, LZd;->f:LL11;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    sget p2, LS9;->k:I

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide p2

    invoke-direct {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p1, p0, LZd;->g:Ljava/util/concurrent/atomic/AtomicLong;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 p2, 0x0

    invoke-direct {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p1, p0, LZd;->h:Ljava/util/concurrent/atomic/AtomicLong;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p1, p0, LZd;->i:Ljava/util/concurrent/atomic/AtomicLong;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, LZd;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method


# virtual methods
.method public final a(JLjava/util/concurrent/atomic/AtomicLong;Z)Lge;
    .locals 11

    sget v0, LS9;->k:I

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v4, v2, v4

    if-eqz v4, :cond_0

    sub-long v8, v0, v2

    iget-wide v2, p0, LZd;->e:J

    cmp-long v2, v8, v2

    if-gtz v2, :cond_0

    new-instance v5, Lce;

    move-wide v6, p1

    move v10, p4

    invoke-direct/range {v5 .. v10}, Lce;-><init>(JJZ)V

    return-object v5

    :cond_0
    move-wide v6, p1

    move v10, p4

    invoke-virtual {p3, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    if-eqz v10, :cond_1

    new-instance p1, Lde;

    invoke-direct {p1, v6, v7}, Lde;-><init>(J)V

    return-object p1

    :cond_1
    new-instance p1, Lbe;

    invoke-direct {p1, v6, v7}, Lbe;-><init>(J)V

    return-object p1
.end method
