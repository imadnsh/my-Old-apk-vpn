.class public final synthetic Lcom/unity3d/ads/core/domain/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Landroid/app/Application;

.field public final synthetic b:Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow$invoke$1$listener$1;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Application;Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow$invoke$1$listener$1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/c;->a:Landroid/app/Application;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/c;->b:Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow$invoke$1$listener$1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/c;->a:Landroid/app/Application;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/c;->b:Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow$invoke$1$listener$1;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow$invoke$1;->d(Landroid/app/Application;Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow$invoke$1$listener$1;)LTi2;

    move-result-object v0

    return-object v0
.end method
