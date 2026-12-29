.class public final Lcom/ironsource/lb;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/lb$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/ironsource/lb;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ironsource/lb;

    invoke-direct {v0}, Lcom/ironsource/lb;-><init>()V

    sput-object v0, Lcom/ironsource/lb;->a:Lcom/ironsource/lb;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/lb;Lcom/ironsource/x0;Lcom/ironsource/n3;Lcom/ironsource/lb$a;Lcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/E4;ILjava/lang/Object;)Lcom/ironsource/Ra;
    .locals 7

    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_0

    .line 1
    new-instance p6, Lcom/ironsource/E4$a;

    invoke-direct {p6}, Lcom/ironsource/E4$a;-><init>()V

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 2
    invoke-virtual/range {v0 .. v6}, Lcom/ironsource/lb;->a(Lcom/ironsource/x0;Lcom/ironsource/n3;Lcom/ironsource/lb$a;Lcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/E4;)Lcom/ironsource/Ra;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Lcom/ironsource/x0;Lcom/ironsource/n3;Lcom/ironsource/lb$a;Lcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/E4;)Lcom/ironsource/Ra;
    .locals 14
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    move-object/from16 v2, p2

    move-object/from16 v7, p4

    move-object/from16 v8, p5

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bannerContainer"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    move-object/from16 v1, p3

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "strategyListener"

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bannerAdUnitFactory"

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timeProvider"

    move-object/from16 v10, p6

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 4
    invoke-virtual {v1}, Lcom/ironsource/lb$a;->f()Z

    move-result v3

    invoke-virtual {v1}, Lcom/ironsource/lb$a;->d()J

    move-result-wide v4

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v9, "Creating banner strategy, isAutoRefreshEnabled: "

    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, ", refreshInterval: "

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-virtual {v0, v3}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v1}, Lcom/ironsource/lb$a;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Lcom/ironsource/Va;

    .line 8
    invoke-virtual {v1}, Lcom/ironsource/lb$a;->d()J

    move-result-wide v3

    .line 9
    invoke-virtual {v1}, Lcom/ironsource/lb$a;->e()J

    move-result-wide v5

    .line 10
    sget-object v1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v1}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/F5;->H()Z

    move-result v11

    const/16 v12, 0x40

    const/4 v13, 0x0

    const/4 v9, 0x0

    move-object v1, p1

    .line 11
    invoke-direct/range {v0 .. v13}, Lcom/ironsource/Va;-><init>(Lcom/ironsource/x0;Lcom/ironsource/n3;JJLcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/Wf;Lcom/ironsource/E4;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    .line 12
    :cond_0
    new-instance v0, Lcom/ironsource/fb;

    invoke-direct {v0, p1, v2, v8}, Lcom/ironsource/fb;-><init>(Lcom/ironsource/x0;Lcom/ironsource/n3;Lcom/ironsource/e3;)V

    .line 13
    invoke-virtual {v0, v7}, Lcom/ironsource/fb;->a(Lcom/ironsource/Sa;)V

    return-object v0
.end method
