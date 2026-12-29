.class final Lcom/google/android/gms/common/internal/zah;
.super Lcom/google/android/gms/common/internal/zaj;
.source "SourceFile"


# instance fields
.field final synthetic zaa:Landroid/content/Intent;

.field final synthetic zab:Landroidx/fragment/app/o;

.field final synthetic zac:I


# direct methods
.method public constructor <init>(Landroid/content/Intent;Landroidx/fragment/app/o;I)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/common/internal/zah;->zaa:Landroid/content/Intent;

    iput-object p2, p0, Lcom/google/android/gms/common/internal/zah;->zab:Landroidx/fragment/app/o;

    iput p3, p0, Lcom/google/android/gms/common/internal/zah;->zac:I

    invoke-direct {p0}, Lcom/google/android/gms/common/internal/zaj;-><init>()V

    return-void
.end method

.method public static safedk_o_startActivityForResult_aa9268bd83b65f322a05c1af917b5d3a(Landroidx/fragment/app/o;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroidx/fragment/app/o;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method


# virtual methods
.method public final zaa()V
    .locals 3

    iget-object v0, p0, Lcom/google/android/gms/common/internal/zah;->zaa:Landroid/content/Intent;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/google/android/gms/common/internal/zah;->zab:Landroidx/fragment/app/o;

    iget v2, p0, Lcom/google/android/gms/common/internal/zah;->zac:I

    invoke-static {v1, v0, v2}, Lcom/google/android/gms/common/internal/zah;->safedk_o_startActivityForResult_aa9268bd83b65f322a05c1af917b5d3a(Landroidx/fragment/app/o;Landroid/content/Intent;I)V

    :cond_0
    return-void
.end method
