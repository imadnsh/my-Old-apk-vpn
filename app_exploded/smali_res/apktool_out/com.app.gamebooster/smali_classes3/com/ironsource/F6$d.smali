.class public final Lcom/ironsource/F6$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/gh;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/F6;->a()Lcom/ironsource/gh;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/F6;


# direct methods
.method public constructor <init>(Lcom/ironsource/F6;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;)V
    .locals 8

    const-string v0, "errorReason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->f(Lcom/ironsource/F6;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-static {v1}, Lcom/ironsource/F6;->d(Lcom/ironsource/F6;)Lcom/ironsource/E4;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v1}, Lcom/ironsource/F6;->b(Lcom/ironsource/F6;)Lcom/ironsource/b1;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/P5;->e()Lcom/ironsource/Pb;

    move-result-object v2

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    :goto_1
    move-wide v3, v0

    goto :goto_2

    :cond_1
    const-wide/16 v0, 0x0

    goto :goto_1

    :goto_2
    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->a(Lcom/ironsource/F6;)Lcom/ironsource/F0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/F0;->v()Z

    move-result v7

    move v5, p1

    move-object v6, p2

    .line 4
    invoke-virtual/range {v2 .. v7}, Lcom/ironsource/Pb;->a(JILjava/lang/String;Z)V

    .line 5
    iget-object p1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {p1}, Lcom/ironsource/F6;->e(Lcom/ironsource/F6;)Lcom/ironsource/F6$b;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p2, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    new-instance v0, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-direct {v0, v5, v6}, Lcom/ironsource/mediationsdk/logger/IronSourceError;-><init>(ILjava/lang/String;)V

    invoke-interface {p1, p2, v0}, Lcom/ironsource/F6$b;->b(Lcom/ironsource/F6;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    :cond_2
    return-void
.end method

.method public a(Lcom/ironsource/A;)V
    .locals 2

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->b(Lcom/ironsource/F6;)Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v1}, Lcom/ironsource/F6;->c(Lcom/ironsource/F6;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/N;->e(Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->g(Lcom/ironsource/F6;)V

    .line 8
    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->e(Lcom/ironsource/F6;)Lcom/ironsource/F6$b;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-virtual {p1}, Lcom/ironsource/A;->e()LoN0;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Lcom/ironsource/F6$b;->c(Lcom/ironsource/F6;LoN0;)V

    :cond_0
    return-void
.end method

.method public b(Lcom/ironsource/A;)V
    .locals 4

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->f(Lcom/ironsource/F6;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-static {v1}, Lcom/ironsource/F6;->d(Lcom/ironsource/F6;)Lcom/ironsource/E4;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v1}, Lcom/ironsource/F6;->b(Lcom/ironsource/F6;)Lcom/ironsource/b1;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/P5;->e()Lcom/ironsource/Pb;

    move-result-object v1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    goto :goto_1

    :cond_1
    const-wide/16 v2, 0x0

    :goto_1
    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->a(Lcom/ironsource/F6;)Lcom/ironsource/F0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/F0;->v()Z

    move-result v0

    invoke-virtual {v1, v2, v3, v0}, Lcom/ironsource/Pb;->a(JZ)V

    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->g(Lcom/ironsource/F6;)V

    iget-object v0, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-static {v0}, Lcom/ironsource/F6;->e(Lcom/ironsource/F6;)Lcom/ironsource/F6$b;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v1, p0, Lcom/ironsource/F6$d;->a:Lcom/ironsource/F6;

    invoke-virtual {p1}, Lcom/ironsource/A;->e()LoN0;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Lcom/ironsource/F6$b;->b(Lcom/ironsource/F6;LoN0;)V

    :cond_2
    return-void
.end method
