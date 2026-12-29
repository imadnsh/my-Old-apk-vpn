.class public final synthetic LY9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/IntentCreation;


# instance fields
.field public final synthetic a:Lcom/unity3d/ads/core/domain/IntentCreation;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/core/domain/IntentCreation;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY9;->a:Lcom/unity3d/ads/core/domain/IntentCreation;

    iput p2, p0, LY9;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;
    .locals 6

    iget-object v0, p0, LY9;->a:Lcom/unity3d/ads/core/domain/IntentCreation;

    iget v1, p0, LY9;->b:I

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-static/range {v0 .. v5}, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->a(Lcom/unity3d/ads/core/domain/IntentCreation;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object p1

    return-object p1
.end method
