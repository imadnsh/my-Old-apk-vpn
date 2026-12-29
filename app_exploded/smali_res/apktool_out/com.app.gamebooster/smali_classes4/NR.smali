.class public LNR;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUd;


# static fields
.field public static final synthetic b:[LqF0;


# instance fields
.field public final a:LvR0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-class v1, LNR;

    const-string v2, "annotations"

    const-string v3, "getAnnotations()Ljava/util/List;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, LNR;->b:[LqF0;

    return-void
.end method

.method public constructor <init>(LV02;Lte0;)V
    .locals 1

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, LyR0;

    new-instance v0, LvR0;

    invoke-direct {v0, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v0, p0, LNR;->a:LvR0;

    return-void
.end method


# virtual methods
.method public final M(LRc0;)Z
    .locals 0

    invoke-static {p0, p1}, LeM;->T(LUd;LRc0;)Z

    move-result p1

    return p1
.end method

.method public final Q(LRc0;)LId;
    .locals 0

    invoke-static {p0, p1}, LeM;->D(LUd;LRc0;)LId;

    move-result-object p1

    return-object p1
.end method

.method public isEmpty()Z
    .locals 2

    sget-object v0, LNR;->b:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, LNR;->a:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2

    sget-object v0, LNR;->b:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, LNR;->a:LvR0;

    invoke-static {v1, v0}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0
.end method
