.class public final Lxs0;
.super Lus0;
.source "SourceFile"


# instance fields
.field public final d:LX61;


# direct methods
.method public constructor <init>()V
    .locals 2

    sget-object v0, LX61;->b:LX61;

    const/4 v1, 0x4

    invoke-direct {p0, v1}, Les0;-><init>(I)V

    iput-object v0, p0, Lxs0;->d:LX61;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Les0;
    .locals 0

    invoke-super {p0, p1}, Lus0;->g(Ljava/lang/Object;)Lus0;

    return-object p0
.end method

.method public final g(Ljava/lang/Object;)Lus0;
    .locals 0

    invoke-super {p0, p1}, Lus0;->g(Ljava/lang/Object;)Lus0;

    return-object p0
.end method

.method public final bridge synthetic h()Lvs0;
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final i()LnG1;
    .locals 8

    iget-object v0, p0, Les0;->a:[Ljava/lang/Object;

    iget v1, p0, Les0;->b:I

    iget-object v2, p0, Lxs0;->d:LX61;

    const/4 v3, 0x1

    if-nez v1, :cond_0

    invoke-static {v2}, Lys0;->r(Ljava/util/Comparator;)LnG1;

    move-result-object v0

    goto :goto_1

    :cond_0
    invoke-static {v1, v0}, LeM;->m(I[Ljava/lang/Object;)V

    const/4 v4, 0x0

    invoke-static {v0, v4, v1, v2}, Ljava/util/Arrays;->sort([Ljava/lang/Object;IILjava/util/Comparator;)V

    move v4, v3

    move v5, v4

    :goto_0
    if-ge v4, v1, :cond_2

    aget-object v6, v0, v4

    add-int/lit8 v7, v5, -0x1

    aget-object v7, v0, v7

    invoke-virtual {v2, v6, v7}, LX61;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v7

    if-eqz v7, :cond_1

    add-int/lit8 v7, v5, 0x1

    aput-object v6, v0, v5

    move v5, v7

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    const/4 v4, 0x0

    invoke-static {v0, v5, v1, v4}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    array-length v1, v0

    div-int/lit8 v1, v1, 0x2

    if-ge v5, v1, :cond_3

    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    :cond_3
    new-instance v1, LnG1;

    invoke-static {v5, v0}, Lns0;->m(I[Ljava/lang/Object;)LgG1;

    move-result-object v0

    invoke-direct {v1, v0, v2}, LnG1;-><init>(Lns0;Ljava/util/Comparator;)V

    move-object v0, v1

    :goto_1
    iget-object v1, v0, LnG1;->g:Lns0;

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    iput v1, p0, Les0;->b:I

    iput-boolean v3, p0, Les0;->c:Z

    return-object v0
.end method
