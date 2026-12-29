.class public final Llu0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLm0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llu0$a;
    }
.end annotation


# instance fields
.field public final a:Lkm0;

.field public final b:Lkp0;

.field public final c:LKm0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llu0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llu0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lkm0;Lkp0;LKm0;)V
    .locals 1

    const-string v0, "_databaseProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_prefs"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llu0;->a:Lkm0;

    iput-object p2, p0, Llu0;->b:Lkp0;

    iput-object p3, p0, Llu0;->c:LKm0;

    return-void
.end method


# virtual methods
.method public final a(LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, Lou0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lou0;

    iget v1, v0, Lou0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lou0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lou0;

    invoke-direct {v0, p0, p1}, Lou0;-><init>(Llu0;LyF;)V

    :goto_0
    iget-object p1, v0, Lou0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lou0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lou0;->f:Ljava/util/ArrayList;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, Lqu0;

    const/4 v5, 0x0

    invoke-direct {v4, p0, p1, v5}, Lqu0;-><init>(Llu0;Ljava/util/List;LyF;)V

    iput-object p1, v0, Lou0;->f:Ljava/util/ArrayList;

    iput v3, v0, Lou0;->i:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    return-object p1
.end method
