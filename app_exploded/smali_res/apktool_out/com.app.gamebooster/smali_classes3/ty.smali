.class public final Lty;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoL1;


# instance fields
.field public final a:LoL1;

.field public b:Z

.field public final synthetic c:Luy;


# direct methods
.method public constructor <init>(Luy;LoL1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lty;->c:Luy;

    iput-object p2, p0, Lty;->a:LoL1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, Lty;->a:LoL1;

    invoke-interface {v0}, LoL1;->a()V

    return-void
.end method

.method public final b(Lgz2;LJM;I)I
    .locals 11

    iget-object v0, p0, Lty;->c:Luy;

    invoke-virtual {v0}, Luy;->a()Z

    move-result v1

    const/4 v2, -0x3

    if-eqz v1, :cond_0

    return v2

    :cond_0
    iget-boolean v1, p0, Lty;->b:Z

    const/4 v3, 0x4

    const/4 v4, -0x4

    if-eqz v1, :cond_1

    iput v3, p2, LWi;->b:I

    return v4

    :cond_1
    invoke-virtual {v0}, Luy;->p()J

    move-result-wide v5

    iget-object v1, p0, Lty;->a:LoL1;

    invoke-interface {v1, p1, p2, p3}, LoL1;->b(Lgz2;LJM;I)I

    move-result p3

    const/4 v1, -0x5

    const-wide/high16 v7, -0x8000000000000000L

    if-ne p3, v1, :cond_6

    iget-object p2, p1, Lgz2;->c:Ljava/lang/Object;

    check-cast p2, Landroidx/media3/common/Format;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/media3/common/Format;

    iget p3, p2, Landroidx/media3/common/Format;->encoderDelay:I

    if-nez p3, :cond_3

    iget v2, p2, Landroidx/media3/common/Format;->encoderPadding:I

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    return v1

    :cond_3
    :goto_0
    iget-wide v2, v0, Luy;->e:J

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    const/4 v3, 0x0

    if-eqz v2, :cond_4

    move p3, v3

    :cond_4
    iget-wide v4, v0, Luy;->f:J

    cmp-long v0, v4, v7

    if-eqz v0, :cond_5

    goto :goto_1

    :cond_5
    iget v3, p2, Landroidx/media3/common/Format;->encoderPadding:I

    :goto_1
    invoke-virtual {p2}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2, p3}, Landroidx/media3/common/Format$Builder;->setEncoderDelay(I)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2, v3}, Landroidx/media3/common/Format$Builder;->setEncoderPadding(I)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p2

    iput-object p2, p1, Lgz2;->c:Ljava/lang/Object;

    return v1

    :cond_6
    iget-wide v0, v0, Luy;->f:J

    cmp-long p1, v0, v7

    if-eqz p1, :cond_9

    if-ne p3, v4, :cond_7

    iget-wide v9, p2, LJM;->g:J

    cmp-long p1, v9, v0

    if-gez p1, :cond_8

    :cond_7
    if-ne p3, v2, :cond_9

    cmp-long p1, v5, v7

    if-nez p1, :cond_9

    iget-boolean p1, p2, LJM;->f:Z

    if-nez p1, :cond_9

    :cond_8
    invoke-virtual {p2}, LJM;->t()V

    iput v3, p2, LWi;->b:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lty;->b:Z

    return v4

    :cond_9
    return p3
.end method

.method public final c(J)I
    .locals 1

    iget-object v0, p0, Lty;->c:Luy;

    invoke-virtual {v0}, Luy;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, -0x3

    return p1

    :cond_0
    iget-object v0, p0, Lty;->a:LoL1;

    invoke-interface {v0, p1, p2}, LoL1;->c(J)I

    move-result p1

    return p1
.end method

.method public final isReady()Z
    .locals 1

    iget-object v0, p0, Lty;->c:Luy;

    invoke-virtual {v0}, Luy;->a()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lty;->a:LoL1;

    invoke-interface {v0}, LoL1;->isReady()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
