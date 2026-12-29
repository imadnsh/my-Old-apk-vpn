.class public final Lcom/ironsource/Bb;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Bb$a;
    }
.end annotation


# static fields
.field public static final d:Lcom/ironsource/Bb$a;

.field private static e:Lcom/ironsource/Bb;


# instance fields
.field private final a:Lcom/ironsource/Kb;

.field private final b:Lcom/ironsource/mediationsdk/c;

.field private final c:Lcom/ironsource/hc;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    new-instance v0, Lcom/ironsource/Bb$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/Bb$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/Bb;->d:Lcom/ironsource/Bb$a;

    new-instance v0, Lcom/ironsource/Bb;

    new-instance v1, Lcom/ironsource/Kb;

    invoke-direct {v1}, Lcom/ironsource/Kb;-><init>()V

    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v2

    const-string v3, "getInstance(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lcom/ironsource/hc;

    const/16 v10, 0x1f

    const/4 v11, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v11}, Lcom/ironsource/hc;-><init>(Lcom/ironsource/mediationsdk/c;Lcom/ironsource/Fa;Lcom/ironsource/na;Lcom/ironsource/h7;Lcom/ironsource/C4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v0, v1, v2, v4}, Lcom/ironsource/Bb;-><init>(Lcom/ironsource/Kb;Lcom/ironsource/mediationsdk/c;Lcom/ironsource/hc;)V

    sput-object v0, Lcom/ironsource/Bb;->e:Lcom/ironsource/Bb;

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/Kb;Lcom/ironsource/mediationsdk/c;Lcom/ironsource/hc;)V
    .locals 1

    const-string v0, "tools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adapterRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metaDataManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    iput-object p2, p0, Lcom/ironsource/Bb;->b:Lcom/ironsource/mediationsdk/c;

    iput-object p3, p0, Lcom/ironsource/Bb;->c:Lcom/ironsource/hc;

    return-void
.end method

.method public static final synthetic a()Lcom/ironsource/Bb;
    .locals 1

    .line 1
    sget-object v0, Lcom/ironsource/Bb;->e:Lcom/ironsource/Bb;

    return-object v0
.end method

.method public static final synthetic a(Lcom/ironsource/Bb;)V
    .locals 0

    .line 2
    sput-object p0, Lcom/ironsource/Bb;->e:Lcom/ironsource/Bb;

    return-void
.end method

.method private static final a(Lcom/ironsource/Bb;Ljava/util/Map;)V
    .locals 1

    .line 4
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    invoke-virtual {v0, p1}, Lcom/ironsource/Kb;->a(Ljava/util/Map;)V

    .line 5
    iget-object p0, p0, Lcom/ironsource/Bb;->b:Lcom/ironsource/mediationsdk/c;

    invoke-virtual {p0, p1}, Lcom/ironsource/mediationsdk/c;->a(Ljava/util/Map;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Bb;Z)V
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    invoke-virtual {v0, p1}, Lcom/ironsource/Kb;->a(Z)V

    .line 8
    iget-object p0, p0, Lcom/ironsource/Bb;->c:Lcom/ironsource/hc;

    invoke-virtual {p0, p1}, Lcom/ironsource/hc;->a(Z)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/Bb;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/Bb;->a(Lcom/ironsource/Bb;Ljava/util/Map;)V

    return-void
.end method

.method private static final b(Lcom/ironsource/Bb;Z)V
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    invoke-virtual {v0, p1}, Lcom/ironsource/Kb;->b(Z)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    invoke-virtual {v0}, Lcom/ironsource/Kb;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    iget-object p0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    invoke-virtual {p0}, Lcom/ironsource/Kb;->b()V

    .line 6
    sget-object p0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string p1, "LevelPlayPrivacySettings.setCOPPA() must be called before LevelPlay.init()"

    invoke-virtual {p0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void

    .line 7
    :cond_0
    iget-object p0, p0, Lcom/ironsource/Bb;->c:Lcom/ironsource/hc;

    invoke-virtual {p0, p1}, Lcom/ironsource/hc;->b(Z)V

    return-void
.end method

.method private static final c(Lcom/ironsource/Bb;Z)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    invoke-virtual {v0, p1}, Lcom/ironsource/Kb;->c(Z)V

    .line 3
    iget-object p0, p0, Lcom/ironsource/Bb;->b:Lcom/ironsource/mediationsdk/c;

    invoke-virtual {p0, p1}, Lcom/ironsource/mediationsdk/c;->c(Z)V

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/Bb;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Bb;->b(Lcom/ironsource/Bb;Z)V

    return-void
.end method

.method public static synthetic e(Lcom/ironsource/Bb;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Bb;->a(Lcom/ironsource/Bb;Z)V

    return-void
.end method

.method public static synthetic f(Lcom/ironsource/Bb;Z)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Bb;->c(Lcom/ironsource/Bb;Z)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    const-string v0, "networkConsents"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    new-instance v1, Ll;

    const/16 v2, 0x12

    invoke-direct {v1, v2, p0, p1}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final a(Z)V
    .locals 3

    .line 6
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    new-instance v1, Lwn;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p1, v2}, Lwn;-><init>(Lcom/ironsource/Bb;ZI)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final b(Z)V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    new-instance v1, Lwn;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lwn;-><init>(Lcom/ironsource/Bb;ZI)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final c(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ironsource/Bb;->a:Lcom/ironsource/Kb;

    new-instance v1, Lwn;

    const/4 v2, 0x2

    invoke-direct {v1, p0, p1, v2}, Lwn;-><init>(Lcom/ironsource/Bb;ZI)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method
