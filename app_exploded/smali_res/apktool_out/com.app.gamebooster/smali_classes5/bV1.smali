.class public final LbV1;
.super LAm;
.source "SourceFile"


# instance fields
.field public final h:LSJ;

.field public final i:LMJ;

.field public final j:Landroidx/media3/common/Format;

.field public final k:J

.field public final l:LXO;

.field public final m:Z

.field public final n:LRU1;

.field public final o:Landroidx/media3/common/MediaItem;

.field public p:Lud2;


# direct methods
.method public constructor <init>(Landroidx/media3/common/MediaItem$SubtitleConfiguration;LMJ;LXO;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-direct {v0}, LAm;-><init>()V

    move-object/from16 v2, p2

    iput-object v2, v0, LbV1;->i:LMJ;

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v6, v0, LbV1;->k:J

    move-object/from16 v2, p3

    iput-object v2, v0, LbV1;->l:LXO;

    const/4 v2, 0x1

    iput-boolean v2, v0, LbV1;->m:Z

    new-instance v2, Landroidx/media3/common/MediaItem$Builder;

    invoke-direct {v2}, Landroidx/media3/common/MediaItem$Builder;-><init>()V

    sget-object v3, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    invoke-virtual {v2, v3}, Landroidx/media3/common/MediaItem$Builder;->setUri(Landroid/net/Uri;)Landroidx/media3/common/MediaItem$Builder;

    move-result-object v2

    iget-object v3, v1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->uri:Landroid/net/Uri;

    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroidx/media3/common/MediaItem$Builder;->setMediaId(Ljava/lang/String;)Landroidx/media3/common/MediaItem$Builder;

    move-result-object v2

    invoke-static {v1}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroidx/media3/common/MediaItem$Builder;->setSubtitleConfigurations(Ljava/util/List;)Landroidx/media3/common/MediaItem$Builder;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroidx/media3/common/MediaItem$Builder;->setTag(Ljava/lang/Object;)Landroidx/media3/common/MediaItem$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/media3/common/MediaItem$Builder;->build()Landroidx/media3/common/MediaItem;

    move-result-object v2

    iput-object v2, v0, LbV1;->o:Landroidx/media3/common/MediaItem;

    new-instance v4, Landroidx/media3/common/Format$Builder;

    invoke-direct {v4}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v5, v1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->mimeType:Ljava/lang/String;

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    const-string v5, "text/x-unknown"

    :goto_0
    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v5, v1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->language:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v5, v1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->selectionFlags:I

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setSelectionFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v5, v1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->roleFlags:I

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v5, v1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->label:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setLabel(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v5, v1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->id:Ljava/lang/String;

    if-eqz v5, :cond_1

    move-object v3, v5

    :cond_1
    invoke-virtual {v4, v3}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v3

    iput-object v3, v0, LbV1;->j:Landroidx/media3/common/Format;

    sget-object v14, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    iget-object v9, v1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->uri:Landroid/net/Uri;

    const-string v1, "The uri must be set."

    invoke-static {v9, v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v8, LSJ;

    const-wide/16 v10, 0x0

    const/4 v12, 0x1

    const/4 v13, 0x0

    const-wide/16 v15, 0x0

    const-wide/16 v17, -0x1

    const/16 v19, 0x0

    const/16 v20, 0x1

    invoke-direct/range {v8 .. v20}, LSJ;-><init>(Landroid/net/Uri;JI[BLjava/util/Map;JJLjava/lang/String;I)V

    iput-object v8, v0, LbV1;->h:LSJ;

    new-instance v1, LRU1;

    const/16 v16, 0x0

    move-object/from16 v18, v2

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    const-wide/16 v12, 0x0

    const/4 v14, 0x1

    const/4 v15, 0x0

    const/16 v17, 0x0

    move-wide v8, v6

    invoke-direct/range {v1 .. v19}, LRU1;-><init>(JJJJJJZZZLW81;Landroidx/media3/common/MediaItem;Landroidx/media3/common/MediaItem$LiveConfiguration;)V

    iput-object v1, v0, LbV1;->n:LRU1;

    return-void
.end method


# virtual methods
.method public final a()Landroidx/media3/common/MediaItem;
    .locals 1

    iget-object v0, p0, LbV1;->o:Landroidx/media3/common/MediaItem;

    return-object v0
.end method

.method public final c(LrY0;LQM;J)LmY0;
    .locals 10

    new-instance v0, LaV1;

    iget-object v3, p0, LbV1;->p:Lud2;

    new-instance v8, LwY0;

    iget-object p2, p0, LAm;->c:LwY0;

    iget-object p2, p2, LwY0;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 p3, 0x0

    invoke-direct {v8, p2, p3, p1}, LwY0;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    iget-boolean v9, p0, LbV1;->m:Z

    iget-object v1, p0, LbV1;->h:LSJ;

    iget-object v2, p0, LbV1;->i:LMJ;

    iget-object v4, p0, LbV1;->j:Landroidx/media3/common/Format;

    iget-wide v5, p0, LbV1;->k:J

    iget-object v7, p0, LbV1;->l:LXO;

    invoke-direct/range {v0 .. v9}, LaV1;-><init>(LSJ;LMJ;Lud2;Landroidx/media3/common/Format;JLXO;LwY0;Z)V

    return-object v0
.end method

.method public final d()V
    .locals 0

    return-void
.end method

.method public final h(LmY0;)V
    .locals 1

    check-cast p1, LaV1;

    iget-object p1, p1, LaV1;->i:LHS;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LHS;->P(LhQ0;)V

    return-void
.end method

.method public final p(Lud2;)V
    .locals 0

    iput-object p1, p0, LbV1;->p:Lud2;

    iget-object p1, p0, LbV1;->n:LRU1;

    invoke-virtual {p0, p1}, LAm;->q(Landroidx/media3/common/Timeline;)V

    return-void
.end method

.method public final s()V
    .locals 0

    return-void
.end method
