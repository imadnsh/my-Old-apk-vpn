.class public final LAD0;
.super LIf0;
.source "SourceFile"

# interfaces
.implements La01;


# instance fields
.field public b:I

.field public c:I

.field public d:I

.field public e:Ljava/lang/Object;

.field public f:LBD0;

.field public g:Ljava/util/List;

.field public h:Ljava/util/List;


# direct methods
.method public static e()LAD0;
    .locals 2

    new-instance v0, LAD0;

    invoke-direct {v0}, LIf0;-><init>()V

    const/4 v1, 0x1

    iput v1, v0, LAD0;->c:I

    const-string v1, ""

    iput-object v1, v0, LAD0;->e:Ljava/lang/Object;

    sget-object v1, LBD0;->b:LBD0;

    iput-object v1, v0, LAD0;->f:LBD0;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, LAD0;->g:Ljava/util/List;

    iput-object v1, v0, LAD0;->h:Ljava/util/List;

    return-object v0
.end method


# virtual methods
.method public final a()LD1;
    .locals 1

    invoke-virtual {p0}, LAD0;->d()LCD0;

    move-result-object v0

    invoke-virtual {v0}, LCD0;->isInitialized()Z

    return-object v0
.end method

.method public final b(Lez;LX40;)LIf0;
    .locals 1

    const/4 p2, 0x0

    :try_start_0
    sget-object v0, LCD0;->n:LtD0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LCD0;

    invoke-direct {v0, p1}, LCD0;-><init>(Lez;)V
    :try_end_0
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, v0}, LAD0;->f(LCD0;)V

    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    iget-object v0, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    check-cast v0, LCD0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p1

    move-object p2, v0

    :goto_0
    if-eqz p2, :cond_0

    invoke-virtual {p0, p2}, LAD0;->f(LCD0;)V

    :cond_0
    throw p1
.end method

.method public final bridge synthetic c(LUf0;)LIf0;
    .locals 0

    check-cast p1, LCD0;

    invoke-virtual {p0, p1}, LAD0;->f(LCD0;)V

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    invoke-static {}, LAD0;->e()LAD0;

    move-result-object v0

    invoke-virtual {p0}, LAD0;->d()LCD0;

    move-result-object v1

    invoke-virtual {v0, v1}, LAD0;->f(LCD0;)V

    return-object v0
.end method

.method public final d()LCD0;
    .locals 5

    new-instance v0, LCD0;

    invoke-direct {v0, p0}, LCD0;-><init>(LAD0;)V

    iget v1, p0, LAD0;->b:I

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget v2, p0, LAD0;->c:I

    iput v2, v0, LCD0;->c:I

    and-int/lit8 v2, v1, 0x2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    or-int/lit8 v3, v3, 0x2

    :cond_1
    iget v2, p0, LAD0;->d:I

    iput v2, v0, LCD0;->d:I

    and-int/lit8 v2, v1, 0x4

    const/4 v4, 0x4

    if-ne v2, v4, :cond_2

    or-int/lit8 v3, v3, 0x4

    :cond_2
    iget-object v2, p0, LAD0;->e:Ljava/lang/Object;

    iput-object v2, v0, LCD0;->e:Ljava/lang/Object;

    and-int/lit8 v2, v1, 0x8

    const/16 v4, 0x8

    if-ne v2, v4, :cond_3

    or-int/lit8 v3, v3, 0x8

    :cond_3
    iget-object v2, p0, LAD0;->f:LBD0;

    iput-object v2, v0, LCD0;->f:LBD0;

    const/16 v2, 0x10

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_4

    iget-object v1, p0, LAD0;->g:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, LAD0;->g:Ljava/util/List;

    iget v1, p0, LAD0;->b:I

    and-int/lit8 v1, v1, -0x11

    iput v1, p0, LAD0;->b:I

    :cond_4
    iget-object v1, p0, LAD0;->g:Ljava/util/List;

    iput-object v1, v0, LCD0;->g:Ljava/util/List;

    iget v1, p0, LAD0;->b:I

    const/16 v2, 0x20

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_5

    iget-object v1, p0, LAD0;->h:Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, LAD0;->h:Ljava/util/List;

    iget v1, p0, LAD0;->b:I

    and-int/lit8 v1, v1, -0x21

    iput v1, p0, LAD0;->b:I

    :cond_5
    iget-object v1, p0, LAD0;->h:Ljava/util/List;

    iput-object v1, v0, LCD0;->i:Ljava/util/List;

    iput v3, v0, LCD0;->b:I

    return-object v0
.end method

.method public final f(LCD0;)V
    .locals 4

    sget-object v0, LCD0;->m:LCD0;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, LCD0;->b:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    iget v1, p1, LCD0;->c:I

    iget v3, p0, LAD0;->b:I

    or-int/2addr v2, v3

    iput v2, p0, LAD0;->b:I

    iput v1, p0, LAD0;->c:I

    :cond_1
    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    iget v1, p1, LCD0;->d:I

    iget v3, p0, LAD0;->b:I

    or-int/2addr v2, v3

    iput v2, p0, LAD0;->b:I

    iput v1, p0, LAD0;->d:I

    :cond_2
    and-int/lit8 v1, v0, 0x4

    const/4 v2, 0x4

    if-ne v1, v2, :cond_3

    iget v1, p0, LAD0;->b:I

    or-int/2addr v1, v2

    iput v1, p0, LAD0;->b:I

    iget-object v1, p1, LCD0;->e:Ljava/lang/Object;

    iput-object v1, p0, LAD0;->e:Ljava/lang/Object;

    :cond_3
    const/16 v1, 0x8

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_4

    iget-object v0, p1, LCD0;->f:LBD0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, p0, LAD0;->b:I

    or-int/2addr v1, v2

    iput v1, p0, LAD0;->b:I

    iput-object v0, p0, LAD0;->f:LBD0;

    :cond_4
    iget-object v0, p1, LCD0;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, LAD0;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p1, LCD0;->g:Ljava/util/List;

    iput-object v0, p0, LAD0;->g:Ljava/util/List;

    iget v0, p0, LAD0;->b:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, LAD0;->b:I

    goto :goto_0

    :cond_5
    iget v0, p0, LAD0;->b:I

    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_6

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LAD0;->g:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LAD0;->g:Ljava/util/List;

    iget v0, p0, LAD0;->b:I

    or-int/2addr v0, v1

    iput v0, p0, LAD0;->b:I

    :cond_6
    iget-object v0, p0, LAD0;->g:Ljava/util/List;

    iget-object v1, p1, LCD0;->g:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    :goto_0
    iget-object v0, p1, LCD0;->i:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_a

    iget-object v0, p0, LAD0;->h:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, p1, LCD0;->i:Ljava/util/List;

    iput-object v0, p0, LAD0;->h:Ljava/util/List;

    iget v0, p0, LAD0;->b:I

    and-int/lit8 v0, v0, -0x21

    iput v0, p0, LAD0;->b:I

    goto :goto_1

    :cond_8
    iget v0, p0, LAD0;->b:I

    const/16 v1, 0x20

    and-int/2addr v0, v1

    if-eq v0, v1, :cond_9

    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LAD0;->h:Ljava/util/List;

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LAD0;->h:Ljava/util/List;

    iget v0, p0, LAD0;->b:I

    or-int/2addr v0, v1

    iput v0, p0, LAD0;->b:I

    :cond_9
    iget-object v0, p0, LAD0;->h:Ljava/util/List;

    iget-object v1, p1, LCD0;->i:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    :goto_1
    iget-object v0, p0, LIf0;->a:Lvs;

    iget-object p1, p1, LCD0;->a:Lvs;

    invoke-virtual {v0, p1}, Lvs;->b(Lvs;)Lvs;

    move-result-object p1

    iput-object p1, p0, LIf0;->a:Lvs;

    return-void
.end method
