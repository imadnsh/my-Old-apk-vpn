.class public final Lcom/ironsource/V9;
.super Lcom/ironsource/F0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/V9$a;
    }
.end annotation


# static fields
.field public static final A:Lcom/ironsource/V9$a;


# instance fields
.field private final u:Lcom/ironsource/g0;

.field private final v:Z

.field private final w:Lcom/ironsource/E0;

.field private final x:Lcom/ironsource/X9;

.field private final y:Ljava/lang/String;

.field private final z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/V9$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/V9$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/V9;->A:Lcom/ironsource/V9$a;

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/g0;ZLcom/ironsource/E0;Lcom/ironsource/X9;)V
    .locals 21

    move-object/from16 v1, p1

    move-object/from16 v0, p3

    move-object/from16 v2, p4

    const-string v3, "adProperties"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "adUnitCommonData"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "configs"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/ironsource/E0;->f()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, Lcom/ironsource/E0;->d()Ljava/util/List;

    move-result-object v4

    invoke-virtual {v0}, Lcom/ironsource/E0;->e()Lcom/ironsource/Fa;

    move-result-object v5

    invoke-virtual {v2}, Lcom/ironsource/X9;->g()Lcom/ironsource/J2;

    move-result-object v6

    const-string v7, "getInterstitialAuctionSettings(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/ironsource/X9;->c()I

    move-result v7

    invoke-virtual {v2}, Lcom/ironsource/X9;->d()I

    move-result v8

    invoke-virtual {v2}, Lcom/ironsource/X9;->f()Z

    move-result v9

    invoke-virtual {v2}, Lcom/ironsource/X9;->b()I

    move-result v10

    new-instance v11, Lcom/ironsource/U0;

    sget-object v12, Lcom/ironsource/U0$a;->a:Lcom/ironsource/U0$a;

    invoke-virtual {v2}, Lcom/ironsource/X9;->g()Lcom/ironsource/J2;

    move-result-object v13

    invoke-virtual {v13}, Lcom/ironsource/J2;->j()J

    move-result-wide v13

    invoke-virtual {v2}, Lcom/ironsource/X9;->g()Lcom/ironsource/J2;

    move-result-object v15

    invoke-virtual {v15}, Lcom/ironsource/J2;->b()J

    move-result-wide v15

    const-wide/16 v17, -0x1

    invoke-direct/range {v11 .. v18}, Lcom/ironsource/U0;-><init>(Lcom/ironsource/U0$a;JJJ)V

    invoke-virtual {v2}, Lcom/ironsource/X9;->h()J

    move-result-wide v13

    invoke-virtual {v2}, Lcom/ironsource/X9;->k()Z

    move-result v15

    invoke-virtual {v2}, Lcom/ironsource/X9;->m()Z

    move-result v16

    invoke-virtual {v2}, Lcom/ironsource/X9;->l()Z

    move-result v17

    const/high16 v19, 0x10000

    const/16 v20, 0x0

    move-object v12, v11

    const/4 v11, -0x1

    const/16 v18, 0x0

    move-object/from16 v0, p0

    move/from16 v2, p2

    invoke-direct/range {v0 .. v20}, Lcom/ironsource/F0;-><init>(Lcom/ironsource/g0;ZLjava/lang/String;Ljava/util/List;Lcom/ironsource/Fa;Lcom/ironsource/J2;IIZIILcom/ironsource/U0;JZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v1, v0, Lcom/ironsource/V9;->u:Lcom/ironsource/g0;

    iput-boolean v2, v0, Lcom/ironsource/V9;->v:Z

    move-object/from16 v1, p3

    iput-object v1, v0, Lcom/ironsource/V9;->w:Lcom/ironsource/E0;

    move-object/from16 v2, p4

    iput-object v2, v0, Lcom/ironsource/V9;->x:Lcom/ironsource/X9;

    const-string v1, "IS"

    iput-object v1, v0, Lcom/ironsource/V9;->y:Ljava/lang/String;

    const-string v1, "MADU_IS"

    iput-object v1, v0, Lcom/ironsource/V9;->z:Ljava/lang/String;

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/V9;Lcom/ironsource/g0;ZLcom/ironsource/E0;Lcom/ironsource/X9;ILjava/lang/Object;)Lcom/ironsource/V9;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 2
    iget-object p1, p0, Lcom/ironsource/V9;->u:Lcom/ironsource/g0;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget-boolean p2, p0, Lcom/ironsource/V9;->v:Z

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget-object p3, p0, Lcom/ironsource/V9;->w:Lcom/ironsource/E0;

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget-object p4, p0, Lcom/ironsource/V9;->x:Lcom/ironsource/X9;

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ironsource/V9;->a(Lcom/ironsource/g0;ZLcom/ironsource/E0;Lcom/ironsource/X9;)Lcom/ironsource/V9;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final A()Lcom/ironsource/X9;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/V9;->x:Lcom/ironsource/X9;

    return-object v0
.end method

.method public final B()Lcom/ironsource/E0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/V9;->w:Lcom/ironsource/E0;

    return-object v0
.end method

.method public final C()Lcom/ironsource/X9;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/V9;->x:Lcom/ironsource/X9;

    return-object v0
.end method

.method public final a(Lcom/ironsource/g0;ZLcom/ironsource/E0;Lcom/ironsource/X9;)Lcom/ironsource/V9;
    .locals 1

    .line 1
    const-string v0, "adProperties"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitCommonData"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configs"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/ironsource/V9;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ironsource/V9;-><init>(Lcom/ironsource/g0;ZLcom/ironsource/E0;Lcom/ironsource/X9;)V

    return-object v0
.end method

.method public b()Lcom/ironsource/g0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/V9;->u:Lcom/ironsource/g0;

    return-object v0
.end method

.method public b(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lorg/json/JSONObject;
    .locals 1

    const-string v0, "providerSettings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getInterstitialSettings()Lorg/json/JSONObject;

    move-result-object p1

    const-string v0, "getInterstitialSettings(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/V9;->y:Ljava/lang/String;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ironsource/V9;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ironsource/V9;

    iget-object v1, p0, Lcom/ironsource/V9;->u:Lcom/ironsource/g0;

    iget-object v3, p1, Lcom/ironsource/V9;->u:Lcom/ironsource/g0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-boolean v1, p0, Lcom/ironsource/V9;->v:Z

    iget-boolean v3, p1, Lcom/ironsource/V9;->v:Z

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ironsource/V9;->w:Lcom/ironsource/E0;

    iget-object v3, p1, Lcom/ironsource/V9;->w:Lcom/ironsource/E0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ironsource/V9;->x:Lcom/ironsource/X9;

    iget-object p1, p1, Lcom/ironsource/V9;->x:Lcom/ironsource/X9;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ironsource/V9;->u:Lcom/ironsource/g0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-boolean v2, p0, Lcom/ironsource/V9;->v:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, Lcom/ironsource/V9;->w:Lcom/ironsource/E0;

    invoke-virtual {v2}, Lcom/ironsource/E0;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcom/ironsource/V9;->x:Lcom/ironsource/X9;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    return v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/V9;->z:Ljava/lang/String;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/ironsource/V9;->u:Lcom/ironsource/g0;

    iget-boolean v1, p0, Lcom/ironsource/V9;->v:Z

    iget-object v2, p0, Lcom/ironsource/V9;->w:Lcom/ironsource/E0;

    iget-object v3, p0, Lcom/ironsource/V9;->x:Lcom/ironsource/X9;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "InterstitialAdUnitData(adProperties="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", isPublisherLoad="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", adUnitCommonData="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", configs="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public v()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/V9;->v:Z

    return v0
.end method

.method public final x()Lcom/ironsource/g0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/V9;->u:Lcom/ironsource/g0;

    return-object v0
.end method

.method public final y()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/V9;->v:Z

    return v0
.end method

.method public final z()Lcom/ironsource/E0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/V9;->w:Lcom/ironsource/E0;

    return-object v0
.end method
