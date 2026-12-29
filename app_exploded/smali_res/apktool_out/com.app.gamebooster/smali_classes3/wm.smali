.class public final Lwm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lvm;
.implements Lny2;
.implements Lmy2;


# static fields
.field public static f:Lwm;

.field public static g:Lwm;


# instance fields
.field public final synthetic a:I

.field public b:F

.field public final c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lwm;->a:I

    const/4 p1, 0x0

    iput p1, p0, Lwm;->b:F

    iput-object p3, p0, Lwm;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, Lwm;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    int-to-float v0, v0

    .line 3
    iput v0, p0, Lwm;->b:F

    .line 4
    iput-object p1, p0, Lwm;->c:Ljava/lang/Object;

    .line 5
    const-string v0, "activity"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    iput-object v0, p0, Lwm;->d:Ljava/lang/Object;

    .line 6
    new-instance v1, Lty2;

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    invoke-direct {v1, p1}, Lty2;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Lwm;->e:Ljava/lang/Object;

    .line 8
    invoke-virtual {v0}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lwm;->b:F

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lwm;->a:I

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lwm;->e:Ljava/lang/Object;

    const/high16 v0, -0x40800000    # -1.0f

    .line 12
    iput v0, p0, Lwm;->b:F

    .line 13
    iput-object p1, p0, Lwm;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Lwm;->d(F)LRG0;

    move-result-object p1

    iput-object p1, p0, Lwm;->d:Ljava/lang/Object;

    return-void
.end method

.method public static b()Lwm;
    .locals 4

    sget-object v0, Lwm;->f:Lwm;

    if-nez v0, :cond_0

    new-instance v0, Lxh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LZi1;

    const/16 v2, 0xb

    invoke-direct {v1, v2}, LZi1;-><init>(I)V

    new-instance v2, Lwm;

    const/4 v3, 0x2

    invoke-direct {v2, v3, v1, v0}, Lwm;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sput-object v2, Lwm;->f:Lwm;

    :cond_0
    sget-object v0, Lwm;->f:Lwm;

    return-object v0
.end method

.method public static c()Lwm;
    .locals 4

    sget-object v0, Lwm;->g:Lwm;

    if-nez v0, :cond_0

    new-instance v0, Lwg1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lyj1;

    const/16 v2, 0xb

    invoke-direct {v1, v2}, Lyj1;-><init>(I)V

    new-instance v2, Lwm;

    const/4 v3, 0x3

    invoke-direct {v2, v3, v1, v0}, Lwm;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sput-object v2, Lwm;->g:Lwm;

    :cond_0
    sget-object v0, Lwm;->g:Lwm;

    return-object v0
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    iget v0, p0, Lwm;->a:I

    packed-switch v0, :pswitch_data_0

    if-eqz p1, :cond_0

    sget-object p1, LFe2;->g:LFe2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LFe2;->b()V

    goto :goto_0

    :cond_0
    sget-object p1, LFe2;->g:LFe2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LFe2;->i:Landroid/os/Handler;

    if-eqz p1, :cond_1

    sget-object v0, LFe2;->k:LRZ;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const/4 p1, 0x0

    sput-object p1, LFe2;->i:Landroid/os/Handler;

    :cond_1
    :goto_0
    return-void

    :pswitch_0
    if-eqz p1, :cond_2

    sget-object p1, LEe2;->g:LEe2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LEe2;->b()V

    goto :goto_1

    :cond_2
    sget-object p1, LEe2;->g:LEe2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LEe2;->i:Landroid/os/Handler;

    if-eqz p1, :cond_3

    sget-object v0, LEe2;->k:LRZ;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const/4 p1, 0x0

    sput-object p1, LEe2;->i:Landroid/os/Handler;

    :cond_3
    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public d(F)LRG0;
    .locals 5

    iget-object v0, p0, Lwm;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LRG0;

    invoke-virtual {v2}, LRG0;->b()F

    move-result v3

    cmpl-float v3, p1, v3

    if-ltz v3, :cond_0

    return-object v2

    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x2

    :goto_0
    if-lt v2, v1, :cond_3

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRG0;

    iget-object v4, p0, Lwm;->d:Ljava/lang/Object;

    check-cast v4, LRG0;

    if-ne v4, v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, LRG0;->b()F

    move-result v4

    cmpl-float v4, p1, v4

    if-ltz v4, :cond_2

    invoke-virtual {v3}, LRG0;->a()F

    move-result v4

    cmpg-float v4, p1, v4

    if-gez v4, :cond_2

    return-object v3

    :cond_2
    :goto_1
    add-int/lit8 v2, v2, -0x1

    goto :goto_0

    :cond_3
    const/4 p1, 0x0

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRG0;

    return-object p1
.end method

.method public e(F)Z
    .locals 2

    iget-object v0, p0, Lwm;->e:Ljava/lang/Object;

    check-cast v0, LRG0;

    iget-object v1, p0, Lwm;->d:Ljava/lang/Object;

    check-cast v1, LRG0;

    if-ne v0, v1, :cond_0

    iget v0, p0, Lwm;->b:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    iput-object v1, p0, Lwm;->e:Ljava/lang/Object;

    iput p1, p0, Lwm;->b:F

    const/4 p1, 0x0

    return p1
.end method

.method public f()LRG0;
    .locals 1

    iget-object v0, p0, Lwm;->d:Ljava/lang/Object;

    check-cast v0, LRG0;

    return-object v0
.end method

.method public h(F)Z
    .locals 3

    iget-object v0, p0, Lwm;->d:Ljava/lang/Object;

    check-cast v0, LRG0;

    invoke-virtual {v0}, LRG0;->b()F

    move-result v1

    cmpl-float v1, p1, v1

    const/4 v2, 0x1

    if-ltz v1, :cond_0

    invoke-virtual {v0}, LRG0;->a()F

    move-result v0

    cmpg-float v0, p1, v0

    if-gez v0, :cond_0

    iget-object p1, p0, Lwm;->d:Ljava/lang/Object;

    check-cast p1, LRG0;

    invoke-virtual {p1}, LRG0;->c()Z

    move-result p1

    xor-int/2addr p1, v2

    return p1

    :cond_0
    invoke-virtual {p0, p1}, Lwm;->d(F)LRG0;

    move-result-object p1

    iput-object p1, p0, Lwm;->d:Ljava/lang/Object;

    return v2
.end method

.method public isEmpty()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public l()F
    .locals 2

    iget-object v0, p0, Lwm;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRG0;

    invoke-virtual {v0}, LRG0;->b()F

    move-result v0

    return v0
.end method

.method public r()F
    .locals 2

    iget-object v0, p0, Lwm;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRG0;

    invoke-virtual {v0}, LRG0;->a()F

    move-result v0

    return v0
.end method
