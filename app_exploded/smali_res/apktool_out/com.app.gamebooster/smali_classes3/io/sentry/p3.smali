.class public final Lio/sentry/p3;
.super Lio/sentry/h3;
.source "SourceFile"


# static fields
.field public static final s:Lio/sentry/protocol/H;


# instance fields
.field public p:Ljava/lang/String;

.field public q:Lio/sentry/protocol/H;

.field public final r:LO02;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lio/sentry/protocol/H;->CUSTOM:Lio/sentry/protocol/H;

    sput-object v0, Lio/sentry/p3;->s:Lio/sentry/protocol/H;

    return-void
.end method

.method public constructor <init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;LO02;Lio/sentry/c;)V
    .locals 1

    .line 14
    const-string v0, "default"

    invoke-direct {p0, p1, p2, v0, p3}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/String;Lio/sentry/j3;)V

    .line 15
    const-string p1, "<unlabeled transaction>"

    iput-object p1, p0, Lio/sentry/p3;->p:Ljava/lang/String;

    .line 16
    iput-object p4, p0, Lio/sentry/p3;->r:LO02;

    .line 17
    sget-object p1, Lio/sentry/p3;->s:Lio/sentry/protocol/H;

    iput-object p1, p0, Lio/sentry/p3;->q:Lio/sentry/protocol/H;

    const/4 p1, 0x0

    if-nez p4, :cond_0

    move-object p2, p1

    goto :goto_0

    .line 18
    :cond_0
    iget-object p2, p4, LO02;->a:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Boolean;

    :goto_0
    if-nez p4, :cond_1

    move-object p3, p1

    goto :goto_1

    .line 19
    :cond_1
    iget-object p3, p4, LO02;->b:Ljava/lang/Object;

    check-cast p3, Ljava/lang/Double;

    :goto_1
    if-nez p4, :cond_2

    goto :goto_2

    .line 20
    :cond_2
    iget-object p1, p4, LO02;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Double;

    .line 21
    :goto_2
    invoke-static {p5, p2, p3, p1}, Lio/sentry/util/b;->h(Lio/sentry/c;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)Lio/sentry/c;

    move-result-object p1

    .line 22
    iput-object p1, p0, Lio/sentry/h3;->m:Lio/sentry/c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lio/sentry/protocol/H;Ljava/lang/String;LO02;)V
    .locals 3

    .line 1
    new-instance v0, Lio/sentry/protocol/w;

    .line 2
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v1, Lio/sentry/j3;

    .line 4
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x0

    .line 5
    invoke-direct {p0, v0, v1, p3, v2}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/String;Lio/sentry/j3;)V

    .line 6
    const-string p3, "name is required"

    invoke-static {p1, p3}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lio/sentry/p3;->p:Ljava/lang/String;

    .line 7
    iput-object p2, p0, Lio/sentry/p3;->q:Lio/sentry/protocol/H;

    .line 8
    invoke-virtual {p0, p4}, Lio/sentry/h3;->a(LO02;)V

    if-nez p4, :cond_0

    move-object p1, v2

    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p4, LO02;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Boolean;

    :goto_0
    if-nez p4, :cond_1

    move-object p2, v2

    goto :goto_1

    .line 10
    :cond_1
    iget-object p2, p4, LO02;->b:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Double;

    :goto_1
    if-nez p4, :cond_2

    move-object p3, v2

    goto :goto_2

    .line 11
    :cond_2
    iget-object p3, p4, LO02;->c:Ljava/lang/Object;

    check-cast p3, Ljava/lang/Double;

    .line 12
    :goto_2
    invoke-static {v2, p1, p2, p3}, Lio/sentry/util/b;->h(Lio/sentry/c;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)Lio/sentry/c;

    move-result-object p1

    .line 13
    iput-object p1, p0, Lio/sentry/h3;->m:Lio/sentry/c;

    return-void
.end method

.method public static b(LyQ;)Lio/sentry/p3;
    .locals 8

    iget-object v0, p0, LyQ;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    iget-object v1, p0, LyQ;->f:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, Lio/sentry/c;

    iget-object v1, v7, Lio/sentry/c;->c:Ljava/lang/Double;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    move-object v6, v0

    goto :goto_1

    :cond_0
    new-instance v2, LO02;

    iget-object v3, v7, Lio/sentry/c;->d:Ljava/lang/Double;

    if-nez v3, :cond_1

    const-wide/16 v3, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    :goto_0
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    invoke-direct {v2, v0, v1, v3}, LO02;-><init>(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)V

    move-object v6, v2

    :goto_1
    new-instance v2, Lio/sentry/p3;

    iget-object v0, p0, LyQ;->b:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lio/sentry/protocol/w;

    iget-object v0, p0, LyQ;->c:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lio/sentry/j3;

    iget-object p0, p0, LyQ;->d:Ljava/lang/Object;

    move-object v5, p0

    check-cast v5, Lio/sentry/j3;

    invoke-direct/range {v2 .. v7}, Lio/sentry/p3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;LO02;Lio/sentry/c;)V

    return-object v2
.end method
