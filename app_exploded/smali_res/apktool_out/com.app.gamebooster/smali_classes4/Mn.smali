.class public final LMn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVO1;


# instance fields
.field public final a:LOn;

.field public final b:J

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:J


# direct methods
.method public constructor <init>(LOn;JJJJJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMn;->a:LOn;

    iput-wide p2, p0, LMn;->b:J

    iput-wide p4, p0, LMn;->c:J

    iput-wide p6, p0, LMn;->d:J

    iput-wide p8, p0, LMn;->e:J

    iput-wide p10, p0, LMn;->f:J

    return-void
.end method


# virtual methods
.method public final d(J)LUO1;
    .locals 13

    iget-object v0, p0, LMn;->a:LOn;

    invoke-interface {v0, p1, p2}, LOn;->b(J)J

    move-result-wide v1

    iget-wide v9, p0, LMn;->e:J

    iget-wide v11, p0, LMn;->f:J

    const-wide/16 v3, 0x0

    iget-wide v5, p0, LMn;->c:J

    iget-wide v7, p0, LMn;->d:J

    invoke-static/range {v1 .. v12}, LNn;->a(JJJJJJ)J

    move-result-wide v0

    new-instance v2, LUO1;

    new-instance v3, LXO1;

    invoke-direct {v3, p1, p2, v0, v1}, LXO1;-><init>(JJ)V

    invoke-direct {v2, v3, v3}, LUO1;-><init>(LXO1;LXO1;)V

    return-object v2
.end method

.method public final g()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final k()J
    .locals 2

    iget-wide v0, p0, LMn;->b:J

    return-wide v0
.end method
