.class public abstract LaA0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo41;

.field public static final b:Lo41;

.field public static final c:Lo41;

.field public static final d:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const-string v0, "message"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LaA0;->a:Lo41;

    const-string v0, "allowedTargets"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LaA0;->b:Lo41;

    const-string v0, "value"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LaA0;->c:Lo41;

    sget-object v0, LFZ1;->t:LRc0;

    sget-object v1, LKC0;->c:LRc0;

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v0, LFZ1;->w:LRc0;

    sget-object v1, LKC0;->d:LRc0;

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v0, LFZ1;->x:LRc0;

    sget-object v1, LKC0;->f:LRc0;

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3, v4}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, LaA0;->d:Ljava/lang/Object;

    return-void
.end method

.method public static a(LRc0;LbA0;LTs;)LCq1;
    .locals 2

    const-string v0, "kotlinName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationOwner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LFZ1;->m:LRc0;

    invoke-virtual {p0, v0}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, LKC0;->e:LRc0;

    const-string v1, "DEPRECATED_ANNOTATION"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, v0}, LbA0;->a(LRc0;)LdF1;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, LjA0;

    invoke-direct {p0, v0, p2}, LjA0;-><init>(LdF1;LTs;)V

    return-object p0

    :cond_1
    :goto_0
    sget-object v0, LaA0;->d:Ljava/lang/Object;

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LRc0;

    if-eqz p0, :cond_2

    invoke-interface {p1, p0}, LbA0;->a(LRc0;)LdF1;

    move-result-object p0

    if-eqz p0, :cond_2

    const/4 p1, 0x0

    invoke-static {p2, p0, p1}, LaA0;->b(LTs;LdF1;Z)LCq1;

    move-result-object p0

    return-object p0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method public static b(LTs;LdF1;Z)LCq1;
    .locals 3

    const-string v0, "annotation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LdF1;->a:Ljava/lang/annotation/Annotation;

    invoke-static {v0}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v0

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v0

    sget-object v1, LKC0;->c:LRc0;

    const-string v2, "TARGET_ANNOTATION"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkx;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance p2, LFA0;

    invoke-direct {p2, p1, p0}, LFA0;-><init>(LdF1;LTs;)V

    return-object p2

    :cond_0
    sget-object v1, LKC0;->d:LRc0;

    const-string v2, "RETENTION_ANNOTATION"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkx;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance p2, LtA0;

    invoke-direct {p2, p1, p0}, LtA0;-><init>(LdF1;LTs;)V

    return-object p2

    :cond_1
    sget-object v1, LKC0;->f:LRc0;

    const-string v2, "DOCUMENTED_ANNOTATION"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkx;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance p2, LZz0;

    sget-object v0, LFZ1;->x:LRc0;

    invoke-direct {p2, p0, p1, v0}, LZz0;-><init>(LTs;LdF1;LRc0;)V

    return-object p2

    :cond_2
    sget-object v1, LKC0;->e:LRc0;

    const-string v2, "DEPRECATED_ANNOTATION"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    invoke-virtual {v0, v1}, Lkx;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    const/4 p0, 0x0

    return-object p0

    :cond_3
    new-instance v0, LRK0;

    invoke-direct {v0, p0, p1, p2}, LRK0;-><init>(LTs;LdF1;Z)V

    return-object v0
.end method
