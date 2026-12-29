.class public final Lcom/ironsource/db;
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
    iput-object p1, p0, Lcom/ironsource/db;->a:Lcom/ironsource/Va;

    .line 3
    iput-object p2, p0, Lcom/ironsource/db;->b:Lcom/ironsource/c3;

    .line 4
    iput-object p3, p0, Lcom/ironsource/db;->c:Lcom/ironsource/c3;

    .line 5
    iput-wide p4, p0, Lcom/ironsource/db;->d:J

    .line 6
    iput-boolean p6, p0, Lcom/ironsource/db;->e:Z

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

    .line 7
    invoke-direct/range {v0 .. v6}, Lcom/ironsource/db;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/c3;JZ)V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 9

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/db;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->o()Lcom/ironsource/E4;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/ironsource/db;->d:J

    sub-long/2addr v0, v2

    new-instance v6, Lcom/ironsource/w3$c;

    sget-object v2, Lcom/ironsource/w3$d$d;->a:Lcom/ironsource/w3$d$d;

    invoke-direct {v6, v0, v1, v2}, Lcom/ironsource/w3$c;-><init>(JLcom/ironsource/w3$d;)V

    iget-object v2, p0, Lcom/ironsource/db;->a:Lcom/ironsource/Va;

    iget-object v4, p0, Lcom/ironsource/db;->c:Lcom/ironsource/c3;

    iget-object v5, p0, Lcom/ironsource/db;->b:Lcom/ironsource/c3;

    iget-wide v0, p0, Lcom/ironsource/db;->d:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    const/4 v7, 0x0

    move-object v3, p1

    invoke-virtual/range {v2 .. v8}, Lcom/ironsource/Va;->a(Lcom/ironsource/C0;Lcom/ironsource/c3;Lcom/ironsource/c3;Lcom/ironsource/w3;ZLjava/lang/Long;)V

    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ironsource/db;->a:Lcom/ironsource/Va;

    const-string v1, "Loading an ad while reloading after timer finished"

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 9

    .line 2
    iget-object v0, p0, Lcom/ironsource/db;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->o()Lcom/ironsource/E4;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/ironsource/db;->d:J

    sub-long/2addr v0, v2

    .line 3
    new-instance v5, Lcom/ironsource/w3$c;

    .line 4
    sget-object v2, Lcom/ironsource/w3$d$c;->a:Lcom/ironsource/w3$d$c;

    .line 5
    invoke-direct {v5, v0, v1, v2}, Lcom/ironsource/w3$c;-><init>(JLcom/ironsource/w3$d;)V

    .line 6
    iget-object v2, p0, Lcom/ironsource/db;->a:Lcom/ironsource/Va;

    .line 7
    iget-object v4, p0, Lcom/ironsource/db;->b:Lcom/ironsource/c3;

    .line 8
    iget-boolean v6, p0, Lcom/ironsource/db;->e:Z

    .line 9
    iget-wide v0, p0, Lcom/ironsource/db;->d:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    const/4 v7, 0x0

    move-object v3, p1

    .line 10
    invoke-virtual/range {v2 .. v8}, Lcom/ironsource/Va;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/c3;Lcom/ironsource/w3;ZZLjava/lang/Long;)V

    return-void
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/db;->b:Lcom/ironsource/c3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    iget-object v0, p0, Lcom/ironsource/db;->c:Lcom/ironsource/c3;

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    iget-object v0, p0, Lcom/ironsource/db;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/Xa;

    invoke-direct {v1, v0}, Lcom/ironsource/Xa;-><init>(Lcom/ironsource/Va;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public d()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/db;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/ab;

    iget-object v2, p0, Lcom/ironsource/db;->b:Lcom/ironsource/c3;

    invoke-direct {v1, v0, v2}, Lcom/ironsource/ab;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public f()V
    .locals 0

    return-void
.end method
