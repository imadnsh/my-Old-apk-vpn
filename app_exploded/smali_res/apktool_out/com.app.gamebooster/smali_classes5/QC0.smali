.class public final LQC0;
.super LhI0;
.source "SourceFile"


# static fields
.field public static final synthetic h:[LqF0;


# instance fields
.field public f:LNC0;

.field public final g:LvR0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LQC0;

    const-string v2, "customizer"

    const-string v3, "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LQC0;->h:[LqF0;

    return-void
.end method

.method public constructor <init>(LyR0;)V
    .locals 2

    sget-object v0, LOC0;->a:[LOC0;

    invoke-direct {p0, p1}, LhI0;-><init>(LyR0;)V

    new-instance v0, Ln2;

    const/16 v1, 0x8

    invoke-direct {v0, v1, p0, p1}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, LvR0;

    invoke-direct {v1, p1, v0}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v1, p0, LQC0;->g:LvR0;

    return-void
.end method


# virtual methods
.method public final K()LTC0;
    .locals 2

    sget-object v0, LQC0;->h:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, LQC0;->g:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTC0;

    return-object v0
.end method

.method public final d()Lm6;
    .locals 1

    invoke-virtual {p0}, LQC0;->K()LTC0;

    move-result-object v0

    return-object v0
.end method

.method public final m()Ljava/lang/Iterable;
    .locals 4

    invoke-super {p0}, LhI0;->m()Ljava/lang/Iterable;

    move-result-object v0

    new-instance v1, LMC0;

    invoke-virtual {p0}, LhI0;->l()Lt11;

    move-result-object v2

    const-string v3, "getBuiltInsModule(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, LhI0;->d:LyR0;

    invoke-direct {v1, v3, v2}, LMC0;-><init>(LyR0;Lt11;)V

    invoke-static {v0, v1}, Ltz;->e1(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0
.end method

.method public final q()Lpo1;
    .locals 1

    invoke-virtual {p0}, LQC0;->K()LTC0;

    move-result-object v0

    return-object v0
.end method
