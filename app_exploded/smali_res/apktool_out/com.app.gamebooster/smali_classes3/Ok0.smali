.class public final LOk0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lan0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LOk0$a;,
        LOk0$b;
    }
.end annotation


# instance fields
.field public final a:LWl0;

.field public final b:LOk0$a;

.field public final c:Lj41;

.field public final d:LF20;

.field public e:Lcom/huawei/hms/location/FusedLocationProviderClient;


# direct methods
.method public constructor <init>(LWl0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOk0;->a:LWl0;

    new-instance p1, LOk0$a;

    invoke-direct {p1}, LOk0$a;-><init>()V

    iput-object p1, p0, LOk0;->b:LOk0$a;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, LOk0;->c:Lj41;

    new-instance p1, LF20;

    invoke-direct {p1}, LF20;-><init>()V

    iput-object p1, p0, LOk0;->d:LF20;

    return-void
.end method


# virtual methods
.method public final d(LyF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, LSk0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LSk0;

    iget v1, v0, LSk0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LSk0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LSk0;

    invoke-direct {v0, p0, p1}, LSk0;-><init>(LOk0;LyF;)V

    :goto_0
    iget-object p1, v0, LSk0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LSk0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, LSk0;->f:LTE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LYE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p0, p1, LYE1;->a:Ljava/lang/Object;

    new-instance v2, LTE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    sget-object v4, LJU;->a:LAP;

    sget-object v4, LIO;->b:LIO;

    new-instance v5, LUk0;

    const/4 v6, 0x0

    invoke-direct {v5, p0, v2, p1, v6}, LUk0;-><init>(LOk0;LTE1;LYE1;LyF;)V

    iput-object v2, v0, LSk0;->f:LTE1;

    iput v3, v0, LSk0;->i:I

    invoke-static {v4, v5, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, v2

    :goto_1
    iget-boolean p1, v0, LTE1;->a:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final getLastLocation()Landroid/location/Location;
    .locals 4

    iget-object v0, p0, LOk0;->e:Lcom/huawei/hms/location/FusedLocationProviderClient;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, LRk0;

    invoke-direct {v3, v0, v2, v1}, LRk0;-><init>(Lcom/huawei/hms/location/FusedLocationProviderClient;LYE1;LyF;)V

    const/4 v0, 0x1

    invoke-static {v3, v0}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    iget-object v0, v2, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    return-object v0
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, LTQ0;

    iget-object v0, p0, LOk0;->d:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method
