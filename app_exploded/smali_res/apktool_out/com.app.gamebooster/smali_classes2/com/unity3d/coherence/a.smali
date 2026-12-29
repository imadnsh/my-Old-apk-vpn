.class public final Lcom/unity3d/coherence/a;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/unity3d/coherence/Coherence;


# direct methods
.method public constructor <init>(Lcom/unity3d/coherence/Coherence;)V
    .locals 0

    iput-object p1, p0, Lcom/unity3d/coherence/a;->a:Lcom/unity3d/coherence/Coherence;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    iget-object p1, p0, Lcom/unity3d/coherence/a;->a:Lcom/unity3d/coherence/Coherence;

    invoke-static {p1, p2}, Lcom/unity3d/coherence/Coherence;->a(Lcom/unity3d/coherence/Coherence;Landroid/content/Intent;)V

    return-void
.end method
