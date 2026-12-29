.class public final LlR1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;
.implements LZo0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LlR1$a;
    }
.end annotation


# instance fields
.field public final a:LYn0;

.field public final b:Lbp0;

.field public final c:LpD;

.field public final d:LLq0;

.field public final e:Lqt1;

.field public final f:Lao0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LlR1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LlR1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LYn0;Lbp0;LpD;LLq0;Lqt1;Lao0;)V
    .locals 1

    const-string v0, "_operationRepo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_sessionService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_propertiesModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_outcomeEventsController"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlR1;->a:LYn0;

    iput-object p2, p0, LlR1;->b:Lbp0;

    iput-object p3, p0, LlR1;->c:LpD;

    iput-object p4, p0, LlR1;->d:LLq0;

    iput-object p5, p0, LlR1;->e:Lqt1;

    iput-object p6, p0, LlR1;->f:Lao0;

    return-void
.end method


# virtual methods
.method public final e(J)V
    .locals 8

    const/16 v0, 0x3e8

    int-to-long v0, v0

    div-long v6, p1, v0

    const-wide/16 p1, 0x1

    cmp-long p1, v6, p1

    const/4 p2, 0x0

    if-ltz p1, :cond_0

    const-wide/32 v0, 0x15180

    cmp-long p1, v6, v0

    if-lez p1, :cond_1

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "SessionListener.onSessionEnded sending duration of "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " seconds"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    new-instance v2, Lhd2;

    iget-object p1, p0, LlR1;->c:LpD;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LoD;

    invoke-virtual {p1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v3

    iget-object p1, p0, LlR1;->d:LLq0;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LKq0;

    invoke-virtual {v0}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LKq0;

    invoke-virtual {p1}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v5

    invoke-direct/range {v2 .. v7}, Lhd2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object p1, p0, LlR1;->a:LYn0;

    invoke-static {p1, v2}, LH02;->u(LYn0;LSf1;)V

    new-instance p1, LmR1;

    invoke-direct {p1, p0, v6, v7, p2}, LmR1;-><init>(LlR1;JLyF;)V

    const/4 p2, 0x1

    invoke-static {p1, p2}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final f()V
    .locals 5

    iget-object v0, p0, LlR1;->e:Lqt1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, Lpt1;

    sget-object v1, LFb2;->a:LFb2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/time/ZoneId;->systemDefault()Ljava/time/ZoneId;

    move-result-object v1

    invoke-virtual {v1}, Ljava/time/ZoneId;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v2, 0x0

    const/16 v3, 0xc

    const-string v4, "timezone"

    invoke-static {v0, v4, v1, v2, v3}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final q()V
    .locals 5

    iget-object v0, p0, LlR1;->e:Lqt1;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, Lpt1;

    sget-object v1, LFb2;->a:LFb2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/time/ZoneId;->systemDefault()Ljava/time/ZoneId;

    move-result-object v1

    invoke-virtual {v1}, Ljava/time/ZoneId;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v2, 0x0

    const/16 v3, 0xc

    const-string v4, "timezone"

    invoke-static {v0, v4, v1, v2, v3}, LQ01;->I(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v0, Lid2;

    iget-object v1, p0, LlR1;->c:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LlR1;->d:LLq0;

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, LKq0;

    invoke-virtual {v2}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v3, v2}, Lid2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v1, 0x1

    iget-object v2, p0, LlR1;->a:LYn0;

    check-cast v2, LVf1;

    invoke-virtual {v2, v0, v1}, LVf1;->e(LSf1;Z)V

    return-void
.end method

.method public final start()V
    .locals 1

    iget-object v0, p0, LlR1;->b:Lbp0;

    check-cast v0, LHR1;

    invoke-virtual {v0, p0}, LHR1;->i(Ljava/lang/Object;)V

    return-void
.end method
