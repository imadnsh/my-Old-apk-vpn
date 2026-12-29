.class public final synthetic Lhv0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/io/Serializable;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;Lcom/unity3d/ads/adplayer/model/ShowStatus;Lcom/unity3d/ads/core/domain/LegacyShowUseCase;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lhv0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhv0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lhv0;->c:Ljava/io/Serializable;

    iput-object p3, p0, Lhv0;->d:Ljava/lang/Object;

    iput-object p4, p0, Lhv0;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Number;Ldv0;Ljava/lang/Number;Lcv0;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lhv0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhv0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lhv0;->d:Ljava/lang/Object;

    iput-object p3, p0, Lhv0;->c:Ljava/io/Serializable;

    iput-object p4, p0, Lhv0;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lhv0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lhv0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/model/Listeners;

    iget-object v1, p0, Lhv0;->c:Ljava/io/Serializable;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lhv0;->d:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/adplayer/model/ShowStatus;

    iget-object v3, p0, Lhv0;->e:Ljava/lang/Object;

    check-cast v3, Lcom/unity3d/ads/core/domain/LegacyShowUseCase;

    invoke-static {v0, v1, v2, v3}, Lcom/unity3d/ads/core/domain/LegacyShowUseCase;->e(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;Lcom/unity3d/ads/adplayer/model/ShowStatus;Lcom/unity3d/ads/core/domain/LegacyShowUseCase;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lhv0;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/Number;

    iget-object v0, p0, Lhv0;->d:Ljava/lang/Object;

    check-cast v0, Ldv0;

    iget-object v1, p0, Lhv0;->c:Ljava/io/Serializable;

    move-object v5, v1

    check-cast v5, Ljava/lang/Number;

    iget-object v1, p0, Lhv0;->e:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Lcv0;

    iget-object v1, v0, Ldv0;->a:Ljava/lang/Number;

    invoke-virtual {v4, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, Ldv0;->b:Ljava/lang/Number;

    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    iput-object v4, v0, Ldv0;->a:Ljava/lang/Number;

    iput-object v5, v0, Ldv0;->b:Ljava/lang/Number;

    new-instance v1, Lj62;

    iget-object v3, v0, Ldv0;->c:Lnf2;

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, Lj62;-><init>(Lid;Lmf2;Ljava/lang/Object;Ljava/lang/Object;Lpd;)V

    iput-object v1, v0, Ldv0;->e:Lj62;

    iget-object v1, v0, Ldv0;->i:Lgv0;

    iget-object v1, v1, Lgv0;->b:LOl1;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, Ldv0;->f:Z

    const/4 v1, 0x1

    iput-boolean v1, v0, Ldv0;->g:Z

    :cond_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
