.class public final Lju;
.super Laz0;
.source "SourceFile"


# instance fields
.field public final k:Landroid/graphics/Typeface;

.field public final l:Lsr2;

.field public m:Z


# direct methods
.method public constructor <init>(Lsr2;Landroid/graphics/Typeface;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lju;->k:Landroid/graphics/Typeface;

    iput-object p1, p0, Lju;->l:Lsr2;

    return-void
.end method


# virtual methods
.method public final y(I)V
    .locals 1

    iget-boolean p1, p0, Lju;->m:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lju;->l:Lsr2;

    iget-object p1, p1, Lsr2;->b:Ljava/lang/Object;

    check-cast p1, Loz;

    iget-object v0, p0, Lju;->k:Landroid/graphics/Typeface;

    invoke-virtual {p1, v0}, Loz;->l(Landroid/graphics/Typeface;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Loz;->j(Z)V

    :cond_0
    return-void
.end method

.method public final z(Landroid/graphics/Typeface;Z)V
    .locals 0

    iget-boolean p2, p0, Lju;->m:Z

    if-nez p2, :cond_0

    iget-object p2, p0, Lju;->l:Lsr2;

    iget-object p2, p2, Lsr2;->b:Ljava/lang/Object;

    check-cast p2, Loz;

    invoke-virtual {p2, p1}, Loz;->l(Landroid/graphics/Typeface;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    invoke-virtual {p2, p1}, Loz;->j(Z)V

    :cond_0
    return-void
.end method
