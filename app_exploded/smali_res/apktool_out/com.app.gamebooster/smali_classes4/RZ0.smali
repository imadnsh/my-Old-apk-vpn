.class public final LRZ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld40;


# instance fields
.field public final a:Ld40;

.field public final b:Landroidx/media3/common/TrackGroup;


# direct methods
.method public constructor <init>(Ld40;Landroidx/media3/common/TrackGroup;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRZ0;->a:Ld40;

    iput-object p2, p0, LRZ0;->b:Landroidx/media3/common/TrackGroup;

    return-void
.end method


# virtual methods
.method public final a(IJ)Z
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1, p2, p3}, Ld40;->a(IJ)Z

    move-result p1

    return p1
.end method

.method public final b()I
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->b()I

    move-result v0

    return v0
.end method

.method public final c(JLzw;Ljava/util/List;)Z
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1, p2, p3, p4}, Ld40;->c(JLzw;Ljava/util/List;)Z

    move-result p1

    return p1
.end method

.method public final d(I)Landroidx/media3/common/Format;
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1}, Ld40;->e(I)I

    move-result p1

    iget-object v0, p0, LRZ0;->b:Landroidx/media3/common/TrackGroup;

    invoke-virtual {v0, p1}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object p1

    return-object p1
.end method

.method public final disable()V
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->disable()V

    return-void
.end method

.method public final e(I)I
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1}, Ld40;->e(I)I

    move-result p1

    return p1
.end method

.method public final enable()V
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->enable()V

    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LRZ0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LRZ0;

    iget-object v1, p0, LRZ0;->a:Ld40;

    iget-object v3, p1, LRZ0;->a:Ld40;

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, LRZ0;->b:Landroidx/media3/common/TrackGroup;

    iget-object p1, p1, LRZ0;->b:Landroidx/media3/common/TrackGroup;

    invoke-virtual {v1, p1}, Landroidx/media3/common/TrackGroup;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    return v2
.end method

.method public final f(IJ)Z
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1, p2, p3}, Ld40;->f(IJ)Z

    move-result p1

    return p1
.end method

.method public final g(F)V
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1}, Ld40;->g(F)V

    return-void
.end method

.method public final h()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->h()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LRZ0;->b:Landroidx/media3/common/TrackGroup;

    invoke-virtual {v0}, Landroidx/media3/common/TrackGroup;->hashCode()I

    move-result v0

    add-int/lit16 v0, v0, 0x20f

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LRZ0;->a:Ld40;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final i()V
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->i()V

    return-void
.end method

.method public final j(I)I
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1}, Ld40;->j(I)I

    move-result p1

    return p1
.end method

.method public final k(JJJLjava/util/List;[LFX0;)V
    .locals 9

    iget-object v0, p0, LRZ0;->a:Ld40;

    move-wide v1, p1

    move-wide v3, p3

    move-wide v5, p5

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    invoke-interface/range {v0 .. v8}, Ld40;->k(JJJLjava/util/List;[LFX0;)V

    return-void
.end method

.method public final l()Landroidx/media3/common/TrackGroup;
    .locals 1

    iget-object v0, p0, LRZ0;->b:Landroidx/media3/common/TrackGroup;

    return-object v0
.end method

.method public final length()I
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->length()I

    move-result v0

    return v0
.end method

.method public final m(Z)V
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1}, Ld40;->m(Z)V

    return-void
.end method

.method public final n(JLjava/util/List;)I
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0, p1, p2, p3}, Ld40;->n(JLjava/util/List;)I

    move-result p1

    return p1
.end method

.method public final o()I
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->o()I

    move-result v0

    return v0
.end method

.method public final p()Landroidx/media3/common/Format;
    .locals 2

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->o()I

    move-result v0

    iget-object v1, p0, LRZ0;->b:Landroidx/media3/common/TrackGroup;

    invoke-virtual {v1, v0}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v0

    return-object v0
.end method

.method public final q()I
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->q()I

    move-result v0

    return v0
.end method

.method public final r()V
    .locals 1

    iget-object v0, p0, LRZ0;->a:Ld40;

    invoke-interface {v0}, Ld40;->r()V

    return-void
.end method
