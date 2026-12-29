.class public abstract Lbr1;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract a()Ljava/util/Map;
.end method

.method public abstract b(LZq1;)Ljava/lang/Object;
.end method

.method public final c()LI31;
    .locals 3

    new-instance v0, LI31;

    invoke-virtual {p0}, Lbr1;->a()Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LI31;-><init>(Ljava/util/LinkedHashMap;Z)V

    return-object v0
.end method

.method public final d()LI31;
    .locals 3

    new-instance v0, LI31;

    invoke-virtual {p0}, Lbr1;->a()Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LI31;-><init>(Ljava/util/LinkedHashMap;Z)V

    return-object v0
.end method
