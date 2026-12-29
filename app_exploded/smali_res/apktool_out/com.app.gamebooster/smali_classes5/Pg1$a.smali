.class public final LPg1$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LPg1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LPg1$a;-><init>()V

    return-void
.end method

.method public static a(LQg1;)LPg1;
    .locals 11

    const-string v0, "outcomeEventParams"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lpv0;->UNATTRIBUTED:Lpv0;

    iget-object v1, p0, LQg1;->b:Lph1;

    if-eqz v1, :cond_1

    iget-object v2, v1, Lph1;->a:Lqh1;

    if-eqz v2, :cond_0

    iget-object v3, v2, Lqh1;->a:Lorg/json/JSONArray;

    if-eqz v3, :cond_0

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v2, Lqh1;->a:Lorg/json/JSONArray;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-lez v2, :cond_0

    sget-object v0, Lpv0;->DIRECT:Lpv0;

    iget-object v1, v1, Lph1;->a:Lqh1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v1, Lqh1;->a:Lorg/json/JSONArray;

    :goto_0
    move-object v3, v0

    move-object v4, v1

    goto :goto_1

    :cond_0
    iget-object v2, v1, Lph1;->b:Lqh1;

    if-eqz v2, :cond_1

    iget-object v3, v2, Lqh1;->a:Lorg/json/JSONArray;

    if-eqz v3, :cond_1

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v2, Lqh1;->a:Lorg/json/JSONArray;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-lez v2, :cond_1

    sget-object v0, Lpv0;->INDIRECT:Lpv0;

    iget-object v1, v1, Lph1;->b:Lqh1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v1, Lqh1;->a:Lorg/json/JSONArray;

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    goto :goto_0

    :goto_1
    new-instance v2, LPg1;

    iget-object v5, p0, LQg1;->a:Ljava/lang/String;

    iget-wide v6, p0, LQg1;->e:J

    iget-wide v8, p0, LQg1;->d:J

    iget v10, p0, LQg1;->c:F

    invoke-direct/range {v2 .. v10}, LPg1;-><init>(Lpv0;Lorg/json/JSONArray;Ljava/lang/String;JJF)V

    return-object v2
.end method
