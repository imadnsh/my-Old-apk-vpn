.class public Lct0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lct0$a;
    }
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public final b:Z

.field public final c:Z

.field public final d:Z

.field public e:LVr2$c;

.field public final f:Ljava/lang/Double;

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lct0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lct0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 4

    const-string v0, "jsonObject"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lct0;->b:Z

    iput-boolean v0, p0, Lct0;->c:Z

    const-string v1, "html"

    invoke-static {v1, p1}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lct0;->a:Ljava/lang/String;

    const-string v1, "display_duration"

    invoke-static {v1, p1}, LLV1;->b0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Double;

    move-result-object v1

    iput-object v1, p0, Lct0;->f:Ljava/lang/Double;

    const-string v1, "styles"

    invoke-static {v1, p1}, LLV1;->d0(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    const-string v2, "remove_height_margin"

    invoke-static {v2, p1}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    xor-int/lit8 v3, v2, 0x1

    iput-boolean v3, p0, Lct0;->b:Z

    if-eqz p1, :cond_1

    const-string v3, "remove_width_margin"

    invoke-static {v3, p1}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :cond_1
    xor-int/lit8 p1, v1, 0x1

    iput-boolean p1, p0, Lct0;->c:Z

    iput-boolean v2, p0, Lct0;->d:Z

    return-void
.end method
