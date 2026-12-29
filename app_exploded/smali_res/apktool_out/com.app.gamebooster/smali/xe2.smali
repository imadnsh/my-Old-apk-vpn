.class public final Lxe2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile e:LeJ;


# instance fields
.field public final a:LBy;

.field public final b:LBy;

.field public final c:LhM1;

.field public final d:Lzk2;


# direct methods
.method public constructor <init>(LBy;LBy;LhM1;Lzk2;LXu2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lxe2;->a:LBy;

    iput-object p2, p0, Lxe2;->b:LBy;

    iput-object p3, p0, Lxe2;->c:LhM1;

    iput-object p4, p0, Lxe2;->d:Lzk2;

    iget-object p1, p5, LXu2;->a:Ljava/util/concurrent/Executor;

    new-instance p2, LZn2;

    const/4 p3, 0x5

    invoke-direct {p2, p5, p3}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static a()Lxe2;
    .locals 2

    sget-object v0, Lxe2;->e:LeJ;

    if-eqz v0, :cond_0

    iget-object v0, v0, LeJ;->g:Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lxe2;

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Not initialized!"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static b(Landroid/content/Context;)V
    .locals 3

    sget-object v0, Lxe2;->e:LeJ;

    if-nez v0, :cond_1

    const-class v0, Lxe2;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lxe2;->e:LeJ;

    if-nez v1, :cond_0

    new-instance v1, LDz2;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, LDz2;-><init>(I)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p0, v1, LDz2;->b:Landroid/content/Context;

    invoke-virtual {v1}, LDz2;->s()LeJ;

    move-result-object p0

    sput-object p0, Lxe2;->e:LeJ;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    return-void
.end method


# virtual methods
.method public final c(LE00;)Lwe2;
    .locals 6

    new-instance v0, Lwe2;

    if-eqz p1, :cond_0

    sget-object v1, Lys;->d:Ljava/util/Set;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v1

    goto :goto_0

    :cond_0
    new-instance v1, LL00;

    const-string v2, "proto"

    invoke-direct {v1, v2}, LL00;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    :goto_0
    invoke-static {}, LXk;->a()LHS;

    move-result-object v2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "cct"

    iput-object v3, v2, LHS;->a:Ljava/lang/Object;

    check-cast p1, Lys;

    iget-object v3, p1, Lys;->a:Ljava/lang/String;

    iget-object p1, p1, Lys;->b:Ljava/lang/String;

    if-nez p1, :cond_1

    if-nez v3, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    if-nez p1, :cond_2

    const-string p1, ""

    :cond_2
    const-string v4, "1$"

    const-string v5, "\\"

    invoke-static {v4, v3, v5, p1}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v3, "UTF-8"

    invoke-static {v3}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    :goto_1
    iput-object p1, v2, LHS;->b:Ljava/lang/Object;

    invoke-virtual {v2}, LHS;->l()LXk;

    move-result-object p1

    invoke-direct {v0, v1, p1, p0}, Lwe2;-><init>(Ljava/util/Set;LXk;Lxe2;)V

    return-object v0
.end method
