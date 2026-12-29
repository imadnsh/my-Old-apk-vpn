.class public final LdQ;
.super LmQ;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public final e:I

.field public final f:Z

.field public final g:Ljava/lang/String;

.field public final h:LhQ;

.field public final i:Z

.field public final j:I

.field public final k:I

.field public final l:I

.field public final m:Z

.field public final n:Z

.field public final o:I

.field public final p:I

.field public final q:Z

.field public final r:I

.field public final s:I

.field public final t:I

.field public final u:I

.field public final v:Z

.field public final w:Z


# direct methods
.method public constructor <init>(ILandroidx/media3/common/TrackGroup;ILhQ;IZLcQ;I)V
    .locals 5

    invoke-direct {p0, p1, p2, p3}, LmQ;-><init>(ILandroidx/media3/common/TrackGroup;I)V

    iput-object p4, p0, LdQ;->h:LhQ;

    iget-boolean p1, p4, LhQ;->d:Z

    if-eqz p1, :cond_0

    const/16 p1, 0x18

    goto :goto_0

    :cond_0
    const/16 p1, 0x10

    :goto_0
    const/4 p2, 0x0

    iput-boolean p2, p0, LdQ;->m:Z

    iget-object p3, p0, LmQ;->d:Landroidx/media3/common/Format;

    iget-object p3, p3, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    invoke-static {p3}, LoQ;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, LdQ;->g:Ljava/lang/String;

    invoke-static {p5, p2}, LUG1;->a(IZ)Z

    move-result p3

    iput-boolean p3, p0, LdQ;->i:Z

    move p3, p2

    :goto_1
    iget-object p8, p4, Landroidx/media3/common/TrackSelectionParameters;->preferredAudioLanguages:Lns0;

    invoke-virtual {p8}, Ljava/util/AbstractCollection;->size()I

    move-result p8

    const v0, 0x7fffffff

    if-ge p3, p8, :cond_2

    iget-object p8, p0, LmQ;->d:Landroidx/media3/common/Format;

    iget-object v1, p4, Landroidx/media3/common/TrackSelectionParameters;->preferredAudioLanguages:Lns0;

    invoke-interface {v1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {p8, v1, p2}, LoQ;->c(Landroidx/media3/common/Format;Ljava/lang/String;Z)I

    move-result p8

    if-lez p8, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 p3, p3, 0x1

    goto :goto_1

    :cond_2
    move p8, p2

    move p3, v0

    :goto_2
    iput p3, p0, LdQ;->k:I

    iput p8, p0, LdQ;->j:I

    iget-object p3, p0, LmQ;->d:Landroidx/media3/common/Format;

    iget p3, p3, Landroidx/media3/common/Format;->roleFlags:I

    iget p8, p4, Landroidx/media3/common/TrackSelectionParameters;->preferredAudioRoleFlags:I

    if-eqz p3, :cond_3

    if-ne p3, p8, :cond_3

    move p3, v0

    goto :goto_3

    :cond_3
    and-int/2addr p3, p8

    invoke-static {p3}, Ljava/lang/Integer;->bitCount(I)I

    move-result p3

    :goto_3
    iput p3, p0, LdQ;->l:I

    iget-object p3, p0, LmQ;->d:Landroidx/media3/common/Format;

    iget p8, p3, Landroidx/media3/common/Format;->roleFlags:I

    const/4 v1, 0x1

    if-eqz p8, :cond_5

    and-int/2addr p8, v1

    if-eqz p8, :cond_4

    goto :goto_4

    :cond_4
    move p8, p2

    goto :goto_5

    :cond_5
    :goto_4
    move p8, v1

    :goto_5
    iput-boolean p8, p0, LdQ;->n:Z

    iget p8, p3, Landroidx/media3/common/Format;->selectionFlags:I

    and-int/2addr p8, v1

    if-eqz p8, :cond_6

    move p8, v1

    goto :goto_6

    :cond_6
    move p8, p2

    :goto_6
    iput-boolean p8, p0, LdQ;->q:Z

    iget p8, p3, Landroidx/media3/common/Format;->channelCount:I

    iput p8, p0, LdQ;->r:I

    iget v2, p3, Landroidx/media3/common/Format;->sampleRate:I

    iput v2, p0, LdQ;->s:I

    iget v2, p3, Landroidx/media3/common/Format;->bitrate:I

    iput v2, p0, LdQ;->t:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_7

    iget v4, p4, Landroidx/media3/common/TrackSelectionParameters;->maxAudioBitrate:I

    if-gt v2, v4, :cond_9

    :cond_7
    if-eq p8, v3, :cond_8

    iget v2, p4, Landroidx/media3/common/TrackSelectionParameters;->maxAudioChannelCount:I

    if-gt p8, v2, :cond_9

    :cond_8
    invoke-virtual {p7, p3}, LcQ;->apply(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_9

    move p3, v1

    goto :goto_7

    :cond_9
    move p3, p2

    :goto_7
    iput-boolean p3, p0, LdQ;->f:Z

    invoke-static {}, Landroidx/media3/common/util/Util;->getSystemLanguageCodes()[Ljava/lang/String;

    move-result-object p3

    move p7, p2

    :goto_8
    array-length p8, p3

    if-ge p7, p8, :cond_b

    iget-object p8, p0, LmQ;->d:Landroidx/media3/common/Format;

    aget-object v2, p3, p7

    invoke-static {p8, v2, p2}, LoQ;->c(Landroidx/media3/common/Format;Ljava/lang/String;Z)I

    move-result p8

    if-lez p8, :cond_a

    goto :goto_9

    :cond_a
    add-int/lit8 p7, p7, 0x1

    goto :goto_8

    :cond_b
    move p8, p2

    move p7, v0

    :goto_9
    iput p7, p0, LdQ;->o:I

    iput p8, p0, LdQ;->p:I

    move p3, p2

    :goto_a
    iget-object p7, p4, Landroidx/media3/common/TrackSelectionParameters;->preferredAudioMimeTypes:Lns0;

    invoke-virtual {p7}, Ljava/util/AbstractCollection;->size()I

    move-result p7

    if-ge p3, p7, :cond_d

    iget-object p7, p0, LmQ;->d:Landroidx/media3/common/Format;

    iget-object p7, p7, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    if-eqz p7, :cond_c

    iget-object p8, p4, Landroidx/media3/common/TrackSelectionParameters;->preferredAudioMimeTypes:Lns0;

    invoke-interface {p8, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p8

    invoke-virtual {p7, p8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p7

    if-eqz p7, :cond_c

    move v0, p3

    goto :goto_b

    :cond_c
    add-int/lit8 p3, p3, 0x1

    goto :goto_a

    :cond_d
    :goto_b
    iput v0, p0, LdQ;->u:I

    and-int/lit16 p3, p5, 0x180

    const/16 p4, 0x80

    if-ne p3, p4, :cond_e

    move p3, v1

    goto :goto_c

    :cond_e
    move p3, p2

    :goto_c
    iput-boolean p3, p0, LdQ;->v:Z

    and-int/lit8 p3, p5, 0x40

    const/16 p4, 0x40

    if-ne p3, p4, :cond_f

    move p3, v1

    goto :goto_d

    :cond_f
    move p3, p2

    :goto_d
    iput-boolean p3, p0, LdQ;->w:Z

    iget-object p3, p0, LmQ;->d:Landroidx/media3/common/Format;

    iget-boolean p4, p0, LdQ;->f:Z

    iget-object p7, p0, LdQ;->h:LhQ;

    iget-boolean p8, p7, LhQ;->f:Z

    invoke-static {p5, p8}, LUG1;->a(IZ)Z

    move-result p8

    if-nez p8, :cond_10

    goto :goto_e

    :cond_10
    if-nez p4, :cond_11

    iget-boolean p8, p7, LhQ;->c:Z

    if-nez p8, :cond_11

    goto :goto_e

    :cond_11
    iget-object p8, p7, Landroidx/media3/common/TrackSelectionParameters;->audioOffloadPreferences:Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;

    iget p8, p8, Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;->audioOffloadMode:I

    const/4 v0, 0x2

    if-ne p8, v0, :cond_12

    invoke-static {p7, p5, p3}, LoQ;->g(LhQ;ILandroidx/media3/common/Format;)Z

    move-result p8

    if-nez p8, :cond_12

    goto :goto_e

    :cond_12
    invoke-static {p5, p2}, LUG1;->a(IZ)Z

    move-result p2

    if-eqz p2, :cond_14

    if-eqz p4, :cond_14

    iget p2, p3, Landroidx/media3/common/Format;->bitrate:I

    if-eq p2, v3, :cond_14

    iget-boolean p2, p7, Landroidx/media3/common/TrackSelectionParameters;->forceHighestSupportedBitrate:Z

    if-nez p2, :cond_14

    iget-boolean p2, p7, Landroidx/media3/common/TrackSelectionParameters;->forceLowestBitrate:Z

    if-nez p2, :cond_14

    iget-boolean p2, p7, LhQ;->g:Z

    if-nez p2, :cond_13

    if-nez p6, :cond_14

    :cond_13
    iget-object p2, p7, Landroidx/media3/common/TrackSelectionParameters;->audioOffloadPreferences:Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;

    iget p2, p2, Landroidx/media3/common/TrackSelectionParameters$AudioOffloadPreferences;->audioOffloadMode:I

    if-eq p2, v0, :cond_14

    and-int/2addr p1, p5

    if-eqz p1, :cond_14

    move p2, v0

    goto :goto_e

    :cond_14
    move p2, v1

    :goto_e
    iput p2, p0, LdQ;->e:I

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget v0, p0, LdQ;->e:I

    return v0
.end method

.method public final b(LmQ;)Z
    .locals 5

    check-cast p1, LdQ;

    iget-object v0, p1, LmQ;->d:Landroidx/media3/common/Format;

    iget-object v1, p0, LdQ;->h:LhQ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, LmQ;->d:Landroidx/media3/common/Format;

    iget v2, v1, Landroidx/media3/common/Format;->channelCount:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_1

    iget v4, v0, Landroidx/media3/common/Format;->channelCount:I

    if-ne v2, v4, :cond_1

    iget-boolean v2, p0, LdQ;->m:Z

    if-nez v2, :cond_0

    iget-object v2, v1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    if-eqz v2, :cond_1

    iget-object v4, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v2, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    :cond_0
    iget v1, v1, Landroidx/media3/common/Format;->sampleRate:I

    if-eq v1, v3, :cond_1

    iget v0, v0, Landroidx/media3/common/Format;->sampleRate:I

    if-ne v1, v0, :cond_1

    iget-boolean v0, p0, LdQ;->v:Z

    iget-boolean v1, p1, LdQ;->v:Z

    if-ne v0, v1, :cond_1

    iget-boolean v0, p0, LdQ;->w:Z

    iget-boolean p1, p1, LdQ;->w:Z

    if-ne v0, p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final c(LdQ;)I
    .locals 7

    iget-boolean v0, p0, LdQ;->i:Z

    iget-boolean v1, p0, LdQ;->f:Z

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    sget-object v2, LoQ;->j:LEg1;

    goto :goto_0

    :cond_0
    sget-object v2, LoQ;->j:LEg1;

    invoke-virtual {v2}, LEg1;->a()LEg1;

    move-result-object v2

    :goto_0
    iget-boolean v3, p1, LdQ;->i:Z

    iget v4, p1, LdQ;->t:I

    sget-object v5, LMA;->a:LKA;

    invoke-virtual {v5, v0, v3}, LKA;->c(ZZ)LMA;

    move-result-object v0

    iget v3, p0, LdQ;->k:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget v5, p1, LdQ;->k:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    sget-object v6, LX61;->c:LX61;

    invoke-virtual {v0, v3, v5, v6}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object v0

    iget v3, p0, LdQ;->j:I

    iget v5, p1, LdQ;->j:I

    invoke-virtual {v0, v3, v5}, LMA;->a(II)LMA;

    move-result-object v0

    iget v3, p0, LdQ;->l:I

    iget v5, p1, LdQ;->l:I

    invoke-virtual {v0, v3, v5}, LMA;->a(II)LMA;

    move-result-object v0

    iget-boolean v3, p0, LdQ;->q:Z

    iget-boolean v5, p1, LdQ;->q:Z

    invoke-virtual {v0, v3, v5}, LMA;->c(ZZ)LMA;

    move-result-object v0

    iget-boolean v3, p0, LdQ;->n:Z

    iget-boolean v5, p1, LdQ;->n:Z

    invoke-virtual {v0, v3, v5}, LMA;->c(ZZ)LMA;

    move-result-object v0

    iget v3, p0, LdQ;->o:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget v5, p1, LdQ;->o:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v0, v3, v5, v6}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object v0

    iget v3, p0, LdQ;->p:I

    iget v5, p1, LdQ;->p:I

    invoke-virtual {v0, v3, v5}, LMA;->a(II)LMA;

    move-result-object v0

    iget-boolean v3, p1, LdQ;->f:Z

    invoke-virtual {v0, v1, v3}, LMA;->c(ZZ)LMA;

    move-result-object v0

    iget v1, p0, LdQ;->u:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget v3, p1, LdQ;->u:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v1, v3, v6}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object v0

    iget-object v1, p0, LdQ;->h:LhQ;

    iget-boolean v1, v1, Landroidx/media3/common/TrackSelectionParameters;->forceLowestBitrate:Z

    iget v3, p0, LdQ;->t:I

    if-eqz v1, :cond_1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    sget-object v6, LoQ;->j:LEg1;

    invoke-virtual {v6}, LEg1;->a()LEg1;

    move-result-object v6

    invoke-virtual {v0, v1, v5, v6}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object v0

    :cond_1
    iget-boolean v1, p0, LdQ;->v:Z

    iget-boolean v5, p1, LdQ;->v:Z

    invoke-virtual {v0, v1, v5}, LMA;->c(ZZ)LMA;

    move-result-object v0

    iget-boolean v1, p0, LdQ;->w:Z

    iget-boolean v5, p1, LdQ;->w:Z

    invoke-virtual {v0, v1, v5}, LMA;->c(ZZ)LMA;

    move-result-object v0

    iget v1, p0, LdQ;->r:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget v5, p1, LdQ;->r:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v0, v1, v5, v2}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object v0

    iget v1, p0, LdQ;->s:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget v5, p1, LdQ;->s:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v0, v1, v5, v2}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object v0

    iget-object v1, p0, LdQ;->g:Ljava/lang/String;

    iget-object p1, p1, LdQ;->g:Ljava/lang/String;

    invoke-static {v1, p1}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, p1, v1, v2}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object v0

    :cond_2
    invoke-virtual {v0}, LMA;->e()I

    move-result p1

    return p1
.end method

.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, LdQ;

    invoke-virtual {p0, p1}, LdQ;->c(LdQ;)I

    move-result p1

    return p1
.end method
