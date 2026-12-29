.class public final Lly2;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:LK82;


# direct methods
.method public constructor <init>(LK82;F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lly2;->b:LK82;

    iput p2, p0, Lly2;->a:F

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lly2;->b:LK82;

    iget-object v0, v0, LK82;->b:Ljava/lang/Object;

    check-cast v0, LEy2;

    iget-object v0, v0, LEy2;->e:Lwm;

    iget v1, p0, Lly2;->a:F

    iput v1, v0, Lwm;->b:F

    iget-object v2, v0, Lwm;->e:Ljava/lang/Object;

    check-cast v2, LPx2;

    if-nez v2, :cond_0

    sget-object v2, LPx2;->c:LPx2;

    iput-object v2, v0, Lwm;->e:Ljava/lang/Object;

    :cond_0
    iget-object v0, v0, Lwm;->e:Ljava/lang/Object;

    check-cast v0, LPx2;

    iget-object v0, v0, LPx2;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LXw2;

    iget-object v2, v2, LXw2;->e:LI5;

    sget-object v3, LeZ;->k:LeZ;

    invoke-virtual {v2}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v4

    iget-object v2, v2, LI5;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    filled-new-array {v5, v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v5, "setDeviceVolume"

    invoke-virtual {v3, v4, v5, v2}, LeZ;->r(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    return-void
.end method
