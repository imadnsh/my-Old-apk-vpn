.class public final LQh0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lan0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQh0$a;,
        LQh0$b;,
        LQh0$c;,
        LQh0$d;
    }
.end annotation


# static fields
.field public static final i:LQh0$a;

.field public static final j:I


# instance fields
.field public final a:LWl0;

.field public final b:Lum0;

.field public final c:LQh0$c;

.field public final d:Lj41;

.field public final e:LF20;

.field public f:LYh0;

.field public g:LQh0$d;

.field public h:Landroid/location/Location;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LQh0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LQh0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LQh0;->i:LQh0$a;

    const/16 v0, 0x7530

    sput v0, LQh0;->j:I

    return-void
.end method

.method public constructor <init>(LWl0;Lum0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_fusedLocationApiWrapper"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQh0;->a:LWl0;

    iput-object p2, p0, LQh0;->b:Lum0;

    new-instance p1, LQh0$c;

    invoke-direct {p1}, LQh0$c;-><init>()V

    iput-object p1, p0, LQh0;->c:LQh0$c;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, LQh0;->d:Lj41;

    new-instance p1, LF20;

    invoke-direct {p1}, LF20;-><init>()V

    iput-object p1, p0, LQh0;->e:LF20;

    return-void
.end method

.method public static final a(LQh0;Landroid/location/Location;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "GMSLocationController lastLocation: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LQh0;->h:Landroid/location/Location;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object p1, p0, LQh0;->h:Landroid/location/Location;

    iget-object p0, p0, LQh0;->e:LF20;

    new-instance v0, LSh0;

    invoke-direct {v0, p1}, LSh0;-><init>(Landroid/location/Location;)V

    invoke-virtual {p0, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method


# virtual methods
.method public final b(LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, LXh0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LXh0;

    iget v1, v0, LXh0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LXh0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LXh0;

    invoke-direct {v0, p0, p1}, LXh0;-><init>(LQh0;LyF;)V

    :goto_0
    iget-object p1, v0, LXh0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LXh0;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v1, v0, LXh0;->g:Lj41;

    iget-object v0, v0, LXh0;->f:LQh0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LXh0;->f:LQh0;

    iget-object p1, p0, LQh0;->d:Lj41;

    iput-object p1, v0, LXh0;->g:Lj41;

    iput v3, v0, LXh0;->j:I

    invoke-virtual {p1, v0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    move-object v1, p1

    :goto_1
    const/4 p1, 0x0

    :try_start_0
    iget-object v2, v0, LQh0;->g:LQh0$d;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, LQh0$d;->close()V

    iput-object p1, v0, LQh0;->g:LQh0$d;

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_4
    :goto_2
    iget-object v2, v0, LQh0;->f:LYh0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_5

    :try_start_1
    iget-object v3, v2, LYh0;->b:Ljava/lang/Class;

    const-string v4, "disconnect"

    invoke-virtual {v3, v4, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    iget-object v2, v2, LYh0;->a:Lcom/google/android/gms/common/api/GoogleApiClient;

    invoke-virtual {v3, v2, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v2

    :try_start_2
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_3
    iput-object p1, v0, LQh0;->f:LYh0;

    :cond_5
    iput-object p1, v0, LQh0;->h:Landroid/location/Location;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v1, p1}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_4
    invoke-virtual {v1, p1}, Lj41;->g(Ljava/lang/Object;)V

    throw v0
.end method

.method public final d(LyF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, LTh0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LTh0;

    iget v1, v0, LTh0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LTh0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LTh0;

    invoke-direct {v0, p0, p1}, LTh0;-><init>(LQh0;LyF;)V

    :goto_0
    iget-object p1, v0, LTh0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LTh0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, LTh0;->f:LTE1;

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

    new-instance v5, LWh0;

    const/4 v6, 0x0

    invoke-direct {v5, p0, v2, p1, v6}, LWh0;-><init>(LQh0;LTE1;LYE1;LyF;)V

    iput-object v2, v0, LTh0;->f:LTE1;

    iput v3, v0, LTh0;->i:I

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
    .locals 2

    iget-object v0, p0, LQh0;->f:LYh0;

    if-eqz v0, :cond_1

    iget-object v0, v0, LYh0;->a:Lcom/google/android/gms/common/api/GoogleApiClient;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LQh0;->b:Lum0;

    check-cast v1, Lmf0;

    invoke-virtual {v1, v0}, Lmf0;->b(Lcom/google/android/gms/common/api/GoogleApiClient;)Landroid/location/Location;

    move-result-object v0

    return-object v0

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, LTQ0;

    iget-object v0, p0, LQh0;->e:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method
