.class public abstract LeY1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/LinkedHashSet;

.field public static final b:Lkx;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    sget-object v0, LKC0;->a:LRc0;

    sget-object v1, LKC0;->h:LRc0;

    sget-object v2, LKC0;->i:LRc0;

    sget-object v3, LKC0;->c:LRc0;

    sget-object v4, LKC0;->d:LRc0;

    sget-object v5, LKC0;->f:LRc0;

    filled-new-array/range {v0 .. v5}, [LRc0;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LRc0;

    const-string v3, "topLevelFqName"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lkx;

    invoke-virtual {v2}, LRc0;->b()LRc0;

    move-result-object v4

    iget-object v2, v2, LRc0;->a:LSc0;

    invoke-virtual {v2}, LSc0;->f()Lo41;

    move-result-object v2

    invoke-direct {v3, v4, v2}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sput-object v1, LeY1;->a:Ljava/util/LinkedHashSet;

    sget-object v0, LKC0;->g:LRc0;

    const-string v1, "REPEATABLE_ANNOTATION"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lkx;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v2

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lkx;-><init>(LRc0;Lo41;)V

    sput-object v1, LeY1;->b:Lkx;

    return-void
.end method
