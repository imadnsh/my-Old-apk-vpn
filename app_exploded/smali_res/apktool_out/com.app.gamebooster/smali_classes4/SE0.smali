.class public final LSE0;
.super LoE0;
.source "SourceFile"


# static fields
.field public static final synthetic g:[LqF0;


# instance fields
.field public final c:LHF1;

.field public final d:LHF1;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LFt1;

    const-class v1, LSE0;

    const-string v2, "kotlinClass"

    const-string v3, "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "scope"

    const-string v5, "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v3

    const-string v5, "members"

    const-string v6, "getMembers()Ljava/util/Collection;"

    invoke-static {v1, v5, v6, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x3

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v3, v2, v0

    const/4 v0, 0x2

    aput-object v1, v2, v0

    sput-object v2, LSE0;->g:[LqF0;

    return-void
.end method

.method public constructor <init>(LTE0;)V
    .locals 4

    invoke-direct {p0, p1}, LoE0;-><init>(LrE0;)V

    new-instance v0, LPE0;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LPE0;-><init>(LTE0;I)V

    const/4 v1, 0x0

    invoke-static {v1, v0}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object v0

    iput-object v0, p0, LSE0;->c:LHF1;

    new-instance v0, LQE0;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, LQE0;-><init>(LSE0;I)V

    invoke-static {v1, v0}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object v0

    iput-object v0, p0, LSE0;->d:LHF1;

    sget-object v0, LOM0;->b:LOM0;

    new-instance v2, LRE0;

    invoke-direct {v2, p0, p1}, LRE0;-><init>(LSE0;LTE0;)V

    invoke-static {v0, v2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v2

    iput-object v2, p0, LSE0;->e:Ljava/lang/Object;

    new-instance v2, LQE0;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LQE0;-><init>(LSE0;I)V

    invoke-static {v0, v2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, LSE0;->f:Ljava/lang/Object;

    new-instance v0, LRE0;

    invoke-direct {v0, p1, p0}, LRE0;-><init>(LTE0;LSE0;)V

    invoke-static {v1, v0}, LYI;->w(Lmt;Lte0;)LHF1;

    return-void
.end method
