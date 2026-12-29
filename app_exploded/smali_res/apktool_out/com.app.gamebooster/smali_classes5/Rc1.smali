.class public final LRc1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lte0;

.field public final b:Ljava/util/LinkedHashMap;

.field public final c:Ljava/util/LinkedHashMap;

.field public final d:Lty2;

.field public final e:Ljava/util/LinkedHashMap;

.field public final f:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(Lte0;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Lty2;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRc1;->a:Lte0;

    iput-object p2, p0, LRc1;->b:Ljava/util/LinkedHashMap;

    iput-object p3, p0, LRc1;->c:Ljava/util/LinkedHashMap;

    iput-object p4, p0, LRc1;->d:Lty2;

    iput-object p5, p0, LRc1;->e:Ljava/util/LinkedHashMap;

    iput-object p6, p0, LRc1;->f:Ljava/util/LinkedHashMap;

    return-void
.end method


# virtual methods
.method public final a()LaD;
    .locals 3

    new-instance v0, LaD;

    iget-object v1, p0, LRc1;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    iget-object v2, p0, LRc1;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-direct {v0, v1, v2}, LaD;-><init>(Ljava/util/Iterator;Ljava/util/Iterator;)V

    return-object v0
.end method

.method public final b(LRc1;)LRc1;
    .locals 10

    if-nez p1, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LRc1;

    new-instance v1, LV9;

    const/16 v2, 0x18

    invoke-direct {v1, v2, p0, p1}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v2, p0, LRc1;->b:Ljava/util/LinkedHashMap;

    iget-object v3, p1, LRc1;->b:Ljava/util/LinkedHashMap;

    invoke-static {v2, v3}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v2

    iget-object v3, p0, LRc1;->c:Ljava/util/LinkedHashMap;

    iget-object v4, p1, LRc1;->c:Ljava/util/LinkedHashMap;

    invoke-static {v3, v4}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v3

    iget-object v4, p0, LRc1;->d:Lty2;

    if-eqz v4, :cond_2

    iget-object v5, p1, LRc1;->d:Lty2;

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    new-instance v6, Lty2;

    iget-object v4, v4, Lty2;->a:Ljava/lang/Object;

    check-cast v4, [Ljava/lang/String;

    iget-object v5, v5, Lty2;->a:Ljava/lang/Object;

    check-cast v5, [Ljava/lang/String;

    const-string v7, "<this>"

    invoke-static {v4, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "elements"

    invoke-static {v5, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v7, v4

    array-length v8, v5

    add-int v9, v7, v8

    invoke-static {v4, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v4

    const/4 v9, 0x0

    invoke-static {v5, v9, v4, v7, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v4, [Ljava/lang/String;

    invoke-direct {v6, v4}, Lty2;-><init>([Ljava/lang/String;)V

    move-object v4, v6

    goto :goto_0

    :cond_2
    const/4 v4, 0x0

    :goto_0
    iget-object v5, p0, LRc1;->e:Ljava/util/LinkedHashMap;

    iget-object v6, p1, LRc1;->e:Ljava/util/LinkedHashMap;

    invoke-static {v5, v6}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v5

    iget-object v6, p0, LRc1;->f:Ljava/util/LinkedHashMap;

    iget-object p1, p1, LRc1;->f:Ljava/util/LinkedHashMap;

    invoke-static {v6, p1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v6

    invoke-direct/range {v0 .. v6}, LRc1;-><init>(Lte0;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Lty2;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V

    return-object v0
.end method
