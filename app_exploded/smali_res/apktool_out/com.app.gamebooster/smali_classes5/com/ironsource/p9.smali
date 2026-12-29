.class public final Lcom/ironsource/p9;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/p9$a;
    }
.end annotation


# static fields
.field private static final c:Lcom/ironsource/p9$a;

.field public static final d:Ljava/lang/String; = "pub"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final e:Ljava/lang/String; = "sdk"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final a:Lcom/ironsource/x0;

.field private b:Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/p9$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/p9$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/p9;->c:Lcom/ironsource/p9$a;

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/x0;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/p9;->a:Lcom/ironsource/x0;

    return-void
.end method

.method private static final a(Lcom/ironsource/p9;LrN0;)V
    .locals 0

    .line 22
    iget-object p0, p0, Lcom/ironsource/p9;->b:Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;->onImpressionSuccess(LrN0;)V

    :cond_0
    return-void
.end method

.method private final a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;Ljava/lang/String;)V
    .locals 2
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    .line 3
    iget-object v0, p0, Lcom/ironsource/p9;->b:Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 4
    :goto_0
    iput-object p1, p0, Lcom/ironsource/p9;->b:Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    .line 5
    iget-object v1, p0, Lcom/ironsource/p9;->a:Lcom/ironsource/x0;

    invoke-virtual {v1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v1

    if-nez p1, :cond_1

    .line 6
    invoke-virtual {v1, p2, v0}, Lcom/ironsource/Gg;->a(Ljava/lang/String;Z)V

    return-void

    .line 7
    :cond_1
    invoke-virtual {v1, v0}, Lcom/ironsource/Gg;->a(Z)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/p9;LrN0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/p9;->a(Lcom/ironsource/p9;LrN0;)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/p9;->b:Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    return-object v0
.end method

.method public final a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 1
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    .line 2
    const-string v0, "pub"

    invoke-direct {p0, p1, v0}, Lcom/ironsource/p9;->a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;Ljava/lang/String;)V

    return-void
.end method

.method public final a(LoN0;)V
    .locals 5
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/ironsource/p9;->b:Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    if-nez v0, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, LoN0;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return-void

    .line 10
    :cond_1
    new-instance v0, LrN0;

    invoke-virtual {p1}, LoN0;->q()Lorg/json/JSONObject;

    move-result-object p1

    invoke-direct {v0, p1}, LrN0;-><init>(Lorg/json/JSONObject;)V

    .line 11
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 12
    iget-object v1, p0, Lcom/ironsource/p9;->a:Lcom/ironsource/x0;

    iget-object v2, p0, Lcom/ironsource/p9;->b:Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_2
    move-object v2, v3

    :goto_1
    const-string v4, "onImpressionSuccess "

    .line 13
    invoke-static {v4, v2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x2

    .line 14
    invoke-static {v1, v2, v3, v4, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-virtual {p1, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 16
    iget-object p1, p0, Lcom/ironsource/p9;->a:Lcom/ironsource/x0;

    new-instance v1, LFA2;

    const/4 v2, 0x1

    invoke-direct {v1, v2, p0, v0}, LFA2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    .line 17
    iget-object p1, p0, Lcom/ironsource/p9;->a:Lcom/ironsource/x0;

    invoke-virtual {p1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object p1

    invoke-virtual {p1, v0}, Lcom/ironsource/Gg;->a(LrN0;)V

    return-void
.end method

.method public final b()V
    .locals 2
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    const/4 v0, 0x0

    .line 2
    const-string v1, "sdk"

    invoke-direct {p0, v0, v1}, Lcom/ironsource/p9;->a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;Ljava/lang/String;)V

    return-void
.end method
