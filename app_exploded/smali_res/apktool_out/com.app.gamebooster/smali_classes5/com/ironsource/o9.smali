.class public final Lcom/ironsource/o9;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/o9$a;
    }
.end annotation


# static fields
.field public static final c:Lcom/ironsource/o9$a;

.field public static final d:Ljava/lang/String; = "auctionId"

.field public static final e:Ljava/lang/String; = "adUnit"

.field public static final f:Ljava/lang/String; = "adFormat"

.field public static final g:Ljava/lang/String; = "mediationAdUnitName"

.field public static final h:Ljava/lang/String; = "mediationAdUnitId"

.field public static final i:Ljava/lang/String; = "country"

.field public static final j:Ljava/lang/String; = "ab"

.field public static final k:Ljava/lang/String; = "segmentName"

.field public static final l:Ljava/lang/String; = "placement"

.field public static final m:Ljava/lang/String; = "adNetwork"

.field public static final n:Ljava/lang/String; = "instanceName"

.field public static final o:Ljava/lang/String; = "instanceId"

.field public static final p:Ljava/lang/String; = "revenue"

.field public static final q:Ljava/lang/String; = "precision"

.field public static final r:Ljava/lang/String; = "encryptedCPM"

.field public static final s:Ljava/lang/String; = "creativeId"


# instance fields
.field private final a:LoN0;

.field private final b:Ljava/text/DecimalFormat;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/o9$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/o9$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/o9;->c:Lcom/ironsource/o9$a;

    return-void
.end method

.method public constructor <init>(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/o9;->a:LoN0;

    new-instance p1, Ljava/text/DecimalFormat;

    const-string v0, "#.#####"

    invoke-direct {p1, v0}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ironsource/o9;->b:Ljava/text/DecimalFormat;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->b()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->c()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final d()Lorg/json/JSONObject;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->q()Lorg/json/JSONObject;

    move-result-object v0

    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->f()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->g()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->h()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->i()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->l()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->m()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->d()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->e()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    iget-object v0, v0, LoN0;->f:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->j()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final o()D
    .locals 2

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->k()D

    move-result-wide v0

    return-wide v0
.end method

.method public final p()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/o9;->a:LoN0;

    invoke-virtual {v0}, LoN0;->p()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 18

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->e()Ljava/lang/String;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->l()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->k()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->b()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->f()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->a()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->p()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->m()Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->c()Ljava/lang/String;

    move-result-object v8

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->j()Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->i()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p0 .. p0}, Lcom/ironsource/o9;->o()D

    move-object/from16 v11, p0

    iget-object v12, v11, Lcom/ironsource/o9;->b:Ljava/text/DecimalFormat;

    invoke-virtual {v11}, Lcom/ironsource/o9;->o()D

    move-result-wide v13

    invoke-virtual {v12, v13, v14}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11}, Lcom/ironsource/o9;->n()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11}, Lcom/ironsource/o9;->h()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v11}, Lcom/ironsource/o9;->g()Ljava/lang/String;

    move-result-object v15

    const-string v11, "\', mediationAdUnitName: \'"

    move-object/from16 v16, v15

    const-string v15, "\', mediationAdUnitId: \'"

    move-object/from16 v17, v13

    const-string v13, "auctionId: \'"

    invoke-static {v13, v0, v11, v1, v15}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\', adFormat: \'"

    const-string v11, "\', country: \'"

    invoke-static {v0, v2, v1, v3, v11}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "\', ab: \'"

    const-string v2, "\', segmentName: \'"

    invoke-static {v0, v4, v1, v5, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "\', placement: \'"

    const-string v2, "\', adNetwork: \'"

    invoke-static {v0, v6, v1, v7, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "\', instanceName: \'"

    const-string v2, "\', instanceId: \'"

    invoke-static {v0, v8, v1, v9, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "\', revenue: "

    const-string v2, ", precision: \'"

    invoke-static {v0, v10, v1, v12, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "\', encryptedCPM: \'"

    const-string v2, "\', creativeId: \'"

    move-object/from16 v3, v17

    invoke-static {v0, v3, v1, v14, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "\'"

    move-object/from16 v2, v16

    invoke-static {v2, v1, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
