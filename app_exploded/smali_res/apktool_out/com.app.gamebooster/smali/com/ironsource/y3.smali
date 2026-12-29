.class public abstract Lcom/ironsource/y3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/X0;
.implements Lcom/ironsource/k2;
.implements Lcom/ironsource/L0;
.implements Lcom/ironsource/Yb;
.implements Lcom/ironsource/Yc;
.implements Lcom/ironsource/o;
.implements Lcom/ironsource/fh;
.implements Lcom/ironsource/H3;
.implements Lcom/ironsource/Nd;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/y3$f;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Smash:",
        "Lcom/ironsource/z3<",
        "*>;",
        "Listener::Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ironsource/X0;",
        "Lcom/ironsource/k2;",
        "Lcom/ironsource/L0;",
        "Lcom/ironsource/Yb;",
        "Lcom/ironsource/Yc;",
        "Lcom/ironsource/o;",
        "Lcom/ironsource/fh;",
        "Lcom/ironsource/H3;",
        "Lcom/ironsource/Nd;"
    }
.end annotation


# instance fields
.field private A:Ljava/lang/Boolean;

.field private B:Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

.field private C:Lcom/ironsource/Fa;

.field final D:Lcom/ironsource/c9;

.field final E:Lcom/ironsource/c9$a;

.field protected final F:Lcom/ironsource/c8;

.field private final G:Lcom/ironsource/c8$a;

.field private H:Z

.field private I:Lcom/ironsource/kg;

.field private J:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private K:Lcom/ironsource/la;

.field protected a:Lcom/ironsource/eh;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ironsource/eh<",
            "TSmash;>;"
        }
    .end annotation
.end field

.field protected b:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/ironsource/s2$a;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter<",
            "*T",
            "Listener;",
            ">;>;"
        }
    .end annotation
.end field

.field protected d:Lcom/ironsource/mediationsdk/e;

.field protected e:Lcom/ironsource/s2;

.field protected f:I

.field protected g:Ljava/lang/String;

.field protected h:Lorg/json/JSONObject;

.field protected i:Lcom/ironsource/H2;

.field protected j:Lcom/ironsource/Cd;

.field protected k:Z

.field private l:Lcom/ironsource/environment/NetworkStateReceiver;

.field protected m:Lcom/ironsource/rf;

.field protected n:Lcom/ironsource/w5;

.field protected o:Lcom/ironsource/w5;

.field protected p:Lcom/ironsource/V;

.field protected q:Lcom/ironsource/y3$f;

.field protected r:Lcom/ironsource/W0;

.field protected s:Lcom/ironsource/d6;

.field protected t:Lcom/ironsource/M0;

.field protected u:Lcom/ironsource/S0;

.field protected v:Lcom/ironsource/r;

.field protected w:Lcom/ironsource/ua;

.field protected x:Ljava/util/UUID;

.field protected final y:Ljava/lang/Object;

.field private z:J


# direct methods
.method public constructor <init>(Lcom/ironsource/V;Lcom/ironsource/Fa;Lcom/ironsource/ua;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/ironsource/dc;->o0()Lcom/ironsource/Y7;

    move-result-object v1

    .line 2
    invoke-static {}, Lcom/ironsource/dc;->f0()Lcom/ironsource/X7;

    move-result-object v2

    move-object v0, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    .line 3
    invoke-direct/range {v0 .. v5}, Lcom/ironsource/y3;-><init>(Lcom/ironsource/Y7;Lcom/ironsource/X7;Lcom/ironsource/V;Lcom/ironsource/Fa;Lcom/ironsource/ua;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/Y7;Lcom/ironsource/X7;Lcom/ironsource/V;Lcom/ironsource/Fa;Lcom/ironsource/ua;)V
    .locals 3

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lcom/ironsource/y3;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    const-string v0, ""

    iput-object v0, p0, Lcom/ironsource/y3;->g:Ljava/lang/String;

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/ironsource/y3;->k:Z

    .line 8
    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    const-wide/16 v1, 0x0

    .line 9
    iput-wide v1, p0, Lcom/ironsource/y3;->z:J

    .line 10
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lcom/ironsource/y3;->J:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/y3;->x:Ljava/util/UUID;

    .line 12
    invoke-interface {p1}, Lcom/ironsource/Y7;->s()Lcom/ironsource/c9;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/y3;->D:Lcom/ironsource/c9;

    .line 13
    invoke-interface {p2}, Lcom/ironsource/X7;->i()Lcom/ironsource/c9$a;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/y3;->E:Lcom/ironsource/c9$a;

    .line 14
    invoke-interface {p1}, Lcom/ironsource/Y7;->x()Lcom/ironsource/c8;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/y3;->F:Lcom/ironsource/c8;

    .line 15
    invoke-interface {p2}, Lcom/ironsource/X7;->z()Lcom/ironsource/c8$a;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/y3;->G:Lcom/ironsource/c8$a;

    .line 16
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "adUnit = "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {p3}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", loading mode = "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p3}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/U0;->a()Lcom/ironsource/U0$a;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 19
    invoke-virtual {p1, p2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 20
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    invoke-virtual {p3}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " initiated object per waterfall mode"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 22
    invoke-static {p2}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->i(Ljava/lang/String;)V

    .line 23
    new-instance p2, Lcom/ironsource/w5;

    invoke-direct {p2}, Lcom/ironsource/w5;-><init>()V

    .line 24
    invoke-direct {p0, p3}, Lcom/ironsource/y3;->a(Lcom/ironsource/V;)Lcom/ironsource/la;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/y3;->K:Lcom/ironsource/la;

    .line 25
    iput-object p5, p0, Lcom/ironsource/y3;->w:Lcom/ironsource/ua;

    .line 26
    iput-object p3, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 27
    new-instance p5, Lcom/ironsource/M0;

    .line 28
    invoke-virtual {p3}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    sget-object v1, Lcom/ironsource/M0$b;->a:Lcom/ironsource/M0$b;

    invoke-direct {p5, v0, v1, p0}, Lcom/ironsource/M0;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;Lcom/ironsource/L0;)V

    iput-object p5, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    .line 29
    invoke-virtual {p0}, Lcom/ironsource/y3;->d()Lcom/ironsource/S0;

    move-result-object p5

    iput-object p5, p0, Lcom/ironsource/y3;->u:Lcom/ironsource/S0;

    .line 30
    invoke-virtual {p0}, Lcom/ironsource/y3;->e()Lcom/ironsource/W0;

    move-result-object p5

    iput-object p5, p0, Lcom/ironsource/y3;->r:Lcom/ironsource/W0;

    .line 31
    sget-object p5, Lcom/ironsource/y3$f;->a:Lcom/ironsource/y3$f;

    invoke-virtual {p0, p5}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;)V

    .line 32
    iput-object p4, p0, Lcom/ironsource/y3;->C:Lcom/ironsource/Fa;

    .line 33
    new-instance p4, Lcom/ironsource/eh;

    iget-object p5, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 34
    invoke-virtual {p5}, Lcom/ironsource/V;->d()Lcom/ironsource/J2;

    move-result-object p5

    invoke-virtual {p5}, Lcom/ironsource/J2;->f()Ljava/util/ArrayList;

    move-result-object p5

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 35
    invoke-virtual {v0}, Lcom/ironsource/V;->d()Lcom/ironsource/J2;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/J2;->i()I

    move-result v0

    invoke-direct {p4, p5, v0, p0}, Lcom/ironsource/eh;-><init>(Ljava/util/List;ILcom/ironsource/fh;)V

    iput-object p4, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    .line 36
    iget-object p4, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p4, p4, Lcom/ironsource/M0;->e:Lcom/ironsource/q9;

    .line 37
    invoke-virtual {p0}, Lcom/ironsource/y3;->l()Ljava/lang/String;

    move-result-object p5

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/U0;->a()Lcom/ironsource/U0$a;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 38
    invoke-virtual {p4, p5, v0}, Lcom/ironsource/q9;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    new-instance p4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p4, p0, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    const/4 p4, 0x0

    .line 40
    iput-object p4, p0, Lcom/ironsource/y3;->j:Lcom/ironsource/Cd;

    .line 41
    invoke-virtual {p0}, Lcom/ironsource/y3;->D()V

    .line 42
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object p4

    iput-object p4, p0, Lcom/ironsource/y3;->h:Lorg/json/JSONObject;

    .line 43
    iget-object p4, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p4}, Lcom/ironsource/V;->q()Z

    move-result p4

    if-eqz p4, :cond_0

    .line 44
    new-instance p4, Lcom/ironsource/mediationsdk/f;

    iget-object p5, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 45
    invoke-virtual {p5}, Lcom/ironsource/V;->d()Lcom/ironsource/J2;

    move-result-object p5

    invoke-static {}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->d()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p4, p5, v0}, Lcom/ironsource/mediationsdk/f;-><init>(Lcom/ironsource/J2;Ljava/lang/String;)V

    .line 46
    new-instance p5, Lcom/ironsource/mediationsdk/e;

    invoke-direct {p5, p4}, Lcom/ironsource/mediationsdk/e;-><init>(Lcom/ironsource/mediationsdk/f;)V

    iput-object p5, p0, Lcom/ironsource/y3;->d:Lcom/ironsource/mediationsdk/e;

    .line 47
    :cond_0
    new-instance p4, Lcom/ironsource/s2;

    iget-object p5, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 48
    invoke-virtual {p5}, Lcom/ironsource/V;->j()Ljava/util/List;

    move-result-object p5

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 49
    invoke-virtual {v0}, Lcom/ironsource/V;->d()Lcom/ironsource/J2;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/J2;->c()I

    move-result v0

    invoke-direct {p4, p5, v0}, Lcom/ironsource/s2;-><init>(Ljava/util/List;I)V

    iput-object p4, p0, Lcom/ironsource/y3;->e:Lcom/ironsource/s2;

    .line 50
    invoke-direct {p0}, Lcom/ironsource/y3;->p()V

    .line 51
    invoke-direct {p0}, Lcom/ironsource/y3;->o()V

    .line 52
    new-instance p4, Lcom/ironsource/w5;

    invoke-direct {p4}, Lcom/ironsource/w5;-><init>()V

    iput-object p4, p0, Lcom/ironsource/y3;->n:Lcom/ironsource/w5;

    .line 53
    sget-object p4, Lcom/ironsource/y3$f;->b:Lcom/ironsource/y3$f;

    invoke-virtual {p0, p4}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;)V

    .line 54
    new-instance p4, Lcom/ironsource/d6;

    invoke-virtual {p3}, Lcom/ironsource/V;->a()I

    move-result p3

    invoke-direct {p4, p3, p0}, Lcom/ironsource/d6;-><init>(ILcom/ironsource/o;)V

    iput-object p4, p0, Lcom/ironsource/y3;->s:Lcom/ironsource/d6;

    .line 55
    new-instance p3, Lcom/ironsource/r;

    invoke-direct {p3}, Lcom/ironsource/r;-><init>()V

    iput-object p3, p0, Lcom/ironsource/y3;->v:Lcom/ironsource/r;

    .line 56
    iget-object p3, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p3, p3, Lcom/ironsource/M0;->e:Lcom/ironsource/q9;

    invoke-static {p2}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide p4

    invoke-virtual {p3, p4, p5}, Lcom/ironsource/q9;->a(J)V

    .line 57
    iget-object p2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p2}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/U0;->e()Z

    move-result p2

    if-eqz p2, :cond_1

    .line 58
    const-string p2, "first automatic load"

    invoke-virtual {p1, p2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 59
    invoke-virtual {p0}, Lcom/ironsource/y3;->x()V

    :cond_1
    return-void
.end method

.method private A()V
    .locals 2

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/y3;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    new-instance v0, Lcom/ironsource/y3$d;

    invoke-direct {v0, p0}, Lcom/ironsource/y3$d;-><init>(Lcom/ironsource/y3;)V

    invoke-static {v0}, Landroid/os/AsyncTask;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private B()Lcom/ironsource/lh;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ironsource/lh<",
            "TSmash;>;"
        }
    .end annotation

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose()V

    iget-object v0, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    invoke-virtual {v0}, Lcom/ironsource/eh;->b()Ljava/util/List;

    move-result-object v0

    new-instance v1, Lcom/ironsource/kh;

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-direct {v1, v2}, Lcom/ironsource/kh;-><init>(Lcom/ironsource/V;)V

    invoke-virtual {v1, v0}, Lcom/ironsource/kh;->d(Ljava/util/List;)Lcom/ironsource/lh;

    move-result-object v0

    return-object v0
.end method

.method private C()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/y3;->v:Lcom/ironsource/r;

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/r;->a(Lcom/ironsource/mediationsdk/IronSource$a;Z)V

    return-void
.end method

.method private H()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/y3;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    sget-object v2, Lcom/ironsource/y3$f;->c:Lcom/ironsource/y3$f;

    if-ne v1, v2, :cond_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v2}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lcom/ironsource/y3;->J:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, Lcom/ironsource/y3;->n:Lcom/ironsource/w5;

    invoke-static {v0}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v0

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->d()Lcom/ironsource/J2;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/J2;->k()J

    move-result-wide v2

    sub-long/2addr v2, v0

    const-wide/16 v0, 0x0

    cmp-long v0, v2, v0

    if-lez v0, :cond_1

    new-instance v0, Ljava/util/Timer;

    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    new-instance v1, Lcom/ironsource/y3$c;

    invoke-direct {v1, p0}, Lcom/ironsource/y3$c;-><init>(Lcom/ironsource/y3;)V

    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    return-void

    :cond_1
    invoke-direct {p0}, Lcom/ironsource/y3;->A()V

    return-void

    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method private I()V
    .locals 2

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/y3;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/ironsource/y3;->g()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0}, Lcom/ironsource/y3;->j()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/ironsource/y3;->a(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method private a(Lcom/ironsource/V;)Lcom/ironsource/la;
    .locals 0

    .line 2
    const/4 p1, 0x0

    return-object p1
.end method

.method private a(Lcom/ironsource/H2;Ljava/lang/String;)Lcom/ironsource/z3;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/H2;",
            "Ljava/lang/String;",
            ")TSmash;"
        }
    .end annotation

    .line 64
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p1}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/V;->a(Ljava/lang/String;)Lcom/ironsource/mediationsdk/model/NetworkSettings;

    move-result-object v3

    const/4 v0, 0x0

    if-eqz v3, :cond_1

    .line 65
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 66
    invoke-virtual {v2}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    invoke-virtual {p0}, Lcom/ironsource/y3;->h()Ljava/util/UUID;

    move-result-object v4

    invoke-virtual {v1, v3, v2, v4}, Lcom/ironsource/mediationsdk/c;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;

    .line 67
    invoke-virtual {p0, v3}, Lcom/ironsource/y3;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v4

    if-eqz v4, :cond_0

    .line 68
    iget-object v0, p0, Lcom/ironsource/y3;->D:Lcom/ironsource/c9;

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ironsource/c9;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v5

    move-object v2, p0

    move-object v7, p1

    move-object v6, p2

    .line 69
    invoke-virtual/range {v2 .. v7}, Lcom/ironsource/y3;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;ILjava/lang/String;Lcom/ironsource/H2;)Lcom/ironsource/z3;

    move-result-object p1

    .line 70
    iget-object p2, v2, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 71
    invoke-virtual {v7}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lcom/ironsource/s2$a;->a:Lcom/ironsource/s2$a;

    .line 72
    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1

    :cond_0
    move-object v2, p0

    .line 73
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "addSmashToWaterfall - could not load ad adapter for "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 74
    invoke-virtual {v3}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 75
    invoke-virtual {p0, p2}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 76
    invoke-virtual {p1, p2}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-object v0

    :cond_1
    move-object v2, p0

    move-object v7, p1

    .line 77
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "could not find matching provider settings for auction response item - item = "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    invoke-virtual {v7}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " state = "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, v2, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 79
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 80
    iget-object p2, v2, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p2, p2, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    invoke-virtual {p2, p1}, Lcom/ironsource/Gg;->i(Ljava/lang/String;)V

    return-object v0
.end method

.method private a(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 45
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "waterfall.size() = "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 46
    iget-object v0, p0, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    const/4 v2, 0x0

    .line 49
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_2

    .line 50
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ironsource/H2;

    .line 51
    invoke-direct {p0, v3, p2}, Lcom/ironsource/y3;->a(Lcom/ironsource/H2;Ljava/lang/String;)Lcom/ironsource/z3;

    move-result-object v4

    if-eqz v4, :cond_0

    .line 52
    invoke-virtual {v1, v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    invoke-virtual {v4}, Lcom/ironsource/z3;->l()I

    move-result v4

    invoke-virtual {p0, v3, v4}, Lcom/ironsource/y3;->a(Lcom/ironsource/H2;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    if-eq v2, v3, :cond_1

    .line 55
    const-string v3, ","

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 57
    invoke-virtual {v2}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/U0;->a()Lcom/ironsource/U0$a;

    move-result-object v2

    .line 58
    invoke-virtual {p1, v2, v1, p2}, Lcom/ironsource/eh;->a(Lcom/ironsource/U0$a;Ljava/util/concurrent/CopyOnWriteArrayList;Ljava/lang/String;)V

    .line 59
    iget-object p1, p0, Lcom/ironsource/y3;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 60
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "updateWaterfall() - next waterfall is "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 61
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public static bridge synthetic a(Lcom/ironsource/y3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ironsource/y3;->A()V

    return-void
.end method

.method private a(Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 107
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "auction waterfallString = "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 108
    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_0

    .line 109
    const-string p1, "auction failed - no candidates"

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 110
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p1, p1, Lcom/ironsource/M0;->h:Lcom/ironsource/j2;

    const/16 p2, 0x3ed

    const-string p3, "No candidates available for auctioning"

    invoke-virtual {p1, p2, p3}, Lcom/ironsource/j2;->a(ILjava/lang/String;)V

    .line 111
    iget-object p1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 112
    invoke-virtual {p1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object p1

    invoke-static {p1}, Lcom/ironsource/I0;->e(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result p1

    .line 113
    const-string p2, "no available ad to load"

    invoke-virtual {p0, p1, p2, v2}, Lcom/ironsource/y3;->a(ILjava/lang/String;Z)V

    return-void

    .line 114
    :cond_0
    iget-object v1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v1, v1, Lcom/ironsource/M0;->h:Lcom/ironsource/j2;

    invoke-virtual {v1, p3}, Lcom/ironsource/j2;->b(Ljava/lang/String;)V

    .line 115
    iget-object p3, p0, Lcom/ironsource/y3;->d:Lcom/ironsource/mediationsdk/e;

    if-eqz p3, :cond_2

    .line 116
    iget-object p3, p0, Lcom/ironsource/y3;->D:Lcom/ironsource/c9;

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-interface {p3, v0}, Lcom/ironsource/c9;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result p3

    .line 117
    new-instance v0, Lcom/ironsource/mediationsdk/h;

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 118
    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ironsource/mediationsdk/h;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;)V

    .line 119
    invoke-static {}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->g()Z

    move-result v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/h;->b(Z)V

    .line 120
    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/h;->a(Ljava/util/Map;)V

    .line 121
    invoke-virtual {v0, p2}, Lcom/ironsource/mediationsdk/h;->a(Ljava/util/List;)V

    .line 122
    iget-object p1, p0, Lcom/ironsource/y3;->e:Lcom/ironsource/s2;

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/h;->a(Lcom/ironsource/s2;)V

    .line 123
    invoke-virtual {v0, p3}, Lcom/ironsource/mediationsdk/h;->a(I)V

    .line 124
    iget-object p1, p0, Lcom/ironsource/y3;->w:Lcom/ironsource/ua;

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/h;->a(Lcom/ironsource/ua;)V

    .line 125
    iget-boolean p1, p0, Lcom/ironsource/y3;->H:Z

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/h;->d(Z)V

    .line 126
    iget-object p1, p0, Lcom/ironsource/y3;->I:Lcom/ironsource/kg;

    if-eqz p1, :cond_1

    .line 127
    invoke-virtual {p1}, Lcom/ironsource/kg;->c()Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 v2, 0x1

    .line 128
    :cond_1
    invoke-virtual {v0, v2}, Lcom/ironsource/mediationsdk/h;->e(Z)V

    .line 129
    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/environment/ContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    .line 130
    invoke-virtual {p0, p1, v0, p0}, Lcom/ironsource/y3;->a(Landroid/content/Context;Lcom/ironsource/mediationsdk/h;Lcom/ironsource/k2;)V

    return-void

    .line 131
    :cond_2
    const-string p1, "mAuctionHandler is null"

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method private a(Ljava/util/Map;Ljava/util/List;Ljava/lang/StringBuilder;Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/StringBuilder;",
            "Ljava/util/List<",
            "Lcom/ironsource/G3;",
            ">;)V"
        }
    .end annotation

    .line 99
    invoke-interface {p4}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 100
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/y3;->a(Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V

    return-void

    .line 101
    :cond_0
    new-instance v0, Lcom/ironsource/J3;

    invoke-direct {v0}, Lcom/ironsource/J3;-><init>()V

    .line 102
    new-instance v2, Lcom/ironsource/y3$e;

    invoke-direct {v2, p0, p1, p3, p2}, Lcom/ironsource/y3$e;-><init>(Lcom/ironsource/y3;Ljava/util/Map;Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 103
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p1, p1, Lcom/ironsource/M0;->g:Lcom/ironsource/Cg;

    invoke-virtual {p1}, Lcom/ironsource/Cg;->a()V

    .line 104
    iget-object p1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 105
    invoke-virtual {p1}, Lcom/ironsource/V;->e()J

    move-result-wide v3

    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    move-object v1, p4

    .line 106
    invoke-virtual/range {v0 .. v5}, Lcom/ironsource/J3;->a(Ljava/util/List;Lcom/ironsource/J3$b;JLjava/util/concurrent/TimeUnit;)V

    return-void
.end method

.method private a(Lorg/json/JSONObject;)V
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 269
    const-string v1, "isAdUnitCapped"

    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    .line 270
    :cond_0
    iget-object v1, p0, Lcom/ironsource/y3;->v:Lcom/ironsource/r;

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    invoke-virtual {v1, v2, v0}, Lcom/ironsource/r;->a(Lcom/ironsource/mediationsdk/IronSource$a;Z)V

    .line 271
    invoke-direct {p0, p1}, Lcom/ironsource/y3;->b(Lorg/json/JSONObject;)V

    return-void
.end method

.method private b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/mediationsdk/model/NetworkSettings;",
            "Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 84
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 85
    :try_start_0
    const-string v1, "provider"

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderDefaultInstance()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    const-string v1, "providerAdapterVersion"

    invoke-interface {p2}, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;->getAdapterVersion()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    const-string v1, "providerSDKVersion"

    invoke-interface {p2}, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;->getNetworkSDKVersion()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    const-string p2, "spId"

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getSubProviderId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    const-string p2, "instanceType"

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getInstanceType(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    const-string p2, "programmatic"

    invoke-direct {p0}, Lcom/ironsource/y3;->m()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p2

    .line 91
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, p2}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 92
    invoke-static {}, Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;->getLogger()Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;

    move-result-object v1

    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "getProviderEventData "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderDefaultInstance()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 94
    invoke-virtual {v1, v2, p1, p2}, Lcom/ironsource/mediationsdk/logger/IronSourceLoggerManager;->logException(Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static bridge synthetic b(Lcom/ironsource/y3;Ljava/util/HashMap;Ljava/util/ArrayList;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ironsource/y3;->a(Ljava/util/Map;Ljava/util/List;Ljava/lang/StringBuilder;Ljava/util/List;)V

    return-void
.end method

.method private b(Ljava/util/Map;Ljava/util/List;Ljava/lang/StringBuilder;Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/StringBuilder;",
            "Ljava/util/List<",
            "Lcom/ironsource/G3;",
            ">;)V"
        }
    .end annotation

    .line 5
    iget-object p1, p0, Lcom/ironsource/y3;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 6
    iget-object p1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p1}, Lcom/ironsource/V;->j()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lcom/ironsource/mediationsdk/model/NetworkSettings;

    .line 7
    iget-object v0, p0, Lcom/ironsource/y3;->I:Lcom/ironsource/kg;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 8
    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    .line 9
    invoke-virtual {v0, v7, v1}, Lcom/ironsource/kg;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 10
    :cond_1
    new-instance v0, Lcom/ironsource/qf;

    .line 11
    invoke-virtual {v7}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 12
    invoke-virtual {v2}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    invoke-virtual {v7, v2}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getMaxAdsPerSession(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v2

    invoke-direct {v0, v1, v2}, Lcom/ironsource/qf;-><init>(Ljava/lang/String;I)V

    .line 13
    iget-object v1, p0, Lcom/ironsource/y3;->m:Lcom/ironsource/rf;

    invoke-virtual {v1, v0}, Lcom/ironsource/rf;->b(Lcom/ironsource/b9$b;)Z

    move-result v0

    if-nez v0, :cond_5

    .line 14
    invoke-direct {p0, v7}, Lcom/ironsource/y3;->e(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, v7, v0}, Lcom/ironsource/y3;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Ljava/lang/String;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;

    move-result-object v4

    .line 16
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-virtual {v7, v0}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->isBidder(Lcom/ironsource/mediationsdk/IronSource$a;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 17
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 18
    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-virtual {p0}, Lcom/ironsource/y3;->h()Ljava/util/UUID;

    move-result-object v2

    .line 19
    invoke-virtual {v0, v7, v1, v2}, Lcom/ironsource/mediationsdk/c;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;

    move-result-object v0

    .line 20
    invoke-virtual {p0, v7, v0}, Lcom/ironsource/y3;->c(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Lcom/ironsource/I3;

    move-result-object v5

    if-eqz v5, :cond_2

    .line 21
    new-instance v1, Lcom/ironsource/G3;

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 22
    invoke-virtual {v0}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-virtual {v7, v0}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getInstanceType(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v2

    .line 23
    invoke-virtual {v7}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v3

    move-object v6, p0

    invoke-direct/range {v1 .. v7}, Lcom/ironsource/G3;-><init>(ILjava/lang/String;Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;Lcom/ironsource/I3;Lcom/ironsource/H3;Lcom/ironsource/mediationsdk/model/NetworkSettings;)V

    .line 24
    invoke-interface {p4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    move-object v6, p0

    if-nez v0, :cond_3

    .line 25
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "prepareAuctionCandidates - could not load network adapter "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 26
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "network adapter "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {v7}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " does not implementing BiddingDataInterface"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 28
    :goto_1
    iget-object v1, v6, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v1, v1, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    invoke-virtual {v1, v0}, Lcom/ironsource/Gg;->g(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_4
    move-object v6, p0

    .line 29
    invoke-virtual {v7}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    iget-object v0, v6, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 31
    invoke-virtual {v0}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-virtual {v7, v0}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getInstanceType(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v0

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v7}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    const-string v0, ","

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_0

    :cond_5
    move-object v6, p0

    goto/16 :goto_0

    :cond_6
    move-object v6, p0

    return-void
.end method

.method private b(Lorg/json/JSONObject;)V
    .locals 5

    const-string v0, "bidderExclusive"

    const-string v1, "parallelLoad"

    const-string v2, "failed to update loading configuration for"

    const/4 v3, 0x0

    if-nez p1, :cond_0

    .line 52
    iget-object p1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p1, v3}, Lcom/ironsource/V;->b(Z)V

    .line 53
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "loading configuration from auction response is null, using the following: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 54
    invoke-virtual {v1}, Lcom/ironsource/V;->r()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 55
    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 56
    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    .line 57
    :cond_0
    :try_start_0
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 58
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    if-lez v1, :cond_1

    .line 59
    iget-object v4, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v4, v1}, Lcom/ironsource/V;->a(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    .line 60
    :cond_1
    :goto_0
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 61
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    .line 62
    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1, v0}, Lcom/ironsource/V;->a(Z)V

    .line 63
    :cond_2
    const-string v0, "showPriorityEnabled"

    .line 64
    invoke-virtual {p1, v0, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p1

    .line 65
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0, p1}, Lcom/ironsource/V;->b(Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->r()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    .line 67
    :goto_1
    :try_start_1
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 68
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 69
    invoke-virtual {v2}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " Error: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 71
    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    iget-object p1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p1}, Lcom/ironsource/V;->r()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :goto_2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->r()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 73
    throw p1
.end method

.method private b(Lcom/ironsource/J0;)Z
    .locals 13

    .line 37
    new-instance v0, Ljava/util/ArrayList;

    sget-object v1, Lcom/ironsource/J0;->a:Lcom/ironsource/J0;

    sget-object v2, Lcom/ironsource/J0;->e:Lcom/ironsource/J0;

    sget-object v3, Lcom/ironsource/J0;->L:Lcom/ironsource/J0;

    sget-object v4, Lcom/ironsource/J0;->P:Lcom/ironsource/J0;

    sget-object v5, Lcom/ironsource/J0;->N:Lcom/ironsource/J0;

    sget-object v6, Lcom/ironsource/J0;->E:Lcom/ironsource/J0;

    sget-object v7, Lcom/ironsource/J0;->F:Lcom/ironsource/J0;

    sget-object v8, Lcom/ironsource/J0;->G:Lcom/ironsource/J0;

    sget-object v9, Lcom/ironsource/J0;->H:Lcom/ironsource/J0;

    sget-object v10, Lcom/ironsource/J0;->I:Lcom/ironsource/J0;

    sget-object v11, Lcom/ironsource/J0;->J:Lcom/ironsource/J0;

    sget-object v12, Lcom/ironsource/J0;->K:Lcom/ironsource/J0;

    filled-new-array/range {v1 .. v12}, [Lcom/ironsource/J0;

    move-result-object v1

    .line 38
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 39
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public static bridge synthetic c(Lcom/ironsource/y3;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/y3;->a(Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V

    return-void
.end method

.method private c(Lcom/ironsource/J0;)Z
    .locals 15

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    sget-object v1, Lcom/ironsource/J0;->g:Lcom/ironsource/J0;

    sget-object v2, Lcom/ironsource/J0;->i:Lcom/ironsource/J0;

    sget-object v3, Lcom/ironsource/J0;->j:Lcom/ironsource/J0;

    sget-object v4, Lcom/ironsource/J0;->O:Lcom/ironsource/J0;

    sget-object v5, Lcom/ironsource/J0;->M:Lcom/ironsource/J0;

    sget-object v6, Lcom/ironsource/J0;->N:Lcom/ironsource/J0;

    sget-object v7, Lcom/ironsource/J0;->U:Lcom/ironsource/J0;

    sget-object v8, Lcom/ironsource/J0;->u:Lcom/ironsource/J0;

    sget-object v9, Lcom/ironsource/J0;->n:Lcom/ironsource/J0;

    sget-object v10, Lcom/ironsource/J0;->p:Lcom/ironsource/J0;

    sget-object v11, Lcom/ironsource/J0;->v:Lcom/ironsource/J0;

    sget-object v12, Lcom/ironsource/J0;->k:Lcom/ironsource/J0;

    sget-object v13, Lcom/ironsource/J0;->h:Lcom/ironsource/J0;

    sget-object v14, Lcom/ironsource/J0;->y:Lcom/ironsource/J0;

    filled-new-array/range {v1 .. v14}, [Lcom/ironsource/J0;

    move-result-object v1

    .line 13
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    move-object/from16 v1, p1

    .line 14
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method private c(Z)Z
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/y3;->A:Ljava/lang/Boolean;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/ironsource/y3;->r()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    if-nez p1, :cond_2

    .line 4
    iget-object p1, p0, Lcom/ironsource/y3;->A:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    return v1
.end method

.method public static bridge synthetic d(Lcom/ironsource/y3;Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ironsource/y3;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method private d(Lcom/ironsource/mediationsdk/model/NetworkSettings;)V
    .locals 5

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 3
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    .line 4
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Start initializing provider "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " on thread "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 5
    invoke-virtual {p0, v2}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 6
    invoke-virtual {v0, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->o()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/ironsource/y3;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Ljava/lang/String;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;

    move-result-object v0

    .line 8
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 9
    invoke-virtual {v3}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v3

    invoke-virtual {p0}, Lcom/ironsource/y3;->h()Ljava/util/UUID;

    move-result-object v4

    invoke-virtual {v2, p1, v3, v4}, Lcom/ironsource/mediationsdk/c;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 10
    :try_start_0
    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/environment/ContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    const/4 v4, 0x0

    invoke-interface {v2, v0, v3, v4}, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;->init(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;Landroid/content/Context;Lcom/ironsource/mediationsdk/adunit/adapter/listener/NetworkInitializationListener;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 11
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 12
    iget-object v2, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v2, v2, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "initProvider - exception while calling networkAdapter.init with "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " - "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 14
    invoke-virtual {v2, v0}, Lcom/ironsource/Gg;->g(Ljava/lang/String;)V

    .line 15
    :cond_0
    :goto_0
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 16
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    .line 17
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Done initializing provider "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void
.end method

.method private d(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Z
    .locals 3

    .line 20
    iget-object v0, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 21
    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v2

    .line 22
    invoke-virtual {v0, p2, v1, v2}, Lcom/ironsource/eh;->a(Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    return p1

    .line 23
    :cond_0
    iget-object p2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p2}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->isBidder(Lcom/ironsource/mediationsdk/IronSource$a;)Z

    move-result p2

    invoke-virtual {p1, p2}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->shouldEarlyInit(Z)Z

    move-result p1

    return p1
.end method

.method public static bridge synthetic e(Lcom/ironsource/y3;Ljava/util/HashMap;Ljava/util/ArrayList;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ironsource/y3;->b(Ljava/util/Map;Ljava/util/List;Ljava/lang/StringBuilder;Ljava/util/List;)V

    return-void
.end method

.method private e(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Z
    .locals 10

    .line 3
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 4
    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-virtual {p0}, Lcom/ironsource/y3;->h()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/ironsource/mediationsdk/c;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;

    move-result-object v8

    .line 5
    instance-of v0, v8, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterSettingsInterface;

    if-eqz v0, :cond_0

    .line 6
    iget-object v3, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 7
    invoke-virtual {v0}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/U0;->a()Lcom/ironsource/U0$a;

    move-result-object v4

    .line 8
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v5

    .line 9
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderTypeForReflection()Ljava/lang/String;

    move-result-object v6

    .line 10
    invoke-virtual {p0, p1, v8}, Lcom/ironsource/y3;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Lcom/ironsource/mediationsdk/LoadWhileShowSupportState;

    move-result-object v7

    iget-object p1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 11
    invoke-virtual {p1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v9

    .line 12
    invoke-virtual/range {v3 .. v9}, Lcom/ironsource/eh;->a(Lcom/ironsource/U0$a;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/mediationsdk/LoadWhileShowSupportState;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;Lcom/ironsource/mediationsdk/IronSource$a;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public static bridge synthetic f(Lcom/ironsource/y3;Lcom/ironsource/mediationsdk/model/NetworkSettings;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ironsource/y3;->d(Lcom/ironsource/mediationsdk/model/NetworkSettings;)V

    return-void
.end method

.method private g()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 3
    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->j()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/mediationsdk/model/NetworkSettings;

    .line 4
    iget-object v3, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v3}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->isBidder(Lcom/ironsource/mediationsdk/IronSource$a;)Z

    move-result v3

    if-nez v3, :cond_0

    .line 5
    invoke-direct {p0, v2}, Lcom/ironsource/y3;->e(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_0

    .line 6
    :cond_1
    new-instance v3, Lcom/ironsource/qf;

    .line 7
    invoke-virtual {v2}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 8
    invoke-virtual {v5}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v5

    invoke-virtual {v2, v5}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getMaxAdsPerSession(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v2

    invoke-direct {v3, v4, v2}, Lcom/ironsource/qf;-><init>(Ljava/lang/String;I)V

    .line 9
    iget-object v2, p0, Lcom/ironsource/y3;->m:Lcom/ironsource/rf;

    invoke-virtual {v2, v3}, Lcom/ironsource/rf;->b(Lcom/ironsource/b9$b;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    .line 10
    :cond_2
    new-instance v2, Lcom/ironsource/H2;

    invoke-virtual {v3}, Lcom/ironsource/qf;->c()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/ironsource/H2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    return-object v0
.end method

.method public static bridge synthetic g(Lcom/ironsource/y3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ironsource/y3;->y()V

    return-void
.end method

.method private m()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method private o()V
    .locals 6

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/y3;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->j()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/mediationsdk/model/NetworkSettings;

    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v4}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v4

    invoke-virtual {p0}, Lcom/ironsource/y3;->h()Ljava/util/UUID;

    move-result-object v5

    invoke-virtual {v3, v2, v4, v5}, Lcom/ironsource/mediationsdk/c;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;

    move-result-object v3

    invoke-direct {p0, v2, v3}, Lcom/ironsource/y3;->d(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance v3, Lcom/ironsource/y3$b;

    invoke-direct {v3, p0, v2}, Lcom/ironsource/y3$b;-><init>(Lcom/ironsource/y3;Lcom/ironsource/mediationsdk/model/NetworkSettings;)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    sget-object v1, Lcom/ironsource/environment/thread/IronSourceThreadManager;->INSTANCE:Lcom/ironsource/environment/thread/IronSourceThreadManager;

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->k()Z

    move-result v2

    iget-object v3, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v3}, Lcom/ironsource/V;->p()Z

    move-result v3

    invoke-virtual {v1, v2, v3, v0}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->executeTasks(ZZLjava/util/List;)V

    return-void
.end method

.method private p()V
    .locals 6

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->j()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/mediationsdk/model/NetworkSettings;

    new-instance v3, Lcom/ironsource/qf;

    invoke-virtual {v2}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v5}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v5

    invoke-virtual {v2, v5}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getMaxAdsPerSession(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v2

    invoke-direct {v3, v4, v2}, Lcom/ironsource/qf;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/ironsource/rf;

    invoke-direct {v1}, Lcom/ironsource/rf;-><init>()V

    iput-object v1, p0, Lcom/ironsource/y3;->m:Lcom/ironsource/rf;

    invoke-virtual {v1, v0}, Lcom/ironsource/rf;->a(Ljava/util/List;)V

    return-void
.end method

.method private y()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/y3;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/U0;->e()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, Lcom/ironsource/y3;->m:Lcom/ironsource/rf;

    invoke-virtual {v2}, Lcom/ironsource/rf;->a()Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v2, "all smashes are capped"

    invoke-virtual {p0, v2}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-static {v0}, Lcom/ironsource/I0;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v0

    const/4 v3, 0x0

    invoke-virtual {p0, v0, v2, v3}, Lcom/ironsource/y3;->a(ILjava/lang/String;Z)V

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p0}, Lcom/ironsource/y3;->q()Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    sget-object v3, Lcom/ironsource/y3$f;->f:Lcom/ironsource/y3$f;

    if-ne v2, v3, :cond_1

    const-string v0, "load cannot be invoked while showing an ad"

    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    new-instance v2, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    iget-object v3, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v3}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v3

    invoke-static {v3}, Lcom/ironsource/I0;->d(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v3

    invoke-direct {v2, v3, v0}, Lcom/ironsource/mediationsdk/logger/IronSourceError;-><init>(ILjava/lang/String;)V

    invoke-virtual {p0, v2}, Lcom/ironsource/y3;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    monitor-exit v1

    return-void

    :cond_1
    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/U0;->a()Lcom/ironsource/U0$a;

    move-result-object v2

    sget-object v3, Lcom/ironsource/U0$a;->e:Lcom/ironsource/U0$a;

    if-eq v2, v3, :cond_4

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/U0;->a()Lcom/ironsource/U0$a;

    move-result-object v2

    sget-object v3, Lcom/ironsource/U0$a;->c:Lcom/ironsource/U0$a;

    if-eq v2, v3, :cond_4

    iget-object v2, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    sget-object v3, Lcom/ironsource/y3$f;->b:Lcom/ironsource/y3$f;

    if-eq v2, v3, :cond_2

    sget-object v3, Lcom/ironsource/y3$f;->e:Lcom/ironsource/y3$f;

    if-ne v2, v3, :cond_3

    :cond_2
    invoke-static {}, Lcom/ironsource/mediationsdk/l;->a()Lcom/ironsource/mediationsdk/l;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v3}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/ironsource/mediationsdk/l;->b(Lcom/ironsource/mediationsdk/IronSource$a;)Z

    move-result v2

    if-eqz v2, :cond_4

    :cond_3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "load is already in progress"

    invoke-virtual {p0, v2}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    monitor-exit v1

    return-void

    :cond_4
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v2

    iput-object v2, p0, Lcom/ironsource/y3;->h:Lorg/json/JSONObject;

    invoke-direct {p0}, Lcom/ironsource/y3;->C()V

    invoke-virtual {p0}, Lcom/ironsource/y3;->s()Z

    move-result v2

    if-eqz v2, :cond_5

    iget-object v2, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v2, v2, Lcom/ironsource/M0;->f:Lcom/ironsource/Pb;

    invoke-virtual {v2}, Lcom/ironsource/Pb;->d()V

    goto :goto_0

    :cond_5
    iget-object v2, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v2, v2, Lcom/ironsource/M0;->f:Lcom/ironsource/Pb;

    invoke-virtual {p0}, Lcom/ironsource/y3;->n()Z

    move-result v3

    invoke-virtual {v2, v3}, Lcom/ironsource/Pb;->a(Z)V

    :goto_0
    new-instance v2, Lcom/ironsource/w5;

    invoke-direct {v2}, Lcom/ironsource/w5;-><init>()V

    iput-object v2, p0, Lcom/ironsource/y3;->o:Lcom/ironsource/w5;

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->q()Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object v2, p0, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_6

    iget-object v2, p0, Lcom/ironsource/y3;->e:Lcom/ironsource/s2;

    iget-object v3, p0, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, v3}, Lcom/ironsource/s2;->a(Ljava/util/concurrent/ConcurrentHashMap;)V

    iget-object v2, p0, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    :cond_6
    invoke-direct {p0}, Lcom/ironsource/y3;->H()V

    goto :goto_1

    :cond_7
    sget-object v2, Lcom/ironsource/y3$f;->d:Lcom/ironsource/y3$f;

    invoke-virtual {p0, v2}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;)V

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->q()Z

    move-result v1

    if-nez v1, :cond_8

    const-string v1, "auction disabled"

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/ironsource/y3;->I()V

    invoke-direct {p0}, Lcom/ironsource/y3;->z()V

    :cond_8
    return-void

    :goto_2
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method private z()V
    .locals 4

    invoke-direct {p0}, Lcom/ironsource/y3;->B()Lcom/ironsource/lh;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/lh;->c()Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "Mediation No fill"

    const/4 v2, 0x0

    const/16 v3, 0x1fd

    invoke-virtual {p0, v3, v1, v2}, Lcom/ironsource/y3;->a(ILjava/lang/String;Z)V

    :cond_0
    invoke-virtual {v0}, Lcom/ironsource/lh;->a()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ironsource/z3;

    invoke-virtual {v1}, Lcom/ironsource/z3;->E()V

    goto :goto_0

    :cond_1
    return-void
.end method


# virtual methods
.method public D()V
    .locals 3

    invoke-static {}, Lcom/ironsource/mediationsdk/l;->a()Lcom/ironsource/mediationsdk/l;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->f()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/mediationsdk/l;->a(Lcom/ironsource/mediationsdk/IronSource$a;I)V

    return-void
.end method

.method public E()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public F()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public G()V
    .locals 5

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->j()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ironsource/mediationsdk/model/NetworkSettings;

    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v3}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v3

    invoke-virtual {p0}, Lcom/ironsource/y3;->h()Ljava/util/UUID;

    move-result-object v4

    invoke-virtual {v2, v1, v3, v4}, Lcom/ironsource/mediationsdk/c;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;

    goto :goto_0

    :cond_0
    return-void
.end method

.method public a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Lcom/ironsource/mediationsdk/LoadWhileShowSupportState;
    .locals 0

    .line 44
    sget-object p1, Lcom/ironsource/mediationsdk/LoadWhileShowSupportState;->NONE:Lcom/ironsource/mediationsdk/LoadWhileShowSupportState;

    return-object p1
.end method

.method public a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/mediationsdk/model/NetworkSettings;",
            "Lcom/ironsource/mediationsdk/IronSource$a;",
            ")",
            "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter<",
            "*T",
            "Listener;",
            ">;"
        }
    .end annotation

    .line 24
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v0

    .line 25
    invoke-virtual {p0}, Lcom/ironsource/y3;->h()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v0, p1, p2, v1}, Lcom/ironsource/mediationsdk/c;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Ljava/lang/String;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;
    .locals 1

    .line 97
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->c(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lorg/json/JSONObject;

    move-result-object p1

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    .line 98
    invoke-static {p1, v0, p2}, Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;->createAdDataForNetworkAdapter(Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/lang/String;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;

    move-result-object p1

    return-object p1
.end method

.method public abstract a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;ILjava/lang/String;Lcom/ironsource/H2;)Lcom/ironsource/z3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/mediationsdk/model/NetworkSettings;",
            "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter<",
            "*T",
            "Listener;",
            ">;I",
            "Ljava/lang/String;",
            "Lcom/ironsource/H2;",
            ")TSmash;"
        }
    .end annotation
.end method

.method public a(Lcom/ironsource/H2;I)Ljava/lang/String;
    .locals 0

    .line 272
    invoke-virtual {p1}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object p1

    .line 273
    invoke-static {p2, p1}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public a(Lcom/ironsource/J0;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/J0;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 251
    const-string v0, "provider"

    const-string v1, "Mediation"

    .line 252
    invoke-static {v0, v1}, Lt92;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v0

    const/4 v1, 0x1

    .line 253
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "programmatic"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    iget-object v1, p0, Lcom/ironsource/y3;->h:Lorg/json/JSONObject;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lorg/json/JSONObject;->length()I

    move-result v1

    if-lez v1, :cond_0

    .line 255
    iget-object v1, p0, Lcom/ironsource/y3;->h:Lorg/json/JSONObject;

    const-string v2, "genericParams"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    :cond_0
    iget-object v1, p0, Lcom/ironsource/y3;->D:Lcom/ironsource/c9;

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v2}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/ironsource/c9;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v1

    .line 257
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "sessionDepth"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    invoke-direct {p0, p1}, Lcom/ironsource/y3;->c(Lcom/ironsource/J0;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 259
    iget v1, p0, Lcom/ironsource/y3;->f:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "auctionTrials"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    iget-object v1, p0, Lcom/ironsource/y3;->g:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    .line 261
    iget-object v1, p0, Lcom/ironsource/y3;->g:Ljava/lang/String;

    const-string v2, "auctionFallback"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    :cond_1
    invoke-direct {p0, p1}, Lcom/ironsource/y3;->b(Lcom/ironsource/J0;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    .line 263
    invoke-virtual {p1}, Lcom/ironsource/eh;->c()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_2

    .line 264
    iget-object p1, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    invoke-virtual {p1}, Lcom/ironsource/eh;->c()Ljava/lang/String;

    move-result-object p1

    const-string v1, "auctionId"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object v0
.end method

.method public a()V
    .locals 1

    .line 36
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/U0;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 37
    sget-object v0, Lcom/ironsource/y3$f;->b:Lcom/ironsource/y3$f;

    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;)V

    const/4 v0, 0x1

    .line 38
    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->b(Z)V

    .line 39
    invoke-virtual {p0}, Lcom/ironsource/y3;->x()V

    :cond_0
    return-void
.end method

.method public a(I)V
    .locals 3

    .line 63
    iget-object v0, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v0, v0, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "waterfalls hold too many with size = "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/Gg;->v(Ljava/lang/String;)V

    return-void
.end method

.method public a(ILjava/lang/String;ILjava/lang/String;J)V
    .locals 4

    .line 164
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/y3;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 165
    invoke-virtual {p0}, Lcom/ironsource/y3;->v()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 166
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Auction failed (error "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " - "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 167
    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 168
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lcom/ironsource/y3;->i()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->i(Ljava/lang/String;)V

    .line 169
    iput p3, p0, Lcom/ironsource/y3;->f:I

    .line 170
    iput-object p4, p0, Lcom/ironsource/y3;->g:Ljava/lang/String;

    .line 171
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object p3

    iput-object p3, p0, Lcom/ironsource/y3;->h:Lorg/json/JSONObject;

    .line 172
    iget-object p3, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p3}, Lcom/ironsource/V;->d()Lcom/ironsource/J2;

    move-result-object p3

    invoke-virtual {p3}, Lcom/ironsource/J2;->n()Z

    move-result p3

    if-eqz p3, :cond_0

    .line 173
    const-string p3, "Moving to fallback waterfall"

    invoke-virtual {p0, p3}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v0, p3}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 174
    invoke-direct {p0}, Lcom/ironsource/y3;->I()V

    .line 175
    :cond_0
    iget-object p3, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p3, p3, Lcom/ironsource/M0;->h:Lcom/ironsource/j2;

    invoke-virtual {p3, p5, p6, p1, p2}, Lcom/ironsource/j2;->a(JILjava/lang/String;)V

    .line 176
    sget-object p1, Lcom/ironsource/y3$f;->d:Lcom/ironsource/y3$f;

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;)V

    .line 177
    invoke-direct {p0}, Lcom/ironsource/y3;->z()V

    return-void

    .line 178
    :cond_1
    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "unexpected auction fail - error = "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " state = "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 179
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 180
    iget-object p2, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p2, p2, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    invoke-virtual {p2, p1}, Lcom/ironsource/Gg;->j(Ljava/lang/String;)V

    return-void
.end method

.method public a(ILjava/lang/String;Z)V
    .locals 6

    .line 81
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose()V

    .line 82
    sget-object v1, Lcom/ironsource/y3$f;->b:Lcom/ironsource/y3$f;

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;)V

    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "errorCode = "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", errorReason = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 84
    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 86
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/U0;->f()Z

    move-result v0

    if-eqz v0, :cond_1

    if-nez p3, :cond_0

    .line 87
    iget-object p3, p0, Lcom/ironsource/y3;->o:Lcom/ironsource/w5;

    invoke-static {p3}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v1

    .line 88
    iget-object p3, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v0, p3, Lcom/ironsource/M0;->f:Lcom/ironsource/Pb;

    .line 89
    invoke-virtual {p0}, Lcom/ironsource/y3;->n()Z

    move-result v5

    move v3, p1

    move-object v4, p2

    .line 90
    invoke-virtual/range {v0 .. v5}, Lcom/ironsource/Pb;->a(JILjava/lang/String;Z)V

    goto :goto_0

    :cond_0
    move v3, p1

    move-object v4, p2

    .line 91
    :goto_0
    new-instance p1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-direct {p1, v3, v4}, Lcom/ironsource/mediationsdk/logger/IronSourceError;-><init>(ILjava/lang/String;)V

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    goto :goto_1

    :cond_1
    move v3, p1

    move-object v4, p2

    if-nez p3, :cond_2

    .line 92
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p1, p1, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    invoke-virtual {p1, v3, v4}, Lcom/ironsource/Gg;->b(ILjava/lang/String;)V

    :cond_2
    const/4 p1, 0x0

    .line 93
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Z)V

    .line 94
    :goto_1
    iget-object p1, p0, Lcom/ironsource/y3;->r:Lcom/ironsource/W0;

    invoke-virtual {p1}, Lcom/ironsource/W0;->e()V

    return-void
.end method

.method public a(Landroid/content/Context;Lcom/ironsource/mediationsdk/h;Lcom/ironsource/k2;)V
    .locals 1

    .line 132
    iget-object v0, p0, Lcom/ironsource/y3;->d:Lcom/ironsource/mediationsdk/e;

    if-eqz v0, :cond_0

    .line 133
    invoke-virtual {v0, p1, p2, p3}, Lcom/ironsource/mediationsdk/e;->a(Landroid/content/Context;Lcom/ironsource/mediationsdk/h;Lcom/ironsource/k2;)V

    return-void

    .line 134
    :cond_0
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string p2, "mAuctionHandler is null"

    invoke-virtual {p0, p2}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method public a(Landroid/content/Context;Z)V
    .locals 3

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "track = "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 4
    :try_start_0
    iput-boolean p2, p0, Lcom/ironsource/y3;->k:Z

    if-eqz p2, :cond_1

    .line 5
    iget-object p2, p0, Lcom/ironsource/y3;->l:Lcom/ironsource/environment/NetworkStateReceiver;

    if-nez p2, :cond_0

    .line 6
    new-instance p2, Lcom/ironsource/environment/NetworkStateReceiver;

    invoke-direct {p2, p1, p0}, Lcom/ironsource/environment/NetworkStateReceiver;-><init>(Landroid/content/Context;Lcom/ironsource/Yc;)V

    iput-object p2, p0, Lcom/ironsource/y3;->l:Lcom/ironsource/environment/NetworkStateReceiver;

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 7
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object p2, p0, Lcom/ironsource/y3;->l:Lcom/ironsource/environment/NetworkStateReceiver;

    new-instance v0, Landroid/content/IntentFilter;

    const-string v1, "android.net.conn.CONNECTIVITY_CHANGE"

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    return-void

    .line 9
    :cond_1
    iget-object p2, p0, Lcom/ironsource/y3;->l:Lcom/ironsource/environment/NetworkStateReceiver;

    if-eqz p2, :cond_2

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object p2, p0, Lcom/ironsource/y3;->l:Lcom/ironsource/environment/NetworkStateReceiver;

    invoke-virtual {p1, p2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    return-void

    .line 11
    :goto_1
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 12
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Got an error from receiver with message: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/S0;)V
    .locals 0

    .line 23
    iput-object p1, p0, Lcom/ironsource/y3;->u:Lcom/ironsource/S0;

    return-void
.end method

.method public a(Lcom/ironsource/kg;)V
    .locals 0

    .line 279
    iput-object p1, p0, Lcom/ironsource/y3;->I:Lcom/ironsource/kg;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    .line 280
    iput-boolean p1, p0, Lcom/ironsource/y3;->H:Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 281
    iput-boolean p1, p0, Lcom/ironsource/y3;->H:Z

    :goto_0
    const/4 p1, 0x0

    .line 282
    iput-object p1, p0, Lcom/ironsource/y3;->A:Ljava/lang/Boolean;

    return-void
.end method

.method public a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 2

    .line 96
    invoke-static {}, Lcom/ironsource/mediationsdk/l;->a()Lcom/ironsource/mediationsdk/l;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/mediationsdk/l;->b(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/z3;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/mediationsdk/logger/IronSourceError;",
            "Lcom/ironsource/z3<",
            "*>;)V"
        }
    .end annotation

    const-string v0, "onAdLoadFailed was invoked with state ="

    const-string v1, "onAdLoadFailed was invoked from "

    .line 181
    iget-object v2, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v2

    .line 182
    :try_start_0
    sget-object v3, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 183
    invoke-virtual {p2}, Lcom/ironsource/z3;->k()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " - error = "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 184
    invoke-virtual {v3, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 185
    invoke-virtual {p2}, Lcom/ironsource/z3;->h()Ljava/lang/String;

    move-result-object p1

    iget-object v4, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    invoke-virtual {v4}, Lcom/ironsource/eh;->c()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    sget-object v4, Lcom/ironsource/y3$f;->c:Lcom/ironsource/y3$f;

    if-ne p1, v4, :cond_0

    goto/16 :goto_7

    .line 186
    :cond_0
    iget-object p1, p0, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 187
    invoke-virtual {p2}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object p2

    sget-object v0, Lcom/ironsource/s2$a;->b:Lcom/ironsource/s2$a;

    .line 188
    invoke-virtual {p1, p2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    invoke-virtual {p0}, Lcom/ironsource/y3;->w()Z

    move-result p1

    if-nez p1, :cond_2

    invoke-virtual {p0}, Lcom/ironsource/y3;->u()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_8

    .line 190
    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/ironsource/y3;->B()Lcom/ironsource/lh;

    move-result-object p1

    .line 191
    invoke-virtual {p1}, Lcom/ironsource/lh;->c()Z

    move-result p2

    if-eqz p2, :cond_3

    .line 192
    const-string p1, "Mediation No fill"

    const/4 p2, 0x0

    const/16 v0, 0x1fd

    invoke-virtual {p0, v0, p1, p2}, Lcom/ironsource/y3;->a(ILjava/lang/String;Z)V

    .line 193
    monitor-exit v2

    return-void

    .line 194
    :cond_3
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p1, :cond_4

    goto :goto_6

    .line 195
    :cond_4
    iget-object p2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p2}, Lcom/ironsource/V;->m()Z

    move-result p2

    if-eqz p2, :cond_6

    .line 196
    iget-object p2, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter p2

    .line 197
    :try_start_1
    invoke-virtual {p1}, Lcom/ironsource/lh;->b()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Lcom/ironsource/y3;->t()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 198
    new-instance v0, Lcom/ironsource/kh;

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-direct {v0, v1}, Lcom/ironsource/kh;-><init>(Lcom/ironsource/V;)V

    iget-object v1, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    .line 199
    invoke-virtual {v1}, Lcom/ironsource/eh;->b()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/kh;->c(Ljava/util/List;)Lcom/ironsource/z3;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 200
    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->i(Lcom/ironsource/z3;)V

    goto :goto_2

    :catchall_1
    move-exception p1

    goto :goto_3

    .line 201
    :cond_5
    :goto_2
    monitor-exit p2

    goto :goto_4

    :goto_3
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw p1

    .line 202
    :cond_6
    :goto_4
    invoke-virtual {p1}, Lcom/ironsource/lh;->a()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ironsource/z3;

    .line 203
    invoke-virtual {p2}, Lcom/ironsource/z3;->E()V

    goto :goto_5

    :cond_7
    :goto_6
    return-void

    .line 204
    :cond_8
    :goto_7
    :try_start_2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 205
    invoke-virtual {p2}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with state ="

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " auctionId: "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    invoke-virtual {p2}, Lcom/ironsource/z3;->h()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " and the current id is "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    .line 207
    invoke-virtual {p2}, Lcom/ironsource/eh;->c()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 208
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 209
    invoke-virtual {v3, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 210
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p1, p1, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/ironsource/Gg;->o(Ljava/lang/String;)V

    .line 211
    monitor-exit v2

    return-void

    .line 212
    :goto_8
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public a(Lcom/ironsource/mediationsdk/model/NetworkSettings;)V
    .locals 3

    .line 283
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 284
    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-virtual {p0}, Lcom/ironsource/y3;->h()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/ironsource/mediationsdk/c;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 285
    invoke-direct {p0, p1, v0}, Lcom/ironsource/y3;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Ljava/util/Map;

    move-result-object p1

    .line 286
    iget-object v0, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v0, v0, Lcom/ironsource/M0;->g:Lcom/ironsource/Cg;

    invoke-virtual {v0, p1}, Lcom/ironsource/Cg;->b(Ljava/util/Map;)V

    :cond_0
    return-void
.end method

.method public a(Lcom/ironsource/ua;)V
    .locals 0

    .line 268
    iput-object p1, p0, Lcom/ironsource/y3;->w:Lcom/ironsource/ua;

    return-void
.end method

.method public a(Lcom/ironsource/y3$f;)V
    .locals 4

    .line 13
    const-string v0, "set current state to = "

    iget-object v1, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v1

    .line 14
    :try_start_0
    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 15
    iput-object p1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    .line 16
    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public a(Lcom/ironsource/z3;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/z3<",
            "*>;)V"
        }
    .end annotation

    .line 213
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Lcom/ironsource/z3;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 214
    iget-object v1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v1, v1, Lcom/ironsource/M0;->i:Lcom/ironsource/N;

    invoke-virtual {p0}, Lcom/ironsource/y3;->k()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/N;->g(Ljava/lang/String;)V

    .line 215
    iget-object v1, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    invoke-virtual {v1, p1}, Lcom/ironsource/eh;->a(Lcom/ironsource/z3;)V

    .line 216
    iget-object v1, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    invoke-virtual {v1, p1}, Lcom/ironsource/eh;->b(Lcom/ironsource/z3;)V

    .line 217
    iget-object v1, p0, Lcom/ironsource/y3;->m:Lcom/ironsource/rf;

    invoke-virtual {v1, p1}, Lcom/ironsource/rf;->a(Lcom/ironsource/b9$b;)V

    .line 218
    iget-object v1, p0, Lcom/ironsource/y3;->m:Lcom/ironsource/rf;

    invoke-virtual {v1, p1}, Lcom/ironsource/rf;->b(Lcom/ironsource/b9$b;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 219
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " was session capped"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 220
    invoke-virtual {p1}, Lcom/ironsource/z3;->N()V

    .line 221
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->i(Ljava/lang/String;)V

    .line 222
    :cond_0
    iget-object v1, p0, Lcom/ironsource/y3;->G:Lcom/ironsource/c8$a;

    .line 223
    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/environment/ContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    .line 224
    invoke-virtual {p0}, Lcom/ironsource/y3;->k()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 225
    invoke-virtual {v4}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v4

    .line 226
    invoke-interface {v1, v2, v3, v4}, Lcom/ironsource/c8$a;->a(Landroid/content/Context;Ljava/lang/String;Lcom/ironsource/mediationsdk/IronSource$a;)V

    .line 227
    iget-object v1, p0, Lcom/ironsource/y3;->F:Lcom/ironsource/c8;

    .line 228
    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/environment/ContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/y3;->j:Lcom/ironsource/Cd;

    iget-object v4, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 229
    invoke-virtual {v4}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v4

    .line 230
    invoke-interface {v1, v2, v3, v4}, Lcom/ironsource/c8;->c(Landroid/content/Context;Lcom/ironsource/D3;Lcom/ironsource/mediationsdk/IronSource$a;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 231
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "placement "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 232
    invoke-virtual {p0}, Lcom/ironsource/y3;->k()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " is capped"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 233
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 234
    iget-object v0, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v0, v0, Lcom/ironsource/M0;->i:Lcom/ironsource/N;

    invoke-virtual {p0}, Lcom/ironsource/y3;->k()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/N;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 235
    :cond_1
    iget-object v0, p0, Lcom/ironsource/y3;->E:Lcom/ironsource/c9$a;

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ironsource/c9$a;->b(Lcom/ironsource/mediationsdk/IronSource$a;)V

    .line 236
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->q()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 237
    invoke-virtual {p1}, Lcom/ironsource/z3;->i()Lcom/ironsource/H2;

    move-result-object v0

    .line 238
    iget-object v1, p0, Lcom/ironsource/y3;->d:Lcom/ironsource/mediationsdk/e;

    .line 239
    invoke-virtual {p1}, Lcom/ironsource/z3;->l()I

    move-result v2

    iget-object v3, p0, Lcom/ironsource/y3;->i:Lcom/ironsource/H2;

    .line 240
    invoke-virtual {p0}, Lcom/ironsource/y3;->k()Ljava/lang/String;

    move-result-object v4

    .line 241
    invoke-virtual {v1, v0, v2, v3, v4}, Lcom/ironsource/mediationsdk/e;->a(Lcom/ironsource/H2;ILcom/ironsource/H2;Ljava/lang/String;)V

    .line 242
    iget-object v1, p0, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 243
    invoke-virtual {p1}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lcom/ironsource/s2$a;->e:Lcom/ironsource/s2$a;

    .line 244
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    invoke-virtual {p0}, Lcom/ironsource/y3;->E()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 246
    invoke-virtual {p0}, Lcom/ironsource/y3;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lcom/ironsource/y3;->b(Lcom/ironsource/H2;Ljava/lang/String;)V

    .line 247
    :cond_2
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->g(Lcom/ironsource/z3;)V

    .line 248
    iget-object p1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p1}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/U0;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    .line 249
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Z)V

    .line 250
    :cond_3
    iget-object p1, p0, Lcom/ironsource/y3;->r:Lcom/ironsource/W0;

    invoke-virtual {p1}, Lcom/ironsource/W0;->h()V

    return-void
.end method

.method public a(Lcom/ironsource/z3;Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/z3<",
            "*>;",
            "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;",
            ")V"
        }
    .end annotation

    .line 95
    iget-object p1, p0, Lcom/ironsource/y3;->u:Lcom/ironsource/S0;

    invoke-virtual {p1, p2}, Lcom/ironsource/S0;->c(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void
.end method

.method public a(Ljava/lang/Runnable;)V
    .locals 1

    .line 288
    iget-object v0, p0, Lcom/ironsource/y3;->K:Lcom/ironsource/la;

    if-eqz v0, :cond_0

    .line 289
    invoke-virtual {v0, p1}, Lcom/ironsource/la;->a(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public a(Ljava/lang/String;)V
    .locals 1

    .line 287
    iget-object v0, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v0, v0, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    invoke-virtual {v0, p1}, Lcom/ironsource/Gg;->g(Ljava/lang/String;)V

    return-void
.end method

.method public a(Ljava/util/List;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/ironsource/H2;",
            "Lorg/json/JSONObject;",
            "Lorg/json/JSONObject;",
            "IJI",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 135
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/y3;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 136
    invoke-virtual {p0}, Lcom/ironsource/y3;->v()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 137
    const-string v0, ""

    iput-object v0, p0, Lcom/ironsource/y3;->g:Ljava/lang/String;

    .line 138
    iput p6, p0, Lcom/ironsource/y3;->f:I

    .line 139
    iput-object p3, p0, Lcom/ironsource/y3;->i:Lcom/ironsource/H2;

    .line 140
    iput-object p4, p0, Lcom/ironsource/y3;->h:Lorg/json/JSONObject;

    .line 141
    invoke-static {p10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p3

    if-nez p3, :cond_0

    .line 142
    iget-object p3, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p3, p3, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    invoke-virtual {p3, p9, p10}, Lcom/ironsource/Gg;->a(ILjava/lang/String;)V

    .line 143
    :cond_0
    invoke-direct {p0, p5}, Lcom/ironsource/y3;->a(Lorg/json/JSONObject;)V

    .line 144
    iget-object p3, p0, Lcom/ironsource/y3;->v:Lcom/ironsource/r;

    iget-object p4, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {p4}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object p4

    invoke-virtual {p3, p4}, Lcom/ironsource/r;->a(Lcom/ironsource/mediationsdk/IronSource$a;)Z

    move-result p3

    if-eqz p3, :cond_1

    .line 145
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p1, p1, Lcom/ironsource/M0;->h:Lcom/ironsource/j2;

    invoke-virtual {p1, p2}, Lcom/ironsource/j2;->a(Ljava/lang/String;)V

    .line 146
    const-string p1, "Ad unit is capped"

    const/4 p2, 0x1

    const/16 p3, 0x20d

    invoke-virtual {p0, p3, p1, p2}, Lcom/ironsource/y3;->a(ILjava/lang/String;Z)V

    return-void

    .line 147
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/ironsource/y3;->a(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 148
    iget-object p3, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p3, p3, Lcom/ironsource/M0;->h:Lcom/ironsource/j2;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p5, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 149
    invoke-virtual {p5}, Lcom/ironsource/V;->r()Ljava/lang/String;

    move-result-object p5

    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, ";wtf="

    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 150
    invoke-virtual {p3, p7, p8, p1}, Lcom/ironsource/j2;->a(JLjava/lang/String;)V

    .line 151
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p1, p1, Lcom/ironsource/M0;->h:Lcom/ironsource/j2;

    invoke-virtual {p1, p2}, Lcom/ironsource/j2;->c(Ljava/lang/String;)V

    .line 152
    sget-object p1, Lcom/ironsource/y3$f;->d:Lcom/ironsource/y3$f;

    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;)V

    .line 153
    invoke-direct {p0}, Lcom/ironsource/y3;->z()V

    return-void

    .line 154
    :cond_2
    const-string p1, "unexpected auction success for auctionId - "

    const-string p3, " state = "

    .line 155
    invoke-static {p1, p2, p3}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 156
    iget-object p2, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 157
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 158
    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 159
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p1, p1, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "unexpected auction success, state = "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p3, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/ironsource/Gg;->k(Ljava/lang/String;)V

    return-void
.end method

.method public a(Z)V
    .locals 3

    .line 40
    iget-boolean v0, p0, Lcom/ironsource/y3;->k:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/U0;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 41
    :cond_0
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "network availability changed to - "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 42
    invoke-direct {p0, p1}, Lcom/ironsource/y3;->c(Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 43
    invoke-virtual {p0, p1, v0, v1}, Lcom/ironsource/y3;->a(ZZLcom/ironsource/z3;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public a(ZZLcom/ironsource/z3;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lcom/ironsource/z3<",
            "*>;)V"
        }
    .end annotation

    .line 26
    iget-object v0, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v0

    .line 27
    :try_start_0
    iget-object v1, p0, Lcom/ironsource/y3;->A:Ljava/lang/Boolean;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eq v1, p1, :cond_4

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    .line 28
    :cond_0
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, p0, Lcom/ironsource/y3;->A:Ljava/lang/Boolean;

    .line 29
    iget-wide v1, p0, Lcom/ironsource/y3;->z:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-nez v1, :cond_1

    goto :goto_1

    .line 30
    :cond_1
    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    iget-wide v3, p0, Lcom/ironsource/y3;->z:J

    sub-long v3, v1, v3

    .line 31
    :goto_1
    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/ironsource/y3;->z:J

    .line 32
    iget-object v1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v1, v1, Lcom/ironsource/M0;->f:Lcom/ironsource/Pb;

    invoke-virtual {v1, p1, v3, v4, p2}, Lcom/ironsource/Pb;->a(ZJZ)V

    if-eqz p3, :cond_2

    .line 33
    invoke-virtual {p3}, Lcom/ironsource/z3;->f()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object p2

    goto :goto_2

    :cond_2
    iget-object p2, p0, Lcom/ironsource/y3;->B:Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    :goto_2
    iput-object p2, p0, Lcom/ironsource/y3;->B:Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    .line 34
    iget-object p3, p0, Lcom/ironsource/y3;->u:Lcom/ironsource/S0;

    if-eqz p1, :cond_3

    goto :goto_3

    :cond_3
    const/4 p2, 0x0

    :goto_3
    invoke-virtual {p3, p1, p2}, Lcom/ironsource/S0;->a(ZLcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    .line 35
    :cond_4
    monitor-exit v0

    return-void

    :goto_4
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public a(Lcom/ironsource/y3$f;Lcom/ironsource/y3$f;)Z
    .locals 4

    const-string v0, "wrong state, current state = "

    const-string v1, "expected state = "

    .line 17
    iget-object v2, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v2

    .line 18
    :try_start_0
    iget-object v3, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    if-ne v3, p1, :cond_0

    .line 19
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", state to set = "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 20
    iput-object p2, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    const/4 p1, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 21
    :cond_0
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", expected state = "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 22
    :goto_0
    monitor-exit v2

    return p1

    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public b(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/mediationsdk/model/NetworkSettings;",
            ")",
            "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter<",
            "*T",
            "Listener;",
            ">;"
        }
    .end annotation

    .line 34
    iget-object v0, p0, Lcom/ironsource/y3;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    if-eqz v0, :cond_0

    return-object v0

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/ironsource/y3;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object p1

    return-object p1
.end method

.method public b(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 74
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " state:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 75
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    .line 76
    :cond_0
    const-string v1, " - "

    .line 77
    invoke-static {v0, v1, p1}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public b()V
    .locals 2

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/ironsource/y3;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lcom/ironsource/y3;->x()V

    return-void
.end method

.method public b(Lcom/ironsource/H2;Ljava/lang/String;)V
    .locals 4

    if-eqz p1, :cond_0

    .line 40
    invoke-virtual {p1, p2}, Lcom/ironsource/H2;->a(Ljava/lang/String;)Lcom/ironsource/o9;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 41
    new-instance p2, Ljava/util/HashSet;

    iget-object v0, p0, Lcom/ironsource/y3;->C:Lcom/ironsource/Fa;

    .line 42
    invoke-virtual {v0}, Lcom/ironsource/Fa;->a()Ljava/util/HashSet;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 43
    invoke-virtual {p2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;

    .line 44
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onImpressionSuccess "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 46
    invoke-virtual {p0, v2}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 48
    invoke-interface {v0, p1}, Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;->onImpressionSuccess(Lcom/ironsource/o9;)V

    goto :goto_0

    .line 49
    :cond_0
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string p2, "reportImpressionDataToPublisher - no auctionResponseItem or listener"

    invoke-virtual {p0, p2}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 50
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    if-eqz p1, :cond_1

    .line 51
    iget-object p1, p1, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    invoke-virtual {p1, p2}, Lcom/ironsource/Gg;->g(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public b(Z)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, v1}, Lcom/ironsource/y3;->a(ZZLcom/ironsource/z3;)V

    return-void
.end method

.method public c(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;)Lcom/ironsource/I3;
    .locals 1

    .line 5
    instance-of v0, p2, Lcom/ironsource/I3;

    if-eqz v0, :cond_0

    .line 6
    check-cast p2, Lcom/ironsource/I3;

    return-object p2

    .line 7
    :cond_0
    iget-object p2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    .line 8
    invoke-virtual {p2}, Lcom/ironsource/V;->b()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/ironsource/y3;->a(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object p2

    .line 9
    instance-of v0, p2, Lcom/ironsource/I3;

    if-eqz v0, :cond_1

    .line 10
    iget-object v0, p0, Lcom/ironsource/y3;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    check-cast p2, Lcom/ironsource/I3;

    return-object p2

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public abstract c(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lorg/json/JSONObject;
.end method

.method public c()Z
    .locals 2

    .line 15
    iget-object v0, p0, Lcom/ironsource/y3;->K:Lcom/ironsource/la;

    if-eqz v0, :cond_1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->l()Z

    move-result v0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public abstract d()Lcom/ironsource/S0;
.end method

.method public d(Lcom/ironsource/z3;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/z3<",
            "*>;)V"
        }
    .end annotation

    .line 24
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Lcom/ironsource/z3;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 25
    invoke-virtual {p1}, Lcom/ironsource/z3;->h()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    invoke-virtual {v2}, Lcom/ironsource/eh;->c()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "invoked from "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {p1}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " with state = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " auctionId: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {p1}, Lcom/ironsource/z3;->h()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " and the current id is "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    .line 29
    invoke-virtual {p1}, Lcom/ironsource/eh;->c()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 32
    iget-object p1, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object p1, p1, Lcom/ironsource/M0;->j:Lcom/ironsource/Gg;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "onAdLoadSuccess invoked with state = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/Gg;->p(Ljava/lang/String;)V

    return-void

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->m()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 34
    iget-object v0, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    invoke-virtual {v0}, Lcom/ironsource/eh;->b()Ljava/util/List;

    move-result-object v0

    .line 35
    new-instance v1, Lcom/ironsource/kh;

    iget-object v2, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-direct {v1, v2}, Lcom/ironsource/kh;-><init>(Lcom/ironsource/V;)V

    .line 36
    invoke-virtual {v1, p1, v0}, Lcom/ironsource/kh;->a(Lcom/ironsource/z3;Ljava/util/List;)Z

    move-result v2

    .line 37
    iget-object v3, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v3

    if-eqz v2, :cond_1

    .line 38
    :try_start_0
    invoke-virtual {p0}, Lcom/ironsource/y3;->t()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 39
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->i(Lcom/ironsource/z3;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v1, v0}, Lcom/ironsource/kh;->a(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 41
    invoke-virtual {v1, v0}, Lcom/ironsource/kh;->c(Ljava/util/List;)Lcom/ironsource/z3;

    move-result-object v0

    .line 42
    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->i(Lcom/ironsource/z3;)V

    .line 43
    :cond_2
    :goto_0
    monitor-exit v3

    goto :goto_2

    :goto_1
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 44
    :cond_3
    :goto_2
    iget-object v0, p0, Lcom/ironsource/y3;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 45
    invoke-virtual {p1}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lcom/ironsource/s2$a;->c:Lcom/ironsource/s2$a;

    .line 46
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    sget-object v0, Lcom/ironsource/y3$f;->d:Lcom/ironsource/y3$f;

    sget-object v1, Lcom/ironsource/y3$f;->e:Lcom/ironsource/y3$f;

    invoke-virtual {p0, v0, v1}, Lcom/ironsource/y3;->a(Lcom/ironsource/y3$f;Lcom/ironsource/y3$f;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 48
    iget-object v0, p0, Lcom/ironsource/y3;->o:Lcom/ironsource/w5;

    invoke-static {v0}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v0

    .line 49
    invoke-virtual {p0}, Lcom/ironsource/y3;->s()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 50
    iget-object v2, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v2, v2, Lcom/ironsource/M0;->f:Lcom/ironsource/Pb;

    invoke-virtual {v2, v0, v1}, Lcom/ironsource/Pb;->a(J)V

    goto :goto_3

    .line 51
    :cond_4
    iget-object v2, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v2, v2, Lcom/ironsource/M0;->f:Lcom/ironsource/Pb;

    invoke-virtual {p0}, Lcom/ironsource/y3;->n()Z

    move-result v3

    invoke-virtual {v2, v0, v1, v3}, Lcom/ironsource/Pb;->a(JZ)V

    .line 52
    :goto_3
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/U0;->e()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 53
    iget-object v0, p0, Lcom/ironsource/y3;->s:Lcom/ironsource/d6;

    const-wide/16 v1, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/d6;->a(J)V

    .line 54
    :cond_5
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->m()Z

    move-result v0

    if-nez v0, :cond_6

    .line 55
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->i(Lcom/ironsource/z3;)V

    .line 56
    :cond_6
    invoke-virtual {p0, p1}, Lcom/ironsource/y3;->h(Lcom/ironsource/z3;)V

    :cond_7
    return-void
.end method

.method public e()Lcom/ironsource/W0;
    .locals 2

    .line 2
    new-instance v0, Lcom/ironsource/W0;

    iget-object v1, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v1}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Lcom/ironsource/W0;-><init>(Lcom/ironsource/U0;Lcom/ironsource/Yb;)V

    return-object v0
.end method

.method public e(Lcom/ironsource/z3;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/z3<",
            "*>;)V"
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Lcom/ironsource/z3;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 14
    iget-object v0, p0, Lcom/ironsource/y3;->t:Lcom/ironsource/M0;

    iget-object v0, v0, Lcom/ironsource/M0;->i:Lcom/ironsource/N;

    invoke-virtual {p0}, Lcom/ironsource/y3;->k()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/N;->a(Ljava/lang/String;)V

    .line 15
    iget-object v0, p0, Lcom/ironsource/y3;->u:Lcom/ironsource/S0;

    iget-object v1, p0, Lcom/ironsource/y3;->j:Lcom/ironsource/Cd;

    invoke-virtual {p1}, Lcom/ironsource/z3;->f()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/S0;->a(Lcom/ironsource/Cd;Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void
.end method

.method public f()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public g(Lcom/ironsource/z3;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/z3<",
            "*>;)V"
        }
    .end annotation

    .line 11
    iget-object v0, p0, Lcom/ironsource/y3;->u:Lcom/ironsource/S0;

    invoke-virtual {p1}, Lcom/ironsource/z3;->f()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/S0;->d(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void
.end method

.method public h()Ljava/util/UUID;
    .locals 1

    .line 4
    iget-object v0, p0, Lcom/ironsource/y3;->x:Ljava/util/UUID;

    return-object v0
.end method

.method public h(Lcom/ironsource/z3;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/z3<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->h()Lcom/ironsource/U0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/U0;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p1}, Lcom/ironsource/z3;->f()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/ironsource/y3;->a(Lcom/ironsource/z3;Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void

    :cond_0
    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1, p1}, Lcom/ironsource/y3;->a(ZZLcom/ironsource/z3;)V

    return-void
.end method

.method public abstract i()Ljava/lang/String;
.end method

.method public i(Lcom/ironsource/z3;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/z3<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ironsource/y3;->p:Lcom/ironsource/V;

    invoke-virtual {v0}, Lcom/ironsource/V;->q()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/ironsource/y3;->J:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p1}, Lcom/ironsource/z3;->i()Lcom/ironsource/H2;

    move-result-object v6

    .line 3
    iget-object v0, p0, Lcom/ironsource/y3;->d:Lcom/ironsource/mediationsdk/e;

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/z3;->l()I

    move-result v1

    iget-object v2, p0, Lcom/ironsource/y3;->i:Lcom/ironsource/H2;

    .line 5
    invoke-virtual {v0, v6, v1, v2}, Lcom/ironsource/mediationsdk/e;->a(Lcom/ironsource/H2;ILcom/ironsource/H2;)V

    .line 6
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 7
    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 8
    iget-object v0, p0, Lcom/ironsource/y3;->a:Lcom/ironsource/eh;

    invoke-virtual {v0}, Lcom/ironsource/eh;->b()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ironsource/z3;

    .line 9
    invoke-virtual {v1}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    invoke-virtual {v1}, Lcom/ironsource/z3;->c()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Lcom/ironsource/z3;->i()Lcom/ironsource/H2;

    move-result-object v1

    .line 11
    invoke-virtual {v3, v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/ironsource/y3;->d:Lcom/ironsource/mediationsdk/e;

    .line 13
    invoke-virtual {p1}, Lcom/ironsource/z3;->l()I

    move-result v4

    iget-object v5, p0, Lcom/ironsource/y3;->i:Lcom/ironsource/H2;

    .line 14
    invoke-virtual/range {v1 .. v6}, Lcom/ironsource/mediationsdk/e;->a(Ljava/util/ArrayList;Ljava/util/concurrent/ConcurrentHashMap;ILcom/ironsource/H2;Lcom/ironsource/H2;)V

    :cond_1
    return-void
.end method

.method public j()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "fallback_"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/y3;->j:Lcom/ironsource/Cd;

    if-nez v0, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    invoke-virtual {v0}, Lcom/ironsource/D3;->c()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public abstract l()Ljava/lang/String;
.end method

.method public n()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public q()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public r()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public abstract s()Z
.end method

.method public t()Z
    .locals 3

    iget-object v0, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    sget-object v2, Lcom/ironsource/y3$f;->d:Lcom/ironsource/y3$f;

    if-eq v1, v2, :cond_1

    sget-object v2, Lcom/ironsource/y3$f;->e:Lcom/ironsource/y3$f;

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    monitor-exit v0

    return v1

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public u()Z
    .locals 3

    iget-object v0, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    sget-object v2, Lcom/ironsource/y3$f;->e:Lcom/ironsource/y3$f;

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public v()Z
    .locals 3

    iget-object v0, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    sget-object v2, Lcom/ironsource/y3$f;->c:Lcom/ironsource/y3$f;

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public w()Z
    .locals 3

    iget-object v0, p0, Lcom/ironsource/y3;->y:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/ironsource/y3;->q:Lcom/ironsource/y3$f;

    sget-object v2, Lcom/ironsource/y3$f;->d:Lcom/ironsource/y3$f;

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public x()V
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/y3;->c()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-direct {p0}, Lcom/ironsource/y3;->y()V

    return-void

    :cond_0
    new-instance v0, Lcom/ironsource/y3$a;

    invoke-direct {v0, p0}, Lcom/ironsource/y3$a;-><init>(Lcom/ironsource/y3;)V

    invoke-virtual {p0, v0}, Lcom/ironsource/y3;->a(Ljava/lang/Runnable;)V

    return-void
.end method
