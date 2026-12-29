.class public final LnC2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LRB2;


# instance fields
.field public final a:LGB2;

.field public final b:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/content/Intent;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LnC2;->b:Landroid/app/Activity;

    invoke-static {p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzf;->zza(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, LGB2;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    new-instance v1, Ltd1;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, Ltd1;-><init>(I)V

    const-string v2, "HpoaService"

    invoke-direct {v0, p1, v2, p2, v1}, LGB2;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;LCB2;)V

    iput-object v0, p0, LnC2;->a:LGB2;

    return-void

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, LnC2;->a:LGB2;

    return-void
.end method
