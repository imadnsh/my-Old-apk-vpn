.class public final LXU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/lang/String;

.field public d:I

.field public e:I

.field public f:Lr50;

.field public g:LYc2;


# direct methods
.method public constructor <init>(IILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LXU1;->a:I

    iput p2, p0, LXU1;->b:I

    iput-object p3, p0, LXU1;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 9

    iget p2, p0, LXU1;->e:I

    const/4 v0, -0x1

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq p2, v2, :cond_1

    if-ne p2, v1, :cond_0

    return v0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_1
    iget-object p2, p0, LXU1;->g:LYc2;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LYc2;

    const/16 v3, 0x400

    invoke-interface {p2, p1, v3, v2}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result p1

    const/4 p2, 0x0

    if-ne p1, v0, :cond_2

    iput v1, p0, LXU1;->e:I

    iget-object v2, p0, LXU1;->g:LYc2;

    iget v6, p0, LXU1;->d:I

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x1

    invoke-interface/range {v2 .. v8}, LYc2;->a(JIIILXc2;)V

    iput p2, p0, LXU1;->d:I

    return p2

    :cond_2
    iget v0, p0, LXU1;->d:I

    add-int/2addr v0, p1

    iput v0, p0, LXU1;->d:I

    return p2
.end method

.method public final b(Lp50;)Z
    .locals 6

    const/4 v0, 0x1

    const/4 v1, 0x0

    iget v2, p0, LXU1;->b:I

    iget v3, p0, LXU1;->a:I

    const/4 v4, -0x1

    if-eq v3, v4, :cond_0

    if-eq v2, v4, :cond_0

    move v4, v0

    goto :goto_0

    :cond_0
    move v4, v1

    :goto_0
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    new-instance v4, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v4, v2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    check-cast p1, LiO;

    invoke-virtual {p1, v5, v1, v2, v1}, LiO;->a([BIIZ)Z

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result p1

    if-ne p1, v3, :cond_1

    return v0

    :cond_1
    return v1
.end method

.method public final c(JJ)V
    .locals 0

    const-wide/16 p3, 0x0

    cmp-long p1, p1, p3

    const/4 p2, 0x1

    if-eqz p1, :cond_1

    iget p1, p0, LXU1;->e:I

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    iput p2, p0, LXU1;->e:I

    const/4 p1, 0x0

    iput p1, p0, LXU1;->d:I

    return-void
.end method

.method public final l(Lr50;)V
    .locals 2

    iput-object p1, p0, LXU1;->f:Lr50;

    const/16 v0, 0x400

    const/4 v1, 0x4

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object p1

    iput-object p1, p0, LXU1;->g:LYc2;

    new-instance v0, Landroidx/media3/common/Format$Builder;

    invoke-direct {v0}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v1, p0, LXU1;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v0

    invoke-interface {p1, v0}, LYc2;->c(Landroidx/media3/common/Format;)V

    iget-object p1, p0, LXU1;->f:Lr50;

    invoke-interface {p1}, Lr50;->k()V

    iget-object p1, p0, LXU1;->f:Lr50;

    new-instance v0, LcV1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1, v0}, Lr50;->h(LVO1;)V

    const/4 p1, 0x1

    iput p1, p0, LXU1;->e:I

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
