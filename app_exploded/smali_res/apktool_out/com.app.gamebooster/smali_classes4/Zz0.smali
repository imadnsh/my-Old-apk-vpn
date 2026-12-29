.class public LZz0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCq1;


# static fields
.field public static final synthetic e:[LqF0;


# instance fields
.field public final a:LRc0;

.field public final b:LIX1;

.field public final c:LvR0;

.field public final d:LYz0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LZz0;

    const-string v2, "type"

    const-string v3, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LZz0;->e:[LqF0;

    return-void
.end method

.method public constructor <init>(LTs;LdF1;LRc0;)V
    .locals 2

    const-string v0, "c"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    const-string v1, "fqName"

    invoke-static {p3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LZz0;->a:LRc0;

    if-eqz p2, :cond_0

    iget-object p3, v0, LsA0;->j:LU81;

    invoke-virtual {p3, p2}, LU81;->m(LlA0;)LsK1;

    move-result-object p3

    goto :goto_0

    :cond_0
    sget-object p3, LIX1;->j9:Ltd1;

    :goto_0
    iput-object p3, p0, LZz0;->b:LIX1;

    iget-object p3, v0, LsA0;->a:LV02;

    new-instance v0, Ln2;

    const/4 v1, 0x6

    invoke-direct {v0, v1, p1, p0}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast p3, LyR0;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LvR0;

    invoke-direct {p1, p3, v0}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p1, p0, LZz0;->c:LvR0;

    if-eqz p2, :cond_1

    invoke-virtual {p2}, LdF1;->b()Ljava/util/ArrayList;

    move-result-object p1

    invoke-static {p1}, Ltz;->R0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LYz0;

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    iput-object p1, p0, LZz0;->d:LYz0;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 1

    sget-object v0, Lt00;->a:Lt00;

    return-object v0
.end method

.method public final b()LRc0;
    .locals 1

    iget-object v0, p0, LZz0;->a:LRc0;

    return-object v0
.end method

.method public final getSource()LIX1;
    .locals 1

    iget-object v0, p0, LZz0;->b:LIX1;

    return-object v0
.end method

.method public final getType()LtI0;
    .locals 2

    sget-object v0, LZz0;->e:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, LZz0;->c:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKU1;

    return-object v0
.end method
