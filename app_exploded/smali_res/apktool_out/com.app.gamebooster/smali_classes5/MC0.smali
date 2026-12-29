.class public final LMC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lfx;


# static fields
.field public static final d:LY81;

.field public static final synthetic e:[LqF0;

.field public static final f:LRc0;

.field public static final g:Lo41;

.field public static final h:Lkx;


# instance fields
.field public final a:Lt11;

.field public final b:Lkotlin/jvm/functions/Function1;

.field public final c:LvR0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LMC0;

    const-string v2, "cloneable"

    const-string v3, "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LMC0;->e:[LqF0;

    new-instance v0, LY81;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, LY81;-><init>(I)V

    sput-object v0, LMC0;->d:LY81;

    sget-object v0, LGZ1;->l:LRc0;

    sput-object v0, LMC0;->f:LRc0;

    sget-object v0, LFZ1;->c:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v1

    sput-object v1, LMC0;->g:Lo41;

    invoke-virtual {v0}, LSc0;->g()LRc0;

    move-result-object v0

    new-instance v1, Lkx;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v2

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lkx;-><init>(LRc0;Lo41;)V

    sput-object v1, LMC0;->h:Lkx;

    return-void
.end method

.method public constructor <init>(LyR0;Lt11;)V
    .locals 1

    sget-object v0, LC10;->h:LC10;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LMC0;->a:Lt11;

    iput-object v0, p0, LMC0;->b:Lkotlin/jvm/functions/Function1;

    new-instance p2, Ln2;

    const/4 v0, 0x7

    invoke-direct {p2, v0, p0, p1}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LvR0;

    invoke-direct {v0, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v0, p0, LMC0;->c:LvR0;

    return-void
.end method


# virtual methods
.method public final a(Lkx;)Ldx;
    .locals 1

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LMC0;->h:Lkx;

    invoke-virtual {p1, v0}, Lkx;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, LMC0;->e:[LqF0;

    const/4 v0, 0x0

    aget-object p1, p1, v0

    iget-object v0, p0, LMC0;->c:LvR0;

    invoke-static {v0, p1}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lgx;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final b(LRc0;)Ljava/util/Collection;
    .locals 1

    const-string v0, "packageFqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LMC0;->f:LRc0;

    invoke-virtual {p1, v0}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, LMC0;->e:[LqF0;

    const/4 v0, 0x0

    aget-object p1, p1, v0

    iget-object v0, p0, LMC0;->c:LvR0;

    invoke-static {v0, p1}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lgx;

    invoke-static {p1}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1

    :cond_0
    sget-object p1, Ly00;->a:Ly00;

    return-object p1
.end method

.method public final c(LRc0;Lo41;)Z
    .locals 1

    const-string v0, "packageFqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LMC0;->g:Lo41;

    invoke-virtual {p2, v0}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    sget-object p2, LMC0;->f:LRc0;

    invoke-virtual {p1, p2}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
