.class public final LGs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMJ;


# instance fields
.field public a:LDs;

.field public b:LS60;

.field public c:LyO;

.field public d:I


# virtual methods
.method public final a()LHs;
    .locals 8

    iget-object v0, p0, LGs;->c:LyO;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LyO;->createDataSource()LOJ;

    move-result-object v0

    move-object v4, v0

    goto :goto_0

    :cond_0
    move-object v4, v1

    :goto_0
    iget v7, p0, LGs;->d:I

    iget-object v0, p0, LGs;->a:LDs;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LDs;

    if-nez v4, :cond_1

    :goto_1
    move-object v6, v1

    goto :goto_2

    :cond_1
    new-instance v1, LFs;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDs;

    invoke-direct {v1, v0}, LFs;-><init>(LDs;)V

    goto :goto_1

    :goto_2
    new-instance v2, LHs;

    iget-object v0, p0, LGs;->b:LS60;

    invoke-virtual {v0}, LS60;->createDataSource()LOJ;

    move-result-object v5

    invoke-direct/range {v2 .. v7}, LHs;-><init>(LDs;LOJ;LOJ;LFs;I)V

    return-object v2
.end method

.method public final bridge synthetic createDataSource()LOJ;
    .locals 1

    invoke-virtual {p0}, LGs;->a()LHs;

    move-result-object v0

    return-object v0
.end method
