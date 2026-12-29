.class public final LJ10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls11;


# static fields
.field public static final a:LJ10;

.field public static final b:Lo41;

.field public static final c:Ls00;

.field public static final d:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LJ10;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LJ10;->a:LJ10;

    sget-object v0, LG10;->a:[LG10;

    const-string v0, "<Error module>"

    invoke-static {v0}, Lo41;->g(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LJ10;->b:Lo41;

    sget-object v0, Ls00;->a:Ls00;

    sput-object v0, LJ10;->c:Ls00;

    sget-object v0, LLH;->g:LLH;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, LJ10;->d:Lv42;

    return-void
.end method


# virtual methods
.method public final L(LRc0;)Lck1;
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Should not be called!"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final a()LlM;
    .locals 0

    return-object p0
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final e()LhI0;
    .locals 1

    sget-object v0, LJ10;->d:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LhI0;

    return-object v0
.end method

.method public final f()LlM;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getAnnotations()LUd;
    .locals 1

    sget-object v0, LW81;->c:LTd;

    return-object v0
.end method

.method public final getName()Lo41;
    .locals 1

    sget-object v0, LJ10;->b:Lo41;

    return-object v0
.end method

.method public final h0()Ljava/util/List;
    .locals 1

    sget-object v0, LJ10;->c:Ls00;

    return-object v0
.end method

.method public final j(LRc0;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 0

    const-string p2, "fqName"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final n0(LyE;)Ljava/lang/Object;
    .locals 1

    const-string v0, "capability"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final q(Ls11;)Z
    .locals 1

    const-string v0, "targetModule"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method
