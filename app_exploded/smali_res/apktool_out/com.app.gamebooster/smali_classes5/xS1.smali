.class public final LxS1;
.super Landroid/text/style/CharacterStyle;
.source "SourceFile"

# interfaces
.implements LgC1;


# instance fields
.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:I


# direct methods
.method public constructor <init>(FFFI)V
    .locals 0

    invoke-direct {p0}, Landroid/text/style/CharacterStyle;-><init>()V

    iput p1, p0, LxS1;->a:F

    iput p2, p0, LxS1;->b:F

    iput p3, p0, LxS1;->c:F

    iput p4, p0, LxS1;->d:I

    return-void
.end method


# virtual methods
.method public final updateDrawState(Landroid/text/TextPaint;)V
    .locals 4

    const-string v0, "textPaint"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LxS1;->b:F

    iget v1, p0, LxS1;->d:I

    iget v2, p0, LxS1;->c:F

    iget v3, p0, LxS1;->a:F

    invoke-virtual {p1, v2, v3, v0, v1}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    return-void
.end method
