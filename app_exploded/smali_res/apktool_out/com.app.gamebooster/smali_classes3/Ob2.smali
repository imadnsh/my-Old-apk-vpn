.class public final LOb2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LSG;


# instance fields
.field public final synthetic a:LSG;

.field public final b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:LqP1;

.field public final synthetic d:LSG;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(LSG;LqP1;LSG;Lkotlin/jvm/functions/Function2;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LOb2;->c:LqP1;

    iput-object p3, p0, LOb2;->d:LSG;

    iput-object p4, p0, LOb2;->e:Lkotlin/jvm/functions/Function2;

    iput-object p5, p0, LOb2;->f:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p1, p0, LOb2;->a:LSG;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LOb2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 4

    iget-object v0, p0, LOb2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    iget-object v2, p0, LOb2;->c:LqP1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v0, v2

    sget-object v2, LZX;->b:LYX;

    sget-object v2, LdY;->d:LdY;

    invoke-static {v0, v1, v2}, LY51;->U(JLdY;)J

    move-result-wide v0

    return-wide v0

    :cond_0
    sget-object v0, LZX;->b:LYX;

    sget-wide v0, LZX;->c:J

    return-wide v0
.end method

.method public final b(J)V
    .locals 6

    invoke-static {p1, p2}, LZX;->f(J)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-gtz v0, :cond_0

    new-instance p1, Landroidx/glance/session/TimeoutCancellationException;

    iget-object p2, p0, LOb2;->e:Lkotlin/jvm/functions/Function2;

    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    move-result p2

    const-string v0, "Timed out immediately"

    invoke-direct {p1, v0, p2}, Landroidx/glance/session/TimeoutCancellationException;-><init>(Ljava/lang/String;I)V

    iget-object p2, p0, LOb2;->d:LSG;

    invoke-static {p2, p1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-void

    :cond_0
    invoke-virtual {p0}, LOb2;->a()J

    move-result-wide v0

    invoke-static {v0, v1, p1, p2}, LZX;->d(JJ)I

    move-result v0

    if-gez v0, :cond_1

    move-object v1, p0

    goto :goto_0

    :cond_1
    iget-object v0, p0, LOb2;->c:LqP1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {p1, p2}, LZX;->f(J)J

    move-result-wide p1

    add-long/2addr p1, v0

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iget-object p2, p0, LOb2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance v0, LNb2;

    iget-object v4, p0, LOb2;->e:Lkotlin/jvm/functions/Function2;

    const/4 v5, 0x0

    iget-object v2, p0, LOb2;->c:LqP1;

    iget-object v3, p0, LOb2;->d:LSG;

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, LNb2;-><init>(LOb2;LqP1;LSG;Lkotlin/jvm/functions/Function2;LyF;)V

    const/4 p1, 0x3

    const/4 p2, 0x0

    invoke-static {v3, p2, p2, v0, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    iget-object v0, v1, LOb2;->f:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LZA0;

    if-eqz p1, :cond_2

    invoke-interface {p1, p2}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final getCoroutineContext()LHG;
    .locals 1

    iget-object v0, p0, LOb2;->a:LSG;

    invoke-interface {v0}, LSG;->getCoroutineContext()LHG;

    move-result-object v0

    return-object v0
.end method
