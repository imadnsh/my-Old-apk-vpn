.class public final LKS0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lln0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKS0$a;
    }
.end annotation


# static fields
.field public static final z:J


# instance fields
.field public final a:Lte0;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Landroid/content/Context;

.field public final e:Lte0;

.field public final f:LCS0;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:Ljava/lang/String;

.field public final l:Ljava/lang/String;

.field public final m:Ljava/lang/String;

.field public final n:Ljava/lang/String;

.field public final o:Ljava/lang/String;

.field public final p:Ljava/lang/String;

.field public final q:Ljava/util/Map;

.field public final r:Lv42;

.field public final s:Lv42;

.field public final t:Lv42;

.field public final u:Lv42;

.field public final v:J

.field public final w:Lv42;

.field public final x:Lv42;

.field public final y:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LKS0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LKS0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    sput-wide v0, LKS0;->z:J

    return-void
.end method

.method public constructor <init>(LLS0;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLS0;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "featureManagerProvider"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LKS0;->a:Lte0;

    iget-object p2, p1, LLS0;->b:Ljava/lang/String;

    iput-object p2, p0, LKS0;->b:Ljava/lang/String;

    iget-object p2, p1, LLS0;->c:Ljava/lang/String;

    iput-object p2, p0, LKS0;->c:Ljava/lang/String;

    iget-object p2, p1, LLS0;->d:Landroid/content/Context;

    iput-object p2, p0, LKS0;->d:Landroid/content/Context;

    iget-object v0, p1, LLS0;->e:Lte0;

    iput-object v0, p0, LKS0;->e:Lte0;

    new-instance v0, LCS0;

    invoke-direct {v0, p2}, LCS0;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LKS0;->f:LCS0;

    const-string p2, "android"

    iput-object p2, p0, LKS0;->g:Ljava/lang/String;

    sget-object p2, Laf1;->a:Laf1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Laf1;->a()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, LKS0;->h:Ljava/lang/String;

    sget-object p2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v0, "MANUFACTURER"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, LKS0;->i:Ljava/lang/String;

    sget-object p2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v0, "MODEL"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, LKS0;->j:Ljava/lang/String;

    const-string p2, "Android"

    iput-object p2, p0, LKS0;->k:Ljava/lang/String;

    sget-object p2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    const-string v0, "RELEASE"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, LKS0;->l:Ljava/lang/String;

    sget-object p2, Landroid/os/Build;->ID:Ljava/lang/String;

    const-string v0, "ID"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, LKS0;->m:Ljava/lang/String;

    sget-object p2, Lbf1;->a:Ljava/lang/String;

    iput-object p2, p0, LKS0;->n:Ljava/lang/String;

    sget-object p2, Lbf1;->b:Ljava/lang/String;

    iput-object p2, p0, LKS0;->o:Ljava/lang/String;

    sget-object p2, LAI0;->e:LAI0;

    invoke-virtual {p2}, LAI0;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, LKS0;->p:Ljava/lang/String;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    const-string v0, "android_api_level"

    invoke-static {v0, p2}, LLz;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p2

    iput-object p2, p0, LKS0;->q:Ljava/util/Map;

    new-instance p2, LKS0$b;

    invoke-direct {p2, p0}, LKS0$b;-><init>(LKS0;)V

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p2

    iput-object p2, p0, LKS0;->r:Lv42;

    new-instance p2, LKS0$e;

    invoke-direct {p2, p0}, LKS0$e;-><init>(LKS0;)V

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p2

    iput-object p2, p0, LKS0;->s:Lv42;

    new-instance p2, LKS0$f;

    invoke-direct {p2, p0}, LKS0$f;-><init>(LKS0;)V

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p2

    iput-object p2, p0, LKS0;->t:Lv42;

    new-instance p2, LKS0$c;

    invoke-direct {p2, p1}, LKS0$c;-><init>(LLS0;)V

    invoke-static {p2}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LKS0;->u:Lv42;

    const-wide/16 p1, 0x1388

    iput-wide p1, p0, LKS0;->v:J

    new-instance p1, LKS0$d;

    invoke-direct {p1, p0}, LKS0$d;-><init>(LKS0;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LKS0;->w:Lv42;

    new-instance p1, LKS0$g;

    invoke-direct {p1, p0}, LKS0$g;-><init>(LKS0;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LKS0;->x:Lv42;

    const-string p1, "https://api.onesignal.com/"

    iput-object p1, p0, LKS0;->y:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 8

    const-string v0, "unknown"

    :try_start_0
    iget-object v1, p0, LKS0;->e:Lte0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v2, "background"

    const-string v3, "foreground"

    if-eqz v1, :cond_0

    :try_start_1
    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_a

    move-object v2, v3

    goto/16 :goto_6

    :cond_0
    iget-object v1, p0, LKS0;->d:Landroid/content/Context;

    if-eqz v1, :cond_b

    const-string v4, "activity"

    invoke-virtual {v1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    instance-of v4, v1, Landroid/app/ActivityManager;

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    check-cast v1, Landroid/app/ActivityManager;

    goto :goto_0

    :cond_1
    move-object v1, v5

    :goto_0
    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/app/ActivityManager;->getRunningAppProcesses()Ljava/util/List;

    move-result-object v1

    goto :goto_1

    :cond_2
    move-object v1, v5

    :goto_1
    if-eqz v1, :cond_5

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Landroid/app/ActivityManager$RunningAppProcessInfo;

    iget v6, v6, Landroid/app/ActivityManager$RunningAppProcessInfo;->pid:I

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v7

    if-ne v6, v7, :cond_3

    goto :goto_2

    :cond_4
    move-object v4, v5

    :goto_2
    check-cast v4, Landroid/app/ActivityManager$RunningAppProcessInfo;

    goto :goto_3

    :cond_5
    move-object v4, v5

    :goto_3
    if-eqz v4, :cond_6

    iget v1, v4, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :cond_6
    if-nez v5, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/16 v4, 0x64

    if-ne v1, v4, :cond_8

    goto :goto_5

    :cond_8
    :goto_4
    if-nez v5, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_a

    :goto_5
    move-object v0, v3

    goto :goto_7

    :cond_a
    :goto_6
    move-object v0, v2

    :catch_0
    :cond_b
    :goto_7
    return-object v0
.end method
