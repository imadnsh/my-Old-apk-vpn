.class public final LUi0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LM20;

.field public final b:I

.field public c:LH60;

.field public final d:Ljava/util/HashMap;

.field public final e:Ljava/util/ArrayList;

.field public final f:Ljava/util/ArrayList;

.field public final g:I

.field public final h:I

.field public final i:Z

.field public j:Lzc0;

.field public final k:Z

.field public final l:Lbc2;

.field public final m:Lcc2;

.field public final n:Ljava/util/ArrayDeque;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LM20;->c:LM20;

    iput-object v0, p0, LUi0;->a:LM20;

    const/4 v0, 0x1

    iput v0, p0, LUi0;->b:I

    sget-object v1, LG60;->a:Lz60;

    iput-object v1, p0, LUi0;->c:LH60;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, LUi0;->d:Ljava/util/HashMap;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LUi0;->e:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LUi0;->f:Ljava/util/ArrayList;

    sget-object v1, LTi0;->k:Lzc0;

    const/4 v1, 0x2

    iput v1, p0, LUi0;->g:I

    iput v1, p0, LUi0;->h:I

    iput-boolean v0, p0, LUi0;->i:Z

    sget-object v1, LTi0;->k:Lzc0;

    iput-object v1, p0, LUi0;->j:Lzc0;

    iput-boolean v0, p0, LUi0;->k:Z

    sget-object v0, LTi0;->m:Lbc2;

    iput-object v0, p0, LUi0;->l:Lbc2;

    sget-object v0, LTi0;->n:Lcc2;

    iput-object v0, p0, LUi0;->m:Lcc2;

    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v0, p0, LUi0;->n:Ljava/util/ArrayDeque;

    return-void
.end method


# virtual methods
.method public final a()LTi0;
    .locals 14

    new-instance v10, Ljava/util/ArrayList;

    iget-object v0, p0, LUi0;->e:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget-object v2, p0, LUi0;->f:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    add-int/2addr v3, v1

    add-int/lit8 v3, v3, 0x3

    invoke-direct {v10, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-static {v10}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v1}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    sget-boolean v1, LSY1;->a:Z

    iget v3, p0, LUi0;->g:I

    iget v4, p0, LUi0;->h:I

    const/4 v5, 0x2

    if-ne v3, v5, :cond_0

    if-eq v4, v5, :cond_2

    :cond_0
    new-instance v5, LKN;

    sget-object v6, LJN;->b:LIN;

    invoke-direct {v5, v6, v3, v4}, LKN;-><init>(LJN;II)V

    sget-object v6, LXf2;->a:LNf2;

    new-instance v6, LNf2;

    const-class v7, Ljava/util/Date;

    const/4 v8, 0x0

    invoke-direct {v6, v7, v5, v8}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    if-eqz v1, :cond_1

    sget-object v5, LSY1;->c:LRY1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, LKN;

    invoke-direct {v7, v5, v3, v4}, LKN;-><init>(LJN;II)V

    iget-object v5, v5, LJN;->a:Ljava/lang/Class;

    new-instance v9, LNf2;

    invoke-direct {v9, v5, v7, v8}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    sget-object v5, LSY1;->b:LRY1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, LKN;

    invoke-direct {v7, v5, v3, v4}, LKN;-><init>(LJN;II)V

    iget-object v3, v5, LJN;->a:Ljava/lang/Class;

    new-instance v4, LNf2;

    invoke-direct {v4, v3, v7, v8}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    goto :goto_0

    :cond_1
    const/4 v9, 0x0

    move-object v4, v9

    :goto_0
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v1, :cond_2

    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    move-object v1, v0

    new-instance v0, LTi0;

    move-object v3, v1

    iget-object v1, p0, LUi0;->a:LM20;

    move-object v4, v2

    iget-object v2, p0, LUi0;->c:LH60;

    move-object v5, v3

    new-instance v3, Ljava/util/HashMap;

    iget-object v6, p0, LUi0;->d:Ljava/util/HashMap;

    invoke-direct {v3, v6}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    move-object v6, v5

    iget-object v5, p0, LUi0;->j:Lzc0;

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v13, Ljava/util/ArrayList;

    iget-object v4, p0, LUi0;->n:Ljava/util/ArrayDeque;

    invoke-direct {v13, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-boolean v4, p0, LUi0;->i:Z

    iget-boolean v6, p0, LUi0;->k:Z

    iget v7, p0, LUi0;->b:I

    iget-object v11, p0, LUi0;->l:Lbc2;

    iget-object v12, p0, LUi0;->m:Lcc2;

    invoke-direct/range {v0 .. v13}, LTi0;-><init>(LM20;LH60;Ljava/util/Map;ZLzc0;ZILjava/util/List;Ljava/util/List;Ljava/util/List;Lfc2;Lfc2;Ljava/util/List;)V

    return-object v0
.end method

.method public final b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V
    .locals 6

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    instance-of v0, p2, LsC0;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_1

    instance-of v3, p2, LMB0;

    if-nez v3, :cond_1

    instance-of v3, p2, Lpf2;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    move v3, v2

    goto :goto_1

    :cond_1
    :goto_0
    move v3, v1

    :goto_1
    invoke-static {v3}, La61;->u(Z)V

    instance-of v3, p1, Ljava/lang/Class;

    if-eqz v3, :cond_3

    const-class v3, Ljava/lang/Object;

    if-eq p1, v3, :cond_2

    const-class v3, LPB0;

    move-object v4, p1

    check-cast v4, Ljava/lang/Class;

    invoke-virtual {v3, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot override built-in adapter for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_3
    :goto_2
    iget-object v3, p0, LUi0;->e:Ljava/util/ArrayList;

    if-nez v0, :cond_4

    instance-of v0, p2, LMB0;

    if-eqz v0, :cond_6

    :cond_4
    invoke-static {p1}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object v0

    invoke-virtual {v0}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v4

    invoke-virtual {v0}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v5

    if-ne v4, v5, :cond_5

    goto :goto_3

    :cond_5
    move v1, v2

    :goto_3
    new-instance v2, LCe2;

    const/4 v4, 0x0

    invoke-direct {v2, p2, v0, v1, v4}, LCe2;-><init>(Ljava/lang/Object;LRg2;ZLjava/lang/Class;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    instance-of v0, p2, Lpf2;

    if-eqz v0, :cond_7

    invoke-static {p1}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object p1

    check-cast p2, Lpf2;

    sget-object v0, LXf2;->a:LNf2;

    new-instance v0, LNf2;

    const/4 v1, 0x2

    invoke-direct {v0, p1, p2, v1}, LNf2;-><init>(Ljava/lang/Object;Lpf2;I)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    return-void
.end method

.method public final c(Lcom/adapty/internal/crossplatform/AndroidUriAdapter;)V
    .locals 4

    const-class v0, LPB0;

    const-class v1, Landroid/net/Uri;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, LCe2;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct {v0, p1, v2, v3, v1}, LCe2;-><init>(Ljava/lang/Object;LRg2;ZLjava/lang/Class;)V

    iget-object p1, p0, LUi0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot override built-in adapter for "

    invoke-static {v1, v0}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
