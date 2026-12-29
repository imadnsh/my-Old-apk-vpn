.class public final LHZ1;
.super LIg2;
.source "SourceFile"


# instance fields
.field public final a:LKU1;


# direct methods
.method public constructor <init>(LhI0;)V
    .locals 1

    const-string v0, "kotlinBuiltIns"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, LhI0;->p()LKU1;

    move-result-object p1

    const-string v0, "getNullableAnyType(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LHZ1;->a:LKU1;

    return-void
.end method


# virtual methods
.method public final a()LRl2;
    .locals 1

    sget-object v0, LRl2;->e:LRl2;

    return-object v0
.end method

.method public final b()LtI0;
    .locals 1

    iget-object v0, p0, LHZ1;->a:LKU1;

    return-object v0
.end method

.method public final c()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final d(LzI0;)LIg2;
    .locals 1

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method
