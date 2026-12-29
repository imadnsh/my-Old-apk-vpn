.class public final LBy2;
.super Landroid/database/ContentObserver;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/media/AudioManager;

.field public final c:Ltd1;

.field public final d:Lwm;

.field public e:F


# direct methods
.method public constructor <init>(Landroid/os/Handler;Landroid/content/Context;Ltd1;Lwm;)V
    .locals 0

    invoke-direct {p0, p1}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    iput-object p2, p0, LBy2;->a:Landroid/content/Context;

    const-string p1, "audio"

    invoke-virtual {p2, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    iput-object p1, p0, LBy2;->b:Landroid/media/AudioManager;

    iput-object p3, p0, LBy2;->c:Ltd1;

    iput-object p4, p0, LBy2;->d:Lwm;

    return-void
.end method


# virtual methods
.method public final a()F
    .locals 3

    iget-object v0, p0, LBy2;->b:Landroid/media/AudioManager;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v2

    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v0

    iget-object v1, p0, LBy2;->c:Ltd1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-lez v0, :cond_2

    if-gtz v2, :cond_0

    goto :goto_0

    :cond_0
    int-to-float v1, v2

    int-to-float v0, v0

    div-float/2addr v1, v0

    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v2, v1, v0

    if-lez v2, :cond_1

    return v0

    :cond_1
    return v1

    :cond_2
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b()V
    .locals 6

    iget v0, p0, LBy2;->e:F

    iget-object v1, p0, LBy2;->d:Lwm;

    iput v0, v1, Lwm;->b:F

    iget-object v2, v1, Lwm;->e:Ljava/lang/Object;

    check-cast v2, LVx2;

    if-nez v2, :cond_0

    sget-object v2, LVx2;->c:LVx2;

    iput-object v2, v1, Lwm;->e:Ljava/lang/Object;

    :cond_0
    iget-object v1, v1, Lwm;->e:Ljava/lang/Object;

    check-cast v1, LVx2;

    iget-object v1, v1, LVx2;->b:Ljava/util/ArrayList;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LWw2;

    iget-object v2, v2, LWw2;->e:LI5;

    sget-object v3, LwN;->n:LwN;

    invoke-virtual {v2}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v4

    iget-object v2, v2, LI5;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5, v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v5, "setDeviceVolume"

    invoke-virtual {v3, v4, v5, v2}, LwN;->j(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final onChange(Z)V
    .locals 1

    invoke-super {p0, p1}, Landroid/database/ContentObserver;->onChange(Z)V

    invoke-virtual {p0}, LBy2;->a()F

    move-result p1

    iget v0, p0, LBy2;->e:F

    cmpl-float v0, p1, v0

    if-eqz v0, :cond_0

    iput p1, p0, LBy2;->e:F

    invoke-virtual {p0}, LBy2;->b()V

    :cond_0
    return-void
.end method
