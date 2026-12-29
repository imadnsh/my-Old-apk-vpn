.class public abstract LiA0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;

.field public static final b:Ljava/util/List;

.field public static final c:Ljava/lang/Object;

.field public static final d:Ljava/lang/Object;

.field public static final e:Ljava/util/LinkedHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    sget-object v0, LMd;->d:LMd;

    sget-object v1, LMd;->b:LMd;

    sget-object v2, LMd;->c:LMd;

    sget-object v3, LMd;->f:LMd;

    sget-object v4, LMd;->e:LMd;

    filled-new-array {v0, v1, v2, v3, v4}, [LMd;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LiA0;->a:Ljava/util/List;

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, LiA0;->b:Ljava/util/List;

    sget-object v2, LLC0;->a:LRc0;

    new-instance v3, LhA0;

    new-instance v4, Lyc1;

    sget-object v5, Lxc1;->c:Lxc1;

    invoke-direct {v4, v5}, Lyc1;-><init>(Lxc1;)V

    check-cast v0, Ljava/util/Collection;

    const/4 v6, 0x0

    invoke-direct {v3, v4, v0, v6}, LhA0;-><init>(Lyc1;Ljava/util/Collection;Z)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, LLC0;->b:LRc0;

    new-instance v3, LhA0;

    new-instance v7, Lyc1;

    invoke-direct {v7, v5}, Lyc1;-><init>(Lxc1;)V

    invoke-direct {v3, v7, v0, v6}, LhA0;-><init>(Lyc1;Ljava/util/Collection;Z)V

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, LLC0;->c:LRc0;

    new-instance v3, LhA0;

    new-instance v7, Lyc1;

    sget-object v8, Lxc1;->a:Lxc1;

    invoke-direct {v7, v8}, Lyc1;-><init>(Lxc1;)V

    invoke-direct {v3, v7, v0}, LhA0;-><init>(Lyc1;Ljava/util/Collection;)V

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v4, v6, v0}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, LiA0;->c:Ljava/lang/Object;

    sget-object v2, LLC0;->h:LRc0;

    new-instance v3, LhA0;

    new-instance v4, Lyc1;

    invoke-direct {v4, v5}, Lyc1;-><init>(Lxc1;)V

    check-cast v1, Ljava/util/Collection;

    invoke-direct {v3, v4, v1}, LhA0;-><init>(Lyc1;Ljava/util/Collection;)V

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, LLC0;->i:LRc0;

    new-instance v3, LhA0;

    new-instance v5, Lyc1;

    sget-object v6, Lxc1;->b:Lxc1;

    invoke-direct {v5, v6}, Lyc1;-><init>(Lxc1;)V

    invoke-direct {v3, v5, v1}, LhA0;-><init>(Lyc1;Ljava/util/Collection;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v4, v1}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    invoke-static {v0, v1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    sput-object v0, LiA0;->e:Ljava/util/LinkedHashMap;

    return-void
.end method
