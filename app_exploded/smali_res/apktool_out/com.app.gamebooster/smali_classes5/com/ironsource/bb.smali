.class public final Lcom/ironsource/bb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/eb;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/Va;

.field private final b:Lcom/ironsource/c3;

.field private final c:Lcom/ironsource/c3;

.field private final d:J

.field private final e:Z

.field private f:Lcom/ironsource/Cb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ironsource/Cb<",
            "LoN0;",
            ">;"
        }
    .end annotation
.end field

.field private g:Lcom/ironsource/Wf$a;


# direct methods
.method public constructor <init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/c3;JZ)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentAdUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reloadingAdUnit"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    .line 3
    iput-object p2, p0, Lcom/ironsource/bb;->b:Lcom/ironsource/c3;

    .line 4
    iput-object p3, p0, Lcom/ironsource/bb;->c:Lcom/ironsource/c3;

    .line 5
    iput-wide p4, p0, Lcom/ironsource/bb;->d:J

    .line 6
    iput-boolean p6, p0, Lcom/ironsource/bb;->e:Z

    .line 7
    invoke-direct {p0}, Lcom/ironsource/bb;->g()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/c3;JZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_0

    const/4 p6, 0x1

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-wide v4, p4

    move v6, p6

    .line 8
    invoke-direct/range {v0 .. v6}, Lcom/ironsource/bb;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/c3;JZ)V

    return-void
.end method

.method private static final a(Lcom/ironsource/bb;)LTi2;
    .locals 1

    const-string v0, "$this$weakScheduleOnLevelPlay"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-direct {p0}, Lcom/ironsource/bb;->e()V

    .line 27
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private final a(Lcom/ironsource/Cb;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/Cb<",
            "LoN0;",
            ">;)V"
        }
    .end annotation

    .line 23
    iget-object v0, p0, Lcom/ironsource/bb;->f:Lcom/ironsource/Cb;

    if-eqz v0, :cond_0

    .line 24
    iget-object v0, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    invoke-static {p1}, Lcom/ironsource/cb;->a(Lcom/ironsource/Cb;)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Received excessive load "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " while reloading"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void

    .line 25
    :cond_0
    iput-object p1, p0, Lcom/ironsource/bb;->f:Lcom/ironsource/Cb;

    return-void
.end method

.method private final a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 9

    .line 14
    iget-object v0, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->o()Lcom/ironsource/E4;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/ironsource/bb;->d:J

    sub-long/2addr v0, v2

    .line 15
    iget-object v2, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    .line 16
    iget-object v4, p0, Lcom/ironsource/bb;->b:Lcom/ironsource/c3;

    .line 17
    new-instance v5, Lcom/ironsource/w3$c;

    .line 18
    sget-object v3, Lcom/ironsource/w3$d$g;->a:Lcom/ironsource/w3$d$g;

    .line 19
    invoke-direct {v5, v0, v1, v3}, Lcom/ironsource/w3$c;-><init>(JLcom/ironsource/w3$d;)V

    .line 20
    iget-boolean v6, p0, Lcom/ironsource/bb;->e:Z

    .line 21
    iget-wide v0, p0, Lcom/ironsource/bb;->d:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    const/4 v7, 0x0

    move-object v3, p1

    .line 22
    invoke-virtual/range {v2 .. v8}, Lcom/ironsource/Va;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/c3;Lcom/ironsource/w3;ZZLjava/lang/Long;)V

    return-void
.end method

.method private final a(LoN0;)V
    .locals 9

    .line 4
    iget-object v0, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->o()Lcom/ironsource/E4;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/ironsource/bb;->d:J

    sub-long/2addr v0, v2

    .line 5
    new-instance v3, Lcom/ironsource/C0;

    iget-object v2, p0, Lcom/ironsource/bb;->c:Lcom/ironsource/c3;

    invoke-direct {v3, v2, p1}, Lcom/ironsource/C0;-><init>(Lcom/ironsource/y0;LoN0;)V

    .line 6
    iget-object v2, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    .line 7
    iget-object v4, p0, Lcom/ironsource/bb;->c:Lcom/ironsource/c3;

    .line 8
    iget-object v5, p0, Lcom/ironsource/bb;->b:Lcom/ironsource/c3;

    .line 9
    new-instance v6, Lcom/ironsource/w3$c;

    .line 10
    sget-object p1, Lcom/ironsource/w3$d$h;->a:Lcom/ironsource/w3$d$h;

    .line 11
    invoke-direct {v6, v0, v1, p1}, Lcom/ironsource/w3$c;-><init>(JLcom/ironsource/w3$d;)V

    .line 12
    iget-wide v0, p0, Lcom/ironsource/bb;->d:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    const/4 v7, 0x0

    .line 13
    invoke-virtual/range {v2 .. v8}, Lcom/ironsource/Va;->a(Lcom/ironsource/C0;Lcom/ironsource/c3;Lcom/ironsource/c3;Lcom/ironsource/w3;ZLjava/lang/Long;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/bb;)LTi2;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/bb;->a(Lcom/ironsource/bb;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private final e()V
    .locals 8

    iget-object v0, p0, Lcom/ironsource/bb;->f:Lcom/ironsource/Cb;

    if-nez v0, :cond_0

    iget-object v2, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/db;

    iget-object v3, p0, Lcom/ironsource/bb;->b:Lcom/ironsource/c3;

    iget-object v4, p0, Lcom/ironsource/bb;->c:Lcom/ironsource/c3;

    iget-wide v5, p0, Lcom/ironsource/bb;->d:J

    iget-boolean v7, p0, Lcom/ironsource/bb;->e:Z

    invoke-direct/range {v1 .. v7}, Lcom/ironsource/db;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/c3;JZ)V

    invoke-virtual {v2, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void

    :cond_0
    instance-of v1, v0, Lcom/ironsource/Cb$b;

    if-eqz v1, :cond_1

    check-cast v0, Lcom/ironsource/Cb$b;

    invoke-virtual {v0}, Lcom/ironsource/Cb$b;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoN0;

    invoke-direct {p0, v0}, Lcom/ironsource/bb;->a(LoN0;)V

    return-void

    :cond_1
    instance-of v1, v0, Lcom/ironsource/Cb$a;

    if-eqz v1, :cond_2

    check-cast v0, Lcom/ironsource/Cb$a;

    invoke-virtual {v0}, Lcom/ironsource/Cb$a;->b()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/ironsource/bb;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :cond_2
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method private final g()V
    .locals 5

    iget-object v0, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->n()Lcom/ironsource/Wf;

    move-result-object v0

    sget-object v1, LZX;->b:LYX;

    iget-object v1, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    invoke-virtual {v1}, Lcom/ironsource/Va;->k()J

    move-result-wide v1

    sget-object v3, LdY;->d:LdY;

    invoke-static {v1, v2, v3}, LY51;->U(JLdY;)J

    move-result-wide v1

    new-instance v3, LYt2;

    const/4 v4, 0x2

    invoke-direct {v3, v4}, LYt2;-><init>(I)V

    invoke-interface {v0, p0, v1, v2, v3}, Lcom/ironsource/Wf;->a(Ljava/lang/Object;JLkotlin/jvm/functions/Function1;)Lcom/ironsource/Wf$a;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/bb;->g:Lcom/ironsource/Wf$a;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 3

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lcom/ironsource/C0;->c()LoN0;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 2
    new-instance v0, Lcom/ironsource/Cb$b;

    invoke-direct {v0, p1}, Lcom/ironsource/Cb$b;-><init>(Ljava/lang/Object;)V

    invoke-direct {p0, v0}, Lcom/ironsource/bb;->a(Lcom/ironsource/Cb;)V

    return-void

    .line 3
    :cond_0
    new-instance p1, Lcom/ironsource/Cb$a;

    new-instance v0, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    const/4 v1, 0x0

    const-string v2, "Missing ad info"

    invoke-direct {v0, v1, v2}, Lcom/ironsource/mediationsdk/logger/IronSourceError;-><init>(ILjava/lang/String;)V

    invoke-direct {p1, v0}, Lcom/ironsource/Cb$a;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    invoke-direct {p0, p1}, Lcom/ironsource/bb;->a(Lcom/ironsource/Cb;)V

    return-void
.end method

.method public b()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    const-string v1, "Loading an ad while reloading"

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 2

    if-nez p1, :cond_0

    .line 3
    new-instance p1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    const/4 v0, 0x0

    const-string v1, "Unknown error"

    invoke-direct {p1, v0, v1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;-><init>(ILjava/lang/String;)V

    .line 4
    :cond_0
    new-instance v0, Lcom/ironsource/Cb$a;

    invoke-direct {v0, p1}, Lcom/ironsource/Cb$a;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    invoke-direct {p0, v0}, Lcom/ironsource/bb;->a(Lcom/ironsource/Cb;)V

    return-void
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/bb;->g:Lcom/ironsource/Wf$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Wf$a;->a()V

    :cond_0
    iget-object v0, p0, Lcom/ironsource/bb;->b:Lcom/ironsource/c3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    iget-object v0, p0, Lcom/ironsource/bb;->c:Lcom/ironsource/c3;

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    iget-object v0, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/Xa;

    invoke-direct {v1, v0}, Lcom/ironsource/Xa;-><init>(Lcom/ironsource/Va;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public d()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/bb;->g:Lcom/ironsource/Wf$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Wf$a;->a()V

    :cond_0
    iget-object v0, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/ab;

    iget-object v2, p0, Lcom/ironsource/bb;->b:Lcom/ironsource/c3;

    invoke-direct {v1, v0, v2}, Lcom/ironsource/ab;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public f()V
    .locals 9

    iget-object v1, p0, Lcom/ironsource/bb;->a:Lcom/ironsource/Va;

    new-instance v0, Lcom/ironsource/bb;

    iget-object v2, p0, Lcom/ironsource/bb;->b:Lcom/ironsource/c3;

    iget-object v3, p0, Lcom/ironsource/bb;->c:Lcom/ironsource/c3;

    invoke-virtual {v1}, Lcom/ironsource/Va;->o()Lcom/ironsource/E4;

    move-result-object v4

    invoke-interface {v4}, Lcom/ironsource/E4;->a()J

    move-result-wide v4

    const/16 v7, 0x10

    const/4 v8, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/ironsource/bb;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/c3;JZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v1, v0}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method
