.class public final LVC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXj1;


# instance fields
.field public final a:LyR0;

.field public final b:Lt11;

.field public c:LMR;

.field public final d:LwR0;


# direct methods
.method public constructor <init>(LyR0;Lty2;Lt11;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVC0;->a:LyR0;

    iput-object p3, p0, LVC0;->b:Lt11;

    new-instance p2, LH;

    const/4 p3, 0x2

    invoke-direct {p2, p0, p3}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, LVC0;->d:LwR0;

    return-void
.end method


# virtual methods
.method public final a(LRc0;)Z
    .locals 3

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LVC0;->d:LwR0;

    iget-object v1, v0, LwR0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    sget-object v2, LxR0;->b:LxR0;

    if-eq v1, v2, :cond_0

    invoke-virtual {v0, p1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LUj1;

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, LVC0;->c(LRc0;)Lzr;

    move-result-object p1

    :goto_0
    if-nez p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final b(LRc0;Ljava/util/ArrayList;)V
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LVC0;->d:LwR0;

    invoke-virtual {v0, p1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p1}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    return-void
.end method

.method public final c(LRc0;)Lzr;
    .locals 3

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LGZ1;->k:Lo41;

    invoke-virtual {p1, v0}, LRc0;->c(Lo41;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    sget-object v0, Lur;->m:Lur;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lur;->a(LRc0;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LBr;->a(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v1, p0, LVC0;->a:LyR0;

    iget-object v2, p0, LVC0;->b:Lt11;

    invoke-static {p1, v1, v2, v0}, Laz0;->g(LRc0;LyR0;Ls11;Ljava/io/InputStream;)Lzr;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v1
.end method

.method public final j(LRc0;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 0

    const-string p2, "fqName"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ly00;->a:Ly00;

    return-object p1
.end method
