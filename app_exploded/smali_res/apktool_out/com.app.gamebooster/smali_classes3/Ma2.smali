.class public final LMa2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoL1;


# instance fields
.field public final a:LoL1;

.field public final b:J


# direct methods
.method public constructor <init>(LoL1;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMa2;->a:LoL1;

    iput-wide p2, p0, LMa2;->b:J

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, LMa2;->a:LoL1;

    invoke-interface {v0}, LoL1;->a()V

    return-void
.end method

.method public final b(Lgz2;LJM;I)I
    .locals 4

    iget-object v0, p0, LMa2;->a:LoL1;

    invoke-interface {v0, p1, p2, p3}, LoL1;->b(Lgz2;LJM;I)I

    move-result p1

    const/4 p3, -0x4

    if-ne p1, p3, :cond_0

    iget-wide v0, p2, LJM;->g:J

    iget-wide v2, p0, LMa2;->b:J

    add-long/2addr v0, v2

    iput-wide v0, p2, LJM;->g:J

    :cond_0
    return p1
.end method

.method public final c(J)I
    .locals 2

    iget-wide v0, p0, LMa2;->b:J

    sub-long/2addr p1, v0

    iget-object v0, p0, LMa2;->a:LoL1;

    invoke-interface {v0, p1, p2}, LoL1;->c(J)I

    move-result p1

    return p1
.end method

.method public final isReady()Z
    .locals 1

    iget-object v0, p0, LMa2;->a:LoL1;

    invoke-interface {v0}, LoL1;->isReady()Z

    move-result v0

    return v0
.end method
